package org.subbumaaya.service;

import java.util.List;

import org.subbumaaya.dto.PersonRequest;
import org.subbumaaya.dto.PersonResponse;

public interface PersonService {

	PersonResponse addPersonDetails(PersonRequest personRequest);
	
	PersonResponse getPersonDetails(Long id);
	
	List<PersonResponse> getPersonsDetails();
	
	PersonResponse updatePersonDetails(Long id  , PersonRequest personRequest);
	
	PersonResponse patchPersonDetails(Long id , PersonRequest personRequest);
	
	void deletePersonDetails(Long id);

}
