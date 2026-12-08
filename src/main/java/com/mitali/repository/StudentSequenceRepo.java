package com.mitali.repository;

import com.mitali.entity.StudentSequence;
import org.springframework.data.repository.CrudRepository;

public interface StudentSequenceRepo extends CrudRepository<StudentSequence,Integer> {
}
