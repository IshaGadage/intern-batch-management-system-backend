package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.Intern;

@Service
public interface InternService {
	
	// Add intern with batch ID
    Intern addIntern(Intern intern,Long batchId);
    
	List<Intern> getAllInterns(); 
}
