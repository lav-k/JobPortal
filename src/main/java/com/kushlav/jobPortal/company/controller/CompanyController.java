package com.kushlav.jobPortal.company.controller;

import com.kushlav.jobPortal.dto.CompanyDto;
import com.kushlav.jobPortal.company.service.ICompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/companies")
@RequiredArgsConstructor
//@CrossOrigin(origins = "http://localhost:5173")
public class CompanyController {

    private final ICompanyService companyService;

//    @Autowired //Optional
//    public companyController(ICompanyService companyService) {
//        this.companyService = companyService;
//    }


    @GetMapping(path = "/public", version = "1.0")
    public ResponseEntity<List<CompanyDto>> getAllcompanies(){
        List<CompanyDto> companyList = companyService.getAllCompanies();
        return ResponseEntity.ok().body(companyList);
    }


}
