package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.Batch;
import com.example.demo.Entity.Intern;

import java.time.LocalDate;


@Repository
public interface InternRepository extends JpaRepository<Intern, Long> {

	//find intern by date & card type
	List<Intern> findByDateOfJoiningAndIdCardType(LocalDate dateOfJoining, String idCardType);;

	
	//find by batch
	List<Intern> findByBatch(Batch batch);
	
	// find by Batch Id
	
	List<Intern> findByBatchAndIdCardType(Batch batch, String idCardType);

}
