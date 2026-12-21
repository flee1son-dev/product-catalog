package dev.flee1son.productcatalog.user.controller;

import dev.flee1son.productcatalog.mapper.UserMapper;
import dev.flee1son.productcatalog.user.dto.UserDto;
import dev.flee1son.productcatalog.user.dto.UserRequestDto;
import dev.flee1son.productcatalog.user.repository.UserRepository;
import dev.flee1son.productcatalog.user.service.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private static final Logger log = LoggerFactory.getLogger(UserController.class);
    private final UserService userService;
    private final UserMapper userMapper;

    public UserController(UserService userService, UserMapper userMapper) {
        this.userService = userService;
        this.userMapper = userMapper;
    }

    @PostMapping
    public ResponseEntity<UserDto> createUser(
            @Valid @RequestBody UserRequestDto request
            ){
        log.info("Get request for create user: request={}", request);

        var response = userMapper.toDto(userService.createUser(request));

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<UserDto>> getAllUsers(){
        log.info("Get request for get all users");

        return ResponseEntity.status(HttpStatus.OK).body(
                userService.getAllUsers().stream()
                        .map(userMapper::toDto)
                        .toList()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(
            @PathVariable("id") Long id
    ){
        log.info("Get request for get user by id: id={}", id);

        var response = userMapper.toDto(userService.getUserById(id));

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(
            @PathVariable("id") Long id
    ){
        log.info("Get request for delete user: id={}", id);

        userService.deleteUser(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }


}
