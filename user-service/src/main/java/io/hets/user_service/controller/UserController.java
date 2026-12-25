package io.hets.user_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import io.hets.user_service.dto.create_user.CreateUserRequestDto;
import io.hets.user_service.dto.create_user.CreateUserResponseDto;
import io.hets.user_service.dto.get_user.GetUserResponseDto;
import io.hets.user_service.dto.update_user.UpdateUserRequestDto;
import io.hets.user_service.dto.update_user.UpdateUserResponseDto;
import io.hets.user_service.service.UserService;

@RestController
@RequestMapping(value = "/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<CreateUserResponseDto> createUser(@RequestBody CreateUserRequestDto createUserRequestDto) {
        var persistedUserDto = userService.createUser(createUserRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(persistedUserDto);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public ResponseEntity<GetUserResponseDto> getUserById(@PathVariable Long id) {
        var userDto = userService.getUserById(id);
        return ResponseEntity.status(HttpStatus.OK).body(userDto);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.PUT)
    public ResponseEntity<UpdateUserResponseDto> updateUser(
            @PathVariable Long id,
            @RequestBody UpdateUserRequestDto updateUserRequestDto) {
        var updatedUserDto = userService.updateUser(id, updateUserRequestDto);
        return ResponseEntity.status(HttpStatus.OK).body(updatedUserDto);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
