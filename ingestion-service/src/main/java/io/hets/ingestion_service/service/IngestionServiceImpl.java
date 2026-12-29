package io.hets.ingestion_service.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import io.hets.ingestion_service.dto.EnergyUsageDto;
import io.hets.kafka.event.EnergyUsageEvent;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class IngestionServiceImpl implements IngestionService {

    private final KafkaTemplate<String, EnergyUsageEvent> kafkaTemplate;

    public IngestionServiceImpl(KafkaTemplate<String, EnergyUsageEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void ingestEnergyUsage(EnergyUsageDto energyUsageDto) {
        EnergyUsageEvent energyUsageEvent = EnergyUsageEvent.builder()
                .deviceId(energyUsageDto.deviceId())
                .energyConsumed(energyUsageDto.energyConsumed())
                .timestamp(energyUsageDto.timestamp())
                .build();

        kafkaTemplate.send("energy-usage", energyUsageEvent);
        log.info("Energy usage event sent to Kafka: {}", energyUsageEvent);
    }

}
