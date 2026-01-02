package com.innogent.crudwithmongo.repository;

import com.innogent.crudwithmongo.entity.Company;
import com.innogent.crudwithmongo.entity.Employee;
import com.innogent.crudwithmongo.entity.Project;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompanyRepository extends MongoRepository<Company, String> {
        Company findCompanyByName(String name);

        Company findCompanyById(String id);

        @Aggregation(pipeline = {
                        "{ $match: { _id: ?0 }}",
                        "{ $unwind: '$projectIds' }",
                        "{ $addFields: { projectIdObj: { $toObjectId: '$projectIds' } } }",
                        "{ $lookup: { from: 'project', localField: 'projectIdObj', foreignField: '_id', as: 'project' }}",
                        "{ $unwind: '$project' }",
                        "{ $replaceRoot: { newRoot: '$project' }}"
        })
        List<Project> getAllProjectsByCompanyId(String companyId);

        @Aggregation(pipeline = {
                        "{ $match: { _id: ?0 }}",
                        "{ $unwind: '$employeesIds' }",
                        "{ $addFields: { employeeIdObj: { $toObjectId: '$employeesIds' } } }",
                        "{ $lookup: { from: 'employee', localField: 'employeeIdObj', foreignField: '_id', as: 'employee' }}",
                        "{ $unwind: '$employee' }",
                        "{ $replaceRoot: { newRoot: '$employee' }}"
        })
        List<Employee> getAllEmployeesByCompanyId(String companyId);
}
