package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.Batch;

@Repository
public interface BatchRepository  extends JpaRepository<Batch, Long>{

}
