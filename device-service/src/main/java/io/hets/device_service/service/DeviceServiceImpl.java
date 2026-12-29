package io.hets.device_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import io.hets.device_service.dto.CreateDeviceDto;
import io.hets.device_service.dto.DeviceDto;
import io.hets.device_service.entity.Device;
import io.hets.device_service.exception.DeviceNotFoundException;
import io.hets.device_service.repository.DeviceRepository;

@Service
public class DeviceServiceImpl implements DeviceService {

    private final DeviceRepository deviceRepository;

    public DeviceServiceImpl(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    @Override
    public DeviceDto getDeviceById(Long id) {
        Device device = findDeviceById(id);
        return DeviceDto.from(device);
    }

    @Override
    public List<DeviceDto> getAllDevices() {
        return deviceRepository.findAll().stream()
                .map(DeviceDto::from)
                .toList();
    }

    @Override
    public DeviceDto createDevice(CreateDeviceDto createDeviceDto) {
        Device device = createDeviceDto.toEntity();
        Device savedDevice = deviceRepository.save(device);
        return DeviceDto.from(savedDevice);
    }

    @Override
    public DeviceDto updateDevice(Long id, DeviceDto deviceDto) {
        Device existingDevice = findDeviceById(id);
        existingDevice.setName(deviceDto.getName());
        existingDevice.setDeviceType(deviceDto.getDeviceType());
        existingDevice.setLocation(deviceDto.getLocation());
        existingDevice.setUserId(deviceDto.getUserId());
        Device updatedDevice = deviceRepository.save(existingDevice);
        return DeviceDto.from(updatedDevice);
    }

    @Override
    public void deleteDevice(Long id) {
        Device existingDevice = findDeviceById(id);
        deviceRepository.delete(existingDevice);
    }

    private Device findDeviceById(Long id) {
        return deviceRepository.findById(id).orElseThrow(() -> new DeviceNotFoundException(
                "Device not found with id: " + id));
    }
}
