package org.subbumaaya.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.subbumaaya.dto.PersonDetailsResponse;
import org.subbumaaya.dto.PersonRequest;
import org.subbumaaya.dto.PersonResponse;
import org.subbumaaya.entity.Person;

@Mapper(componentModel = "spring")
public interface PersonMapper {

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "passport", ignore = true)
	Person toPerson(PersonRequest personRequest);

	@Mapping(target = "passportResponse", ignore = true)
	PersonResponse toPersonResponse(Person person);

	PersonDetailsResponse toPersonDetailsResponse(Person person);

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "passport", ignore = true)
	void updatePerson(PersonRequest personRequest, @MappingTarget Person person);

	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	@Mapping(target = "id", ignore = true)
	@Mapping(target = "passport", ignore = true)
	void patchPerson(PersonRequest personRequest, @MappingTarget Person person);

}
