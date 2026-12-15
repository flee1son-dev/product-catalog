package dev.flee1son.productcatalog.mapper;

import dev.flee1son.productcatalog.user.dto.UserDto;
import dev.flee1son.productcatalog.user.repository.UserEntity;
import dev.flee1son.productcatalog.user.service.User;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    private final OrderMapper orderMapper;

    public UserMapper(OrderMapper orderMapper) {
        this.orderMapper = orderMapper;
    }

    public UserEntity toEntity(User user){
        return new UserEntity(
                user.id(),
                user.name(),
                user.age(),
                user.orders().stream()
                        .map(orderMapper::toEntity)
                        .toList()
        );
    }

    public User toDomain(UserEntity userEntity){
        return new User(
                userEntity.getId(),
                userEntity.getName(),
                userEntity.getAge(),
                userEntity.getOrders().stream()
                        .map(orderMapper::toDomain)
                        .toList()
        );
    }

    public UserDto toDto(User user){
        return new UserDto(
                user.id(),
                user.name(),
                user.age(),
                user.orders().stream()
                        .map(orderMapper::toDto)
                        .toList()
        );
    }

    public User toDomain(UserDto userDto){
        return new User(
                userDto.id(),
                userDto.name(),
                userDto.age(),
                userDto.orders().stream()
                        .map(orderMapper::toDomain)
                        .toList()
        );
    }
}
