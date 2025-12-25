package marco.linkedin.mapstruct.dateformat;

import marco.linkedin.mapstruct.UserDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserDateFormatMapper {

    UserDateFormatMapper INSTANCE = Mappers.getMapper(UserDateFormatMapper.class);

    @Mapping(source = "dateOfBirth", target = "dateOfBirth", dateFormat = "dd/MM/yyyy")
    UserDTO userToUserDTO(User user);
}
