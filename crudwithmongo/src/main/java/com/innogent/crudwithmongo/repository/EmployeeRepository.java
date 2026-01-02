package com.innogent.crudwithmongo.repository;

import com.innogent.crudwithmongo.entity.Employee;
import com.innogent.crudwithmongo.entity.Project;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends MongoRepository<Employee, String> {
    Employee getEmployeeById(String id);

    @Aggregation(pipeline = {
            "{ $match: { _id: ?0 } }",
            "{ $addFields: { projectIdObj: { $toObjectId: '$projectId' } } }",
            "{ $lookup: { from: 'project', localField: 'projectIdObj', foreignField: '_id', as: 'project' } }",
            "{ $unwind: '$project' }",
            "{ $replaceRoot: { newRoot: '$project' } }"
    })
    Project getProjectEmployeeId(String employeeId);

}
