package org.subbumaaya.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.subbumaaya.dto.PassportDetailsResponse;
import org.subbumaaya.dto.PassportRequest;
import org.subbumaaya.dto.PassportResponse;
import org.subbumaaya.entity.Passport;

@Mapper(componentModel = "spring")
public interface PassportMapper {

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "person", ignore = true)
	Passport toPassport(PassportRequest passportRequest);

	PassportResponse toPassportResponse(Passport passport);

	@Mapping(target = "personDetailsResponse", ignore = true)
	PassportDetailsResponse toPassportDetailsResponse(Passport passport);

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "person", ignore = true)
	void updatePassport(PassportRequest passportRequest, @MappingTarget Passport passport);

	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	@Mapping(target = "id", ignore = true)
	@Mapping(target = "person", ignore = true)
	void patchPassport(PassportRequest passportRequest, @MappingTarget Passport passport);
}
