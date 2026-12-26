package io.hets.device_service.dto;

import io.hets.device_service.entity.Device;
import io.hets.device_service.model.DeviceType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class DeviceDto {
    private Long id;
    private String name;
    private DeviceType deviceType;
    private String location;
    private Long userId;

    public static DeviceDto from(Device device) {
        return DeviceDto.builder()
                .id(device.getId())
                .name(device.getName())
                .deviceType(device.getDeviceType())
                .location(device.getLocation())
                .userId(device.getUserId())
                .build();
    }
}
