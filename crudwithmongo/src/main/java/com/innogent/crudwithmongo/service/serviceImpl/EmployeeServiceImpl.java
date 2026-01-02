package com.innogent.crudwithmongo.service.serviceImpl;

import com.innogent.crudwithmongo.dao.EmployeeDao;
import com.innogent.crudwithmongo.dto.request.EmployeeRequestDto;
import com.innogent.crudwithmongo.dto.response.EmployeeResponseDto;
import com.innogent.crudwithmongo.dto.response.ProjectResponseDto;
import com.innogent.crudwithmongo.entity.Employee;
import com.innogent.crudwithmongo.mapper.EmployeeMapper;
import com.innogent.crudwithmongo.mapper.ProjectMapper;
import com.innogent.crudwithmongo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeDao employeeDao;

    @Autowired
    private EmployeeMapper employeeMapper;

    @Autowired
    private ProjectMapper projectMapper;

    @Override
    public EmployeeResponseDto create(EmployeeRequestDto employeeRequestDto) {
        return employeeMapper.toDto(employeeDao.create(employeeMapper.toEntity(employeeRequestDto)));
    }

    @Override
    public EmployeeResponseDto update(String employeeId, String projectId, String companyId) {
        Employee employee = employeeDao.findById(employeeId);
        nullCheck(employee,projectId,companyId);
        return employeeMapper.toDto(employeeDao.create(employee));
    }

    @Override
    public EmployeeResponseDto delete(String id) {
        Employee employee = employeeDao.findById(id);
      if(employee!=null)employeeDao.delete(id);

      return employeeMapper.toDto(employee);
    }

    @Override
    public EmployeeResponseDto findById(String id) {
        return employeeMapper.toDto(employeeDao.findById(id));
    }

    @Override
    public List<EmployeeResponseDto> findAll() {
        return employeeDao.findAll()
                .stream().map(employee -> employeeMapper.toDto(employee)).toList();
    }

    @Override
    public ProjectResponseDto getProjectByEmployeeIdViaProjectRepo(String employeeId) {
        return projectMapper.toDto(employeeDao.getProjectByEmployeeIdViaProjectRepo(employeeId));
    }

    @Override
    public ProjectResponseDto getProjectByEmployeeIdViaEmployeeRepo(String employeeId) {
        return projectMapper.toDto(employeeDao.getProjectByEmployeeIdViaEmployeeRepo(employeeId));
    }

    private void nullCheck(Employee employee, String projectId, String companyId){
        if (projectId != null && !projectId.isEmpty()) {
            employee.setProjectId(projectId);
        }
        if (companyId != null && !companyId.isEmpty()) {
            employee.setCompanyId(companyId);
        }
    }

}
