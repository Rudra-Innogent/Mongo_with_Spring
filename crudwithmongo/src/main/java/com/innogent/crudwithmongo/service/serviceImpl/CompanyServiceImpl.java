package com.innogent.crudwithmongo.service.serviceImpl;

import com.innogent.crudwithmongo.dao.CompanyDao;
import com.innogent.crudwithmongo.dto.request.CompanyRequestDto;
import com.innogent.crudwithmongo.dto.response.CompanyResponseDto;
import com.innogent.crudwithmongo.dto.response.EmployeeResponseDto;
import com.innogent.crudwithmongo.dto.response.ProjectResponseDto;
import com.innogent.crudwithmongo.entity.Company;
import com.innogent.crudwithmongo.mapper.CompanyMapper;
import com.innogent.crudwithmongo.mapper.EmployeeMapper;
import com.innogent.crudwithmongo.mapper.ProjectMapper;
import com.innogent.crudwithmongo.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CompanyServiceImpl implements CompanyService {

    @Autowired
    private CompanyDao companyDao;

    @Autowired
    private CompanyMapper companyMapper;

    @Autowired
    private ProjectMapper projectMapper;

    @Autowired
    private EmployeeMapper employeeMapper;

    @Override
    public CompanyResponseDto create(CompanyRequestDto companyRequestDto) {
        return companyMapper.toDto(companyDao.create(companyMapper.toEntity(companyRequestDto)));
    }

    @Override
    public CompanyResponseDto update(String companyId, List<String> employeeIds, List<String> projectIds) {
        Company company = companyDao.findById(companyId);
        nullCheck(company,employeeIds,projectIds);
        return companyMapper.toDto(companyDao.update(company));
    }

    @Override
    public CompanyResponseDto delete(String id) {
        Company company = companyDao.findById(id);
        if (company != null) {
            companyDao.delete(company);
        }
        return companyMapper.toDto(company);
    }

    @Override
    public CompanyResponseDto findById(String id) {
        return companyMapper.toDto(companyDao.findById(id));
    }

    @Override
    public List<CompanyResponseDto> findAll() {
        return companyDao.findAll()
                .stream().map(company -> companyMapper.toDto(company)).toList();
    }

    @Override
    public List<EmployeeResponseDto> findAllEmployeesByCompanyId(String companyId) {
        return companyDao.findAllEmployeesByCompanyId(companyId).stream().map(employee -> employeeMapper.toDto(employee)).toList();
    }

    @Override
    public List<ProjectResponseDto> findAllProjectsByCompanyId(String companyId) {
        return companyDao.findAllProjectByCompanyId(companyId)
                .stream().map(project->projectMapper.toDto(project)).toList();
    }

    private void nullCheck(Company company,List<String> employeeIds, List<String> projectIds){
        if (company.getEmployeesIds() == null) {
            company.setEmployeesIds(new ArrayList<>());
        }
        if (company.getProjectIds() == null) {
            company.setProjectIds(new ArrayList<>());
        }

        if (employeeIds != null && !employeeIds.isEmpty()) {
            for (String employeeId : employeeIds) {
                if (!company.getEmployeesIds().contains(employeeId)) {
                    company.getEmployeesIds().add(employeeId);
                }
            }
        }

        if (projectIds != null && !projectIds.isEmpty()) {
            for (String projectId : projectIds) {
                if (!company.getProjectIds().contains(projectId)) {
                    company.getProjectIds().add(projectId);
                }
            }
        }
    }
}
