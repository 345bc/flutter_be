package be.flutterbe.mapper;

import be.flutterbe.dto.request.create.EndUsersCreationRequest;
import be.flutterbe.dto.request.patch.EndUsersPatchRequest;
import be.flutterbe.dto.request.update.EndUsersUpdateRequest;
import be.flutterbe.dto.response.EndUsersResponse;
import be.flutterbe.dto.response.UserResponse;
import be.flutterbe.model.EndUsers;
import be.flutterbe.model.Roles;
import be.flutterbe.model.User;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-14T08:31:00+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class EndUsersMapperImpl implements EndUsersMapper {

    @Override
    public EndUsers toEndUsers(EndUsersCreationRequest request) {
        if ( request == null ) {
            return null;
        }

        EndUsers.EndUsersBuilder endUsers = EndUsers.builder();

        endUsers.fullName( request.getFullName() );
        endUsers.age( request.getAge() );
        endUsers.bloodType( request.getBloodType() );
        endUsers.weight( request.getWeight() );
        endUsers.gender( request.getGender() );
        endUsers.height( request.getHeight() );
        endUsers.birthDate( request.getBirthDate() );
        endUsers.avatar( request.getAvatar() );

        return endUsers.build();
    }

    @Override
    public EndUsersResponse toEndUsersResponse(EndUsers endUsers) {
        if ( endUsers == null ) {
            return null;
        }

        EndUsersResponse.EndUsersResponseBuilder endUsersResponse = EndUsersResponse.builder();

        endUsersResponse.id( endUsers.getId() );
        endUsersResponse.user( userToUserResponse( endUsers.getUser() ) );
        endUsersResponse.fullName( endUsers.getFullName() );
        endUsersResponse.age( endUsers.getAge() );
        endUsersResponse.bloodType( endUsers.getBloodType() );
        endUsersResponse.weight( endUsers.getWeight() );
        endUsersResponse.gender( endUsers.getGender() );
        endUsersResponse.height( endUsers.getHeight() );
        endUsersResponse.birthDate( endUsers.getBirthDate() );
        endUsersResponse.avatar( endUsers.getAvatar() );

        return endUsersResponse.build();
    }

    @Override
    public List<EndUsersResponse> toEndUsersResponseList(List<EndUsers> endUsersList) {
        if ( endUsersList == null ) {
            return null;
        }

        List<EndUsersResponse> list = new ArrayList<EndUsersResponse>( endUsersList.size() );
        for ( EndUsers endUsers : endUsersList ) {
            list.add( toEndUsersResponse( endUsers ) );
        }

        return list;
    }

    @Override
    public void updateEndUsers(EndUsers endUsers, EndUsersUpdateRequest request) {
        if ( request == null ) {
            return;
        }

        endUsers.setFullName( request.getFullName() );
        endUsers.setAge( request.getAge() );
        endUsers.setBloodType( request.getBloodType() );
        endUsers.setWeight( request.getWeight() );
        endUsers.setGender( request.getGender() );
        endUsers.setHeight( request.getHeight() );
        endUsers.setBirthDate( request.getBirthDate() );
        endUsers.setAvatar( request.getAvatar() );
    }

    @Override
    public void patchEndUsers(EndUsers endUsers, EndUsersPatchRequest request) {
        if ( request == null ) {
            return;
        }

        if ( request.getFullName() != null ) {
            endUsers.setFullName( request.getFullName() );
        }
        if ( request.getAge() != null ) {
            endUsers.setAge( request.getAge() );
        }
        if ( request.getBloodType() != null ) {
            endUsers.setBloodType( request.getBloodType() );
        }
        if ( request.getWeight() != null ) {
            endUsers.setWeight( request.getWeight() );
        }
        if ( request.getGender() != null ) {
            endUsers.setGender( request.getGender() );
        }
        if ( request.getHeight() != null ) {
            endUsers.setHeight( request.getHeight() );
        }
        if ( request.getBirthDate() != null ) {
            endUsers.setBirthDate( request.getBirthDate() );
        }
        if ( request.getAvatar() != null ) {
            endUsers.setAvatar( request.getAvatar() );
        }
    }

    protected Set<String> rolesSetToStringSet(Set<Roles> set) {
        if ( set == null ) {
            return null;
        }

        Set<String> set1 = new LinkedHashSet<String>( Math.max( (int) ( set.size() / .75f ) + 1, 16 ) );
        for ( Roles roles : set ) {
            set1.add( mapRolesToString( roles ) );
        }

        return set1;
    }

    protected UserResponse userToUserResponse(User user) {
        if ( user == null ) {
            return null;
        }

        UserResponse.UserResponseBuilder userResponse = UserResponse.builder();

        userResponse.id( user.getId() );
        userResponse.email( user.getEmail() );
        userResponse.name( user.getName() );
        userResponse.roles( rolesSetToStringSet( user.getRoles() ) );

        return userResponse.build();
    }
}
