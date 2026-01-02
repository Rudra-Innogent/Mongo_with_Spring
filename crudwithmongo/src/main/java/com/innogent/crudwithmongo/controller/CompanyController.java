package com.innogent.crudwithmongo.controller;

import com.innogent.crudwithmongo.dto.request.CompanyRequestDto;
import com.innogent.crudwithmongo.dto.response.CompanyResponseDto;
import com.innogent.crudwithmongo.dto.response.EmployeeResponseDto;
import com.innogent.crudwithmongo.dto.response.ProjectResponseDto;
import com.innogent.crudwithmongo.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/company")
public class CompanyController {
    @Autowired
    private CompanyService companyService;

    @PostMapping("/create")
    public ResponseEntity<CompanyResponseDto> create(@RequestBody CompanyRequestDto company) {
        return ResponseEntity.ok(companyService.create(company));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<CompanyResponseDto> delete(@PathVariable String id) {
       return ResponseEntity.ok(companyService.delete(id));
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<CompanyResponseDto> getById(@PathVariable String id) {
        return ResponseEntity.ok(companyService.findById(id));
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<CompanyResponseDto>> getAll() {
        return ResponseEntity.ok(companyService.findAll());
    }

    @GetMapping("/getAllEmployeesByCompanyId/{id}")
    public ResponseEntity<List<EmployeeResponseDto>> getAllEmployeesByCompanyId(@PathVariable String id) {
        return ResponseEntity.ok(companyService.findAllEmployeesByCompanyId(id));
    }

    @GetMapping("/getAllProjectsByCompanyId/{id}")
    public ResponseEntity<List<ProjectResponseDto>> getAllProjectsByCompanyId(@PathVariable String id) {
        return ResponseEntity.ok(companyService.findAllProjectsByCompanyId(id));
    }

    @PutMapping("/update/{companyId}")
    public ResponseEntity<CompanyResponseDto> update(@PathVariable String companyId, @RequestParam(required = false) List<String> employeeIds,
            @RequestParam(required = false) List<String> projectIds) {
        return ResponseEntity.ok(companyService.update(companyId, employeeIds, projectIds));
    }
}
