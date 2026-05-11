package com.kushlav.jobPortal.company;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/companies")
public class companyController {

    @GetMapping(version = "1.0")
    public ResponseEntity<String> getAllcompanies(){
        return ResponseEntity.ok("Updated Companies List");
    }
}
