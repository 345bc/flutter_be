package be.flutterbe.mapper;

import be.flutterbe.dto.request.create.EndUsersCreationRequest;
import be.flutterbe.dto.request.patch.EndUsersPatchRequest;
import be.flutterbe.dto.request.update.EndUsersUpdateRequest;
import be.flutterbe.dto.response.EndUsersResponse;
import be.flutterbe.model.EndUsers;
import be.flutterbe.model.Roles;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EndUsersMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    EndUsers toEndUsers(EndUsersCreationRequest request);

    EndUsersResponse toEndUsersResponse(EndUsers endUsers);

    List<EndUsersResponse> toEndUsersResponseList(List<EndUsers> endUsersList);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    void updateEndUsers(@MappingTarget EndUsers endUsers, EndUsersUpdateRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    void patchEndUsers(@MappingTarget EndUsers endUsers, EndUsersPatchRequest request);

    default String mapRolesToString(Roles role) {
        return role != null ? role.getName() : null;
    }

}
