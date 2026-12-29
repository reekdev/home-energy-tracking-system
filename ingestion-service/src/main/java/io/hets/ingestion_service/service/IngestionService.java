package io.hets.ingestion_service.service;

import io.hets.ingestion_service.dto.EnergyUsageDto;

public interface IngestionService {

    public void ingestEnergyUsage(EnergyUsageDto energyUsageDto);
}
