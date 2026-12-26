package io.hets.device_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import io.hets.device_service.dto.CreateDeviceDto;
import io.hets.device_service.dto.DeviceDto;
import io.hets.device_service.service.DeviceService;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping(value = "/api/v1/devices")
@Slf4j
public class DeviceController {

    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity<List<DeviceDto>> getAllDevices() {
        List<DeviceDto> devices = deviceService.getAllDevices();
        return ResponseEntity.status(HttpStatus.OK).body(devices);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public ResponseEntity<DeviceDto> getDeviceById(@PathVariable(name = "id") Long id) {
        DeviceDto deviceDto = deviceService.getDeviceById(id);
        return ResponseEntity.status(HttpStatus.OK).body(deviceDto);
    }

    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<DeviceDto> createDevice(@RequestBody CreateDeviceDto createDeviceDto) {
        DeviceDto createdDevice = deviceService.createDevice(createDeviceDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdDevice);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.PUT)
    public ResponseEntity<DeviceDto> updateDevice(@PathVariable(name = "id") Long id,
            @RequestBody DeviceDto deviceDto) {
        DeviceDto updatedDevice = deviceService.updateDevice(id, deviceDto);
        return ResponseEntity.status(HttpStatus.OK).body(updatedDevice);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<Void> deleteDevice(@PathVariable(name = "id") Long id) {
        deviceService.deleteDevice(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
