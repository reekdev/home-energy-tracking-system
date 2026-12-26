package io.hets.device_service.service;

import java.util.List;

import io.hets.device_service.dto.CreateDeviceDto;
import io.hets.device_service.dto.DeviceDto;

public interface DeviceService {
    public DeviceDto getDeviceById(Long id);

    public List<DeviceDto> getAllDevices();

    public DeviceDto createDevice(CreateDeviceDto createDeviceDto);

    public DeviceDto updateDevice(Long id, DeviceDto deviceDto);

    public void deleteDevice(Long id);
}
