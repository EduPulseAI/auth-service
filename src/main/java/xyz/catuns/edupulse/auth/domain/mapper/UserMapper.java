package xyz.catuns.edupulse.auth.domain.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import xyz.catuns.edupulse.auth.domain.dto.CreateUserRequest;
import xyz.catuns.edupulse.auth.domain.dto.UserResponse;
import xyz.catuns.edupulse.auth.domain.entity.Role;
import xyz.catuns.edupulse.auth.domain.entity.User;

import java.util.List;
import java.util.Set;

import static org.mapstruct.InjectionStrategy.CONSTRUCTOR;
import static org.mapstruct.MappingConstants.ComponentModel.SPRING;
import static org.mapstruct.ReportingPolicy.IGNORE;

@Mapper(
    componentModel = SPRING,
    injectionStrategy = CONSTRUCTOR,
    unmappedTargetPolicy = IGNORE)
public interface UserMapper {

    @Mapping(target = "email", source = "request.email")
    User toEntity(CreateUserRequest request);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "roles", source = "roles", qualifiedByName = "toRoleNames")
    UserResponse toResponse(User newUser);

    @Named("toRoleNames")
    default List<String> toRoleNames(Set<Role> roles) {
        return roles.stream()
                .map(Role::getName)
                .toList();
    }

}
