package com.innogent.crudwithmongo.dao;

import com.innogent.crudwithmongo.entity.Employee;
import com.innogent.crudwithmongo.entity.Project;
import com.innogent.crudwithmongo.repository.AggregationOperation;
import com.innogent.crudwithmongo.repository.EmployeeRepository;
import com.innogent.crudwithmongo.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeDao {
    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private AggregationOperation aggregationOperation;

    public Employee create(Employee employee) {
        return employeeRepository.save(employee);
    }

    public void delete(String id) {
        employeeRepository.delete(findById(id));
    }

    public Employee findById(String id) {
        return employeeRepository.findById(id).orElseThrow();
    }

    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    public Project getProjectByEmployeeIdViaProjectRepo(String employeeId) {
        return projectRepository.findProjectById(employeeRepository.getEmployeeById(employeeId).getProjectId());
    }

    public Project getProjectByEmployeeIdViaEmployeeRepo(String employeeId) {
     if( aggregationOperation.getProjectByEmployeeId(employeeId)
             .equals(employeeRepository.getProjectEmployeeId(employeeId)))
             System.out.println("Successfully tested aggregation with MongoTemplate");

     return employeeRepository.getProjectEmployeeId(employeeId);
    }

    public Employee update(Employee employee) {
        return employeeRepository.save(employee);
    }

}
