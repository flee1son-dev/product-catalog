package dev.flee1son.productcatalog.user.service;

import dev.flee1son.productcatalog.mapper.UserMapper;
import dev.flee1son.productcatalog.user.dto.UserCreateRequestDto;
import dev.flee1son.productcatalog.user.repository.UserEntity;
import dev.flee1son.productcatalog.user.repository.UserRepository;
import dev.flee1son.productcatalog.user.repository.UserRoles;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, UserMapper userMapper, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }

    public User createUser(UserCreateRequestDto request){
        var savedUserEntity = userRepository.save(
                new UserEntity(
                        null,
                        request.name(),
                        request.username(),
                        passwordEncoder.encode(request.password()),
                        request.age(),
                        new ArrayList<>(),
                        UserRoles.USER
                )
        );

        return userMapper.toDomain(savedUserEntity);
    }

    public User getUserById(Long id){
        return userMapper.toDomain(userRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("User not found by id=%s".formatted(id))
        ));
    }

    public List<User> getAllUsers(){
        return userRepository.findAll().stream()
                .map(userMapper::toDomain)
                .toList();
    }

    public void deleteUser(Long id){
        if(userRepository.existsById(id)){
            throw new EntityNotFoundException("User not found by id=%s".formatted(id));
        }

        userRepository.deleteById(id);
    }


}
