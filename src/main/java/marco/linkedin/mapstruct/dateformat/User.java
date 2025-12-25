package marco.linkedin.mapstruct.dateformat;

import java.util.List;

public record User(
	String code,
	String name,
	List<String> surnames,
	String dateOfBirth) {}