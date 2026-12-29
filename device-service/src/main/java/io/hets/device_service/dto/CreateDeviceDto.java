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
public class CreateDeviceDto {
    private String name;
    private DeviceType deviceType;
    private String location;
    private Long userId;

    public Device toEntity() {
        return Device.builder()
                .name(this.name)
                .deviceType(this.deviceType)
                .location(this.location)
                .userId(this.userId)
                .build();
    }
}
