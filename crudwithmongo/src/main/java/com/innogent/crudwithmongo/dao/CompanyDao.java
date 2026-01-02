package com.innogent.crudwithmongo.dao;

import com.innogent.crudwithmongo.entity.Company;
import com.innogent.crudwithmongo.entity.Employee;
import com.innogent.crudwithmongo.entity.Project;
import com.innogent.crudwithmongo.repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CompanyDao {
    @Autowired
    private CompanyRepository companyRepository;

    public Company create(Company company) {
        return companyRepository.save(company);
    }

    public Company update(Company company) {
        return companyRepository.save(company);
    }

    public void delete(Company company) {
        companyRepository.delete(company);
    }

    public Company findById(String id) {
        return companyRepository.findCompanyById(id);
    }

    public List<Company> findAll() {
        return companyRepository.findAll();
    }

    public List<Project> findAllProjectByCompanyId(String companyId) {
        return companyRepository.getAllProjectsByCompanyId(companyId);
    }

    public Company findByName(String name) {
        return companyRepository.findCompanyByName(name);
    }

    public List<Employee> findAllEmployeesByCompanyId(String companyId) {
        return companyRepository.getAllEmployeesByCompanyId(companyId);
    }

}
