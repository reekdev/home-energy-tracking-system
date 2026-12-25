package io.hets.user_service.service;

import io.hets.user_service.dto.create_user.CreateUserRequestDto;
import io.hets.user_service.dto.create_user.CreateUserResponseDto;
import io.hets.user_service.dto.get_user.GetUserResponseDto;
import io.hets.user_service.dto.update_user.UpdateUserRequestDto;
import io.hets.user_service.dto.update_user.UpdateUserResponseDto;

public interface UserService {
    public CreateUserResponseDto createUser(CreateUserRequestDto userDto);

    public GetUserResponseDto getUserById(Long id);

    public UpdateUserResponseDto updateUser(Long id, UpdateUserRequestDto userDto);

    public void deleteUser(Long id);
}
