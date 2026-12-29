package io.hets.ingestion_service.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.kafka.support.serializer.JacksonJsonSerializer;

import io.hets.ingestion_service.dto.EnergyUsageDto;
import io.hets.ingestion_service.service.IngestionService;

@RestController
@RequestMapping(value = "/api/v1/ingestion")
public class IngestionController {
    private final IngestionService ingestionService;

    public IngestionController(IngestionService ingestionService) {
        this.ingestionService = ingestionService;
    }

    @RequestMapping(method = RequestMethod.POST)
    public void ingestData(@RequestBody EnergyUsageDto energyUsageDto) {
        ingestionService.ingestEnergyUsage(energyUsageDto);
    }

}
