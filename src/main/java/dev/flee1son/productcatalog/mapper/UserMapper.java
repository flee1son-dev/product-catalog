package dev.flee1son.productcatalog.mapper;

import dev.flee1son.productcatalog.user.dto.UserResponseDto;
import dev.flee1son.productcatalog.user.repository.UserEntity;
import dev.flee1son.productcatalog.user.service.User;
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
                user.username(),
                user.password(),
                user.age(),
                user.orders().stream()
                        .map(orderMapper::toEntity)
                        .toList(),
                user.role()
        );
    }

    public User toDomain(UserEntity userEntity){
        return new User(
                userEntity.getId(),
                userEntity.getName(),
                userEntity.getUsername(),
                userEntity.getPassword(),
                userEntity.getAge(),
                userEntity.getOrders().stream()
                        .map(orderMapper::toDomain)
                        .toList(),
                userEntity.getRole()
        );
    }

    public UserResponseDto toDto(User user){
        return new UserResponseDto(
                user.id(),
                user.name(),
                user.username(),
                user.age(),
                user.orders().stream()
                        .map(orderMapper::toDto)
                        .toList(),
                user.role()
        );
    }
}
