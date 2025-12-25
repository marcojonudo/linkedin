package marco.linkedin.mapstruct.dateformat;

import marco.linkedin.mapstruct.UserDTO;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UserDateFormatMapperMapperTest {
    @Test
    void shouldMapUserToUserDTO() {
        LocalDate dateOfBirth = LocalDate.of(2000, 1, 1);

        User user = new User("1234", "Rand", List.of("al'Thor"), dateOfBirth.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));

        UserDTO userDTO = UserDateFormatMapper.INSTANCE.userToUserDTO(user);

        assertEquals(Integer.parseInt(user.code()), userDTO.code());
        assertEquals(user.name(), userDTO.name());
        assertEquals(user.surnames(), userDTO.surnames());
        assertEquals(dateOfBirth, userDTO.dateOfBirth());
    }
}
