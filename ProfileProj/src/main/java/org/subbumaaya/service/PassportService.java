package org.subbumaaya.service;

import java.util.List;

import org.subbumaaya.dto.PassportDetailsResponse;
import org.subbumaaya.dto.PassportRequest;

public interface PassportService {
	
	PassportDetailsResponse getPassportDetails(Long id);
	
	List<PassportDetailsResponse> getAllPassportDetails();
	
	PassportDetailsResponse addPassport(PassportRequest passportRequest);
	
	PassportDetailsResponse updatePassportDetails(Long id , PassportRequest passportRequest);
	
	PassportDetailsResponse patchPassportDetails(Long id , PassportRequest passportRequest);
	
	void deletePassport(Long id);

}
