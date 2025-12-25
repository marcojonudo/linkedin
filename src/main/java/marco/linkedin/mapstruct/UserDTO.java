package marco.linkedin.mapstruct;

import java.time.LocalDate;
import java.util.List;

public record gsUserDTO(
	int code,
	String name,
	List<String> surnames,
	LocalDate dateOfBirth) {}