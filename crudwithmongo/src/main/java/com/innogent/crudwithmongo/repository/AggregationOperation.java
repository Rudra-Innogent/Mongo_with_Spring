package com.innogent.crudwithmongo.repository;

import com.innogent.crudwithmongo.entity.Project;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.aggregation.AddFieldsOperation;
import org.springframework.data.mongodb.core.aggregation.LookupOperation;
import org.springframework.data.mongodb.core.aggregation.MatchOperation;
import org.springframework.data.mongodb.core.aggregation.ReplaceRootOperation;
import org.springframework.data.mongodb.core.aggregation.UnwindOperation;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Repository;

@Repository
public class AggregationOperation {

    @Autowired
    private MongoTemplate mongoTemplate;

    public Project getProjectByEmployeeId(String employeeId) {
        MatchOperation matchOperation = Aggregation.match(Criteria.where("_id").is(employeeId));

        AddFieldsOperation addFieldsOperation = Aggregation.addFields()
                .addField("projectIdObj").withValueOfExpression("toObjectId('$projectId')")
                .build();

        LookupOperation lookupOperation = Aggregation.lookup(
                "project",
                "projectIdObj",
                "_id",
                "project"
        );

        UnwindOperation unwindOperation = Aggregation.unwind("project");

        ReplaceRootOperation replaceRootOperation = Aggregation.replaceRoot("project");

        Aggregation aggregation = Aggregation.newAggregation(
                matchOperation,
                addFieldsOperation,
                lookupOperation,
                unwindOperation,
                replaceRootOperation
        );

        AggregationResults<Project> results = mongoTemplate.aggregate(
                aggregation,
                "employee",
                Project.class
        );

        return results.getUniqueMappedResult();
    }
}