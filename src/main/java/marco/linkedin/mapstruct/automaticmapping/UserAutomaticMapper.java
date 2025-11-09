package marco.linkedin.mapstruct.automaticmapping;

import marco.linkedin.mapstruct.User;
import marco.linkedin.mapstruct.UserDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserAutomaticMapper {

    UserAutomaticMapper INSTANCE = Mappers.getMapper(UserAutomaticMapper.class);

    UserDTO userToUserDTO(User user);
}
