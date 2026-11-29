package org.subbumaaya.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.subbumaaya.dto.PassportDetailsResponse;
import org.subbumaaya.dto.PassportRequest;
import org.subbumaaya.dto.PersonDetailsResponse;
import org.subbumaaya.entity.Passport;
import org.subbumaaya.entity.Person;
import org.subbumaaya.mapper.PassportMapper;
import org.subbumaaya.mapper.PersonMapper;
import org.subbumaaya.repository.PassportRepository;
import org.subbumaaya.service.PassportService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PassportServiceImpl implements PassportService {

	private final PassportRepository passportRepository;

	private final PassportMapper passportMapper;

	private final PersonMapper personMapper;

	@Override
	public PassportDetailsResponse getPassportDetails(Long id) {
		Passport passport = passportRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "id not found"));

		PersonDetailsResponse personDetailsResponse = personMapper.toPersonDetailsResponse(passport.getPerson());

		PassportDetailsResponse passportDetailsResponse = passportMapper.toPassportDetailsResponse(passport);

		passportDetailsResponse.setPersonDetailsResponse(personDetailsResponse);

		return passportDetailsResponse;
	}

	@Override
	public List<PassportDetailsResponse> getAllPassportDetails() {

		List<Passport> list = passportRepository.findAll();

		List<PassportDetailsResponse> listOfPassRes = new ArrayList<>();

		for (Passport passport : list) {
			PersonDetailsResponse personDetailsResponse = personMapper.toPersonDetailsResponse(passport.getPerson());

			PassportDetailsResponse passportDetailsResponse = passportMapper.toPassportDetailsResponse(passport);

			passportDetailsResponse.setPersonDetailsResponse(personDetailsResponse);

			listOfPassRes.add(passportDetailsResponse);
		}

		return listOfPassRes;
	}

	@Override
	public PassportDetailsResponse addPassport(PassportRequest passportRequest) {

		Person person = personMapper.toPerson(passportRequest.getPersonRequest());

		Passport passport = passportMapper.toPassport(passportRequest);

		person.setPassport(passport);

		passport.setPerson(person);

		Passport savedPassport = passportRepository.save(passport);

		PersonDetailsResponse personDetailsResponse = personMapper.toPersonDetailsResponse(savedPassport.getPerson());

		PassportDetailsResponse passportDetailsResponse = passportMapper.toPassportDetailsResponse(savedPassport);

		passportDetailsResponse.setPersonDetailsResponse(personDetailsResponse);

		return passportDetailsResponse;
	}

	@Override
	public void deletePassport(Long id) {

		if (!passportRepository.existsById(id))
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "id not found");
		passportRepository.deleteById(id);

	}

	@Override
	public PassportDetailsResponse updatePassportDetails(Long id, PassportRequest passportRequest) {

		Passport passport = passportRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "id not found"));

		Person person = passport.getPerson();

		passportMapper.updatePassport(passportRequest, passport);

		personMapper.updatePerson(passportRequest.getPersonRequest(), person);

		passport.setPerson(person);

		person.setPassport(passport);

		Passport updatedPassport = passportRepository.save(passport);

		PassportDetailsResponse passportDetailsResponse = passportMapper.toPassportDetailsResponse(updatedPassport);

		PersonDetailsResponse personDetailsResponse = personMapper.toPersonDetailsResponse(updatedPassport.getPerson());

		passportDetailsResponse.setPersonDetailsResponse(personDetailsResponse);

		return passportDetailsResponse;
	}

	@Override
	public PassportDetailsResponse patchPassportDetails(Long id, PassportRequest passportRequest) {

		Passport passport = passportRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "id not found"));

		Person person = passport.getPerson();

		passportMapper.patchPassport(passportRequest, passport);

		personMapper.patchPerson(passportRequest.getPersonRequest(), person);

		person.setPassport(passport);
		
		passport.setPerson(person);


		Passport updatedPassport = passportRepository.save(passport);

		PassportDetailsResponse passportDetailsResponse = passportMapper.toPassportDetailsResponse(updatedPassport);

		PersonDetailsResponse personDetailsResponse = personMapper.toPersonDetailsResponse(updatedPassport.getPerson());

		passportDetailsResponse.setPersonDetailsResponse(personDetailsResponse);

		return passportDetailsResponse;
	}

}
