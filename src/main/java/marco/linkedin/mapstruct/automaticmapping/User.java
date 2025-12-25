package marco.linkedin.mapstruct.automaticmapping;

import java.time.LocalDate;
import java.util.List;

public record User(
	String code,
	String name,
	List<String> surnames,
	LocalDate dateOfBirth) {}