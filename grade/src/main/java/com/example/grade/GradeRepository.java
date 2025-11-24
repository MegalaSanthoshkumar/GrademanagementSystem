package com.example.grade;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.lang.String;

@Repository
public interface GradeRepository extends MongoRepository<Grade,String>{

    
} 
