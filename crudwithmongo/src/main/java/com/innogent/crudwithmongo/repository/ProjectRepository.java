package com.innogent.crudwithmongo.repository;

import com.innogent.crudwithmongo.entity.Project;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectRepository extends MongoRepository<Project,String> {
    Project findProjectById(String id);

}
