package io.hets.ingestion_service.simulation;

import java.time.Instant;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import io.hets.ingestion_service.dto.EnergyUsageDto;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class ParallelDataSimulator implements CommandLineRunner {

    @Value("${simulation.parallel-threads}")
    private int parallelThreads;

    @Value("${simulation.requests-per-interval}")
    private int requestsPerInterval;

    @Value("${simulation.ingestion-endpoint}")
    private String ingestionEndpoint;

    private final RestTemplate restTemplate = new RestTemplate();
    private final Random random = new Random();

    private final ExecutorService executorService;

    public ParallelDataSimulator() {
        this.executorService = Executors.newCachedThreadPool();
    }

    @Override
    public void run(String... args) throws Exception {
        log.info("ParallelDataSimulator started.");
        ((ThreadPoolExecutor) executorService).setCorePoolSize(parallelThreads);
    }

    @Scheduled(fixedRateString = "5", timeUnit = TimeUnit.SECONDS)
    public void sendMockData() {
        int batchSize = requestsPerInterval / parallelThreads;

        int remainder = requestsPerInterval % parallelThreads;

        for (int i = 0; i < parallelThreads; i++) {

            int requestsForThread = batchSize + (i < remainder ? 1 : 0);

            executorService.submit(() -> {
                for (int j = 0; j < requestsForThread; ++j) {
                    EnergyUsageDto energyUsageDto = EnergyUsageDto.builder()
                            .deviceId(random.nextLong(10, 21))
                            .energyConsumed(Math.round(random.nextDouble(0.0, 10.0) * 100.0) / 100.0)
                            .timestamp(Instant.now())
                            .build();

                    try {
                        HttpHeaders httpHeaders = new HttpHeaders();
                        httpHeaders.setContentType(MediaType.APPLICATION_JSON);

                        HttpEntity<EnergyUsageDto> request = new HttpEntity<>(energyUsageDto, httpHeaders);
                        restTemplate.postForEntity(ingestionEndpoint, request, Void.class);

                        log.info("Sent mock data: {}", energyUsageDto);
                    } catch (Exception e) {
                        log.error("Failed to send mock data: {}", e.getMessage());
                    }
                }
            });

        }
    }

    @PreDestroy()
    public void shutdown() {
        executorService.shutdown();
        log.info("ParallelDataSimulator stopped.");
    }
}
