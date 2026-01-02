package com.innogent.crudwithmongo.controller;

import com.innogent.crudwithmongo.dto.request.ProjectRequestDto;
import com.innogent.crudwithmongo.dto.response.ProjectResponseDto;
import com.innogent.crudwithmongo.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/project")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @PostMapping("/create")
    public ResponseEntity<ProjectResponseDto> create(@RequestBody ProjectRequestDto project) {
        return ResponseEntity.ok(projectService.create(project));
    }

    @DeleteMapping("/deleteById/{id}")
    public ResponseEntity<ProjectResponseDto> deleteById(@PathVariable String id) {
       return ResponseEntity.ok(projectService.delete(id));
    }

    @GetMapping("/getAllEmployeeIds/{id}")
    public ResponseEntity<List<String>> getAllEmployeeIds(@PathVariable String id) {
        return ResponseEntity.ok(projectService.getAllEmployeeIdsByProjectId(id));
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<ProjectResponseDto>> getAll() {
        return ResponseEntity.ok(projectService.findAllProject());
    }

    @PutMapping("/update/{projectId}")
    public ResponseEntity<ProjectResponseDto> update(@PathVariable String projectId, @RequestParam(required = false) String companyId,
                                     @RequestParam(required = false) List<String> employeeIds) {
        return ResponseEntity.ok(projectService.update(projectId, companyId, employeeIds));
    }
}
