package com.mitali.service;

import com.mitali.repository.StudentSequenceRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentSequenceService {

    @Autowired
    private StudentSequenceRepo studentSequenceRepo;
    //
}
