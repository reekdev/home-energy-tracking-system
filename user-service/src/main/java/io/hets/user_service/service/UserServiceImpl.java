package io.hets.user_service.service;

import org.springframework.stereotype.Service;

import io.hets.user_service.dto.create_user.CreateUserRequestDto;
import io.hets.user_service.dto.create_user.CreateUserResponseDto;
import io.hets.user_service.dto.get_user.GetUserResponseDto;
import io.hets.user_service.dto.update_user.UpdateUserRequestDto;
import io.hets.user_service.dto.update_user.UpdateUserResponseDto;
import io.hets.user_service.entity.User;
import io.hets.user_service.exception.UserNotFoundException;
import io.hets.user_service.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public CreateUserResponseDto createUser(CreateUserRequestDto createUserRequestDto) {

        final User userToPersist = User.builder()
                .firstName(createUserRequestDto.getFirstName())
                .lastName(createUserRequestDto.getLastName())
                .email(createUserRequestDto.getEmail())
                .address(createUserRequestDto.getAddress())
                .alerting(createUserRequestDto.isAlerting())
                .energyAlertingThreshold(createUserRequestDto.getEnergyAlertingThreshold())
                .build();

        User persistedUser = userRepository.save(userToPersist);

        var persistedUserDto = CreateUserResponseDto.from(persistedUser);

        return persistedUserDto;
    }

    @Override
    public GetUserResponseDto getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("[UserServiceImpl] User not found with id: {}", id);
                    return new UserNotFoundException(id);
                });

        var userDto = GetUserResponseDto.from(user);

        return userDto;
    }

    @Override
    public UpdateUserResponseDto updateUser(Long id, UpdateUserRequestDto updateUserRequestDto) {

        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("[UserServiceImpl] User not found with id: {}", id);
                    return new UserNotFoundException(id);
                });

        existingUser.setFirstName(updateUserRequestDto.getFirstName());
        existingUser.setLastName(updateUserRequestDto.getLastName());
        existingUser.setEmail(updateUserRequestDto.getEmail());
        existingUser.setAddress(updateUserRequestDto.getAddress());
        existingUser.setAlerting(updateUserRequestDto.isAlerting());
        existingUser.setEnergyAlertingThreshold(updateUserRequestDto.getEnergyAlertingThreshold());

        User updatedUser = userRepository.save(existingUser);

        var updatedUserDto = UpdateUserResponseDto.from(updatedUser);

        return updatedUserDto;
    }

    @Override
    public void deleteUser(Long id) {

        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("[UserServiceImpl] User not found with id: {}", id);
                    return new UserNotFoundException(id);
                });

        userRepository.delete(existingUser);

    }

}
