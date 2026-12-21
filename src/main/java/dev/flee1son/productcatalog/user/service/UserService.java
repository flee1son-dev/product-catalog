package dev.flee1son.productcatalog.user.service;

import dev.flee1son.productcatalog.mapper.UserMapper;
import dev.flee1son.productcatalog.user.dto.UserRequestDto;
import dev.flee1son.productcatalog.user.repository.UserEntity;
import dev.flee1son.productcatalog.user.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public User createUser(UserRequestDto request){
        var savedUserEntity = userRepository.save(
                new UserEntity(
                        null,
                        request.name(),
                        request.age(),
                        new ArrayList<>()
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
