package marco.linkedin.mapstruct.automaticmapping;

import marco.linkedin.mapstruct.User;
import marco.linkedin.mapstruct.UserDTO;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UserAutomaticMapperTest {
    @Test
    void shouldMapUserToUserDTO() {
        User user = new User("1234", "Rand", List.of("al'Thor"), LocalDate.of(2000, 1, 1));

        UserDTO userDTO = UserAutomaticMapper.INSTANCE.userToUserDTO(user);

        assertEquals(Integer.parseInt(user.code()), userDTO.code());
        assertEquals(user.name(), userDTO.name());
        assertEquals(user.surnames(), userDTO.surnames());
        assertEquals(user.dateOfBirth(), userDTO.dateOfBirth());
    }
}
