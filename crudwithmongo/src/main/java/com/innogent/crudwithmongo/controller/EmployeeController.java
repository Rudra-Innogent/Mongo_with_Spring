package com.innogent.crudwithmongo.controller;

import com.innogent.crudwithmongo.dto.request.EmployeeRequestDto;
import com.innogent.crudwithmongo.dto.response.EmployeeResponseDto;
import com.innogent.crudwithmongo.dto.response.ProjectResponseDto;
import com.innogent.crudwithmongo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/create")
    public ResponseEntity<EmployeeResponseDto> create(@RequestBody EmployeeRequestDto employee) {
        return ResponseEntity.ok(employeeService.create(employee));
    }

    @DeleteMapping("/deleteById/{id}")
    public void delete(@PathVariable String id) {
        employeeService.delete(id);
    }

    @GetMapping("/getByid/{id}")
    public ResponseEntity<EmployeeResponseDto> getById(@PathVariable String id) {
        return ResponseEntity.ok(employeeService.findById(id));
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<EmployeeResponseDto>> getAll() {
        return ResponseEntity.ok(employeeService.findAll());
    }

    @GetMapping(value = "/getProject1/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE)

    public ResponseEntity<ProjectResponseDto> getProjectByIdVaiProjectRepo(@PathVariable String id) {
        return ResponseEntity.ok(employeeService.getProjectByEmployeeIdViaProjectRepo(id));
    }

    @GetMapping("/getProject2/{id}")
    public ResponseEntity<ProjectResponseDto> getProjectByIdVaiEmployeeRepo(@PathVariable String id) {
        return ResponseEntity.ok(employeeService.getProjectByEmployeeIdViaEmployeeRepo(id));
    }

    @PutMapping("/update/{employeeId}")
    public ResponseEntity<EmployeeResponseDto> update(@PathVariable String employeeId, @RequestParam(required = false) String projectId,
            @RequestParam(required = false) String companyId) {
        return ResponseEntity.ok(employeeService.update(employeeId, projectId, companyId));
    }

}
