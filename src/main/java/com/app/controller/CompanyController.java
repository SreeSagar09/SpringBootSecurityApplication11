package com.app.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.CompanyDTO;
import com.app.model.Company;
import com.app.service.CompanyService;
import com.app.util.CommonUtil;

@RestController
@RequestMapping(path = "/company")
public class CompanyController {

	@Autowired
	private CompanyService companyService;

	@PostMapping(path = "/saveCompany")
	public ResponseEntity<Map<String, Object>> saveCompany(@RequestBody CompanyDTO companyDTO){

		ResponseEntity<Map<String, Object>> responseEntity = null;
		try {
			Company company = companyService.saveCompany(companyDTO);

			companyDTO = companyService.buildCompanyDTO(company);

			responseEntity = new ResponseEntity<Map<String,Object>>(Map.of("company", companyDTO), HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			responseEntity = new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return responseEntity;
	}

	@PutMapping(path = "/updateCompany")
	public ResponseEntity<Map<String, Object>> updateCompany(@RequestBody CompanyDTO companyDTO){

		ResponseEntity<Map<String, Object>> responseEntity = null;
		try {
			Company company = CommonUtil.getCurrentCompany();

			companyDTO.setCompanyApiKey(company.getCompanyApiKey());
			
			company = companyService.updateCompany(companyDTO);
			
			companyDTO = companyService.buildCompanyDTO(company);

			responseEntity = new ResponseEntity<Map<String,Object>>(Map.of("company", companyDTO), HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			responseEntity = new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return responseEntity;
	}

	@GetMapping(path = "/getCompany")
	public ResponseEntity<Map<String, Object>> getCompany(){

		ResponseEntity<Map<String, Object>> responseEntity = null;
		try {
			Company company = CommonUtil.getCurrentCompany();
			CompanyDTO companyDTO = companyService.getCompany(company.getCompanyId());

			responseEntity = new ResponseEntity<Map<String,Object>>(Map.of("company", companyDTO), HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			responseEntity = new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return responseEntity;
	}
}