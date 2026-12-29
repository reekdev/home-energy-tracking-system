package io.hets.ingestion_service.simulation;

import java.time.Instant;
import java.util.Random;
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
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class ContinuousDataSimulator implements CommandLineRunner {

    @Value("${simulation.requests-per-interval}")
    private int requestsPerInterval;

    @Value("${simulation.ingestion-endpoint}")
    private String ingestionEndpoint;

    private final RestTemplate restTemplate = new RestTemplate();
    private final Random random = new Random();

    @Override
    public void run(String... args) throws Exception {
        log.info("Inside ContinuousDataSimulator");
    }

    // @Scheduled(fixedRateString = "5", timeUnit = TimeUnit.SECONDS)
    public void sendMockData() {

        for (int i = 0; i < requestsPerInterval; ++i) {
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

    }

}
