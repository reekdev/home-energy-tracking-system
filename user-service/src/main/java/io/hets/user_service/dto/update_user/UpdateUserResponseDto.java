package io.hets.user_service.dto.update_user;

import io.hets.user_service.entity.User;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UpdateUserResponseDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String address;
    private boolean alerting;
    private double energyAlertingThreshold;

    public static UpdateUserResponseDto from(User user) {
        return UpdateUserResponseDto.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .address(user.getAddress())
                .alerting(user.isAlerting())
                .energyAlertingThreshold(user.getEnergyAlertingThreshold())
                .build();
    }
}
