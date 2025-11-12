package com.example.demo.Controller;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Batch;
import com.example.demo.Entity.Intern;
import com.example.demo.Repository.BatchRepository;
import com.example.demo.Repository.InternRepository;

@RestController
@RequestMapping("/batches")
public class BatchController {

	
	@Autowired
	private BatchRepository batchRepo;
	
	@Autowired
	private InternRepository internRepo;
	
	 @PostMapping("/add")
	    public Batch createBatch(@RequestParam String startDate, @RequestParam String name) {
	        Batch batch = new Batch();
	        LocalDate start = LocalDate.parse(startDate);
	        batch.setStartDate(start);
	        batch.setEndDate(start.plusMonths(6)); // End date = start + 6 months
	       batch.setBatchName(name);
	        return batchRepo.save(batch);
	    }
	 
	 @GetMapping("/show_list")
	 public List<Batch> getAllBatches(){
		return batchRepo.findAll();
		
	 }
	 
	 @GetMapping("/details")
	    public List<Map<String, Object>> getBatchDetails() {
	        List<Batch> batches = batchRepo.findAll();
	        return batches.stream().map(batch -> {
	            Map<String, Object> map = new HashMap<>();
	            map.put("batchStartDate", batch.getStartDate());
	            map.put("batchEndDate", batch.getEndDate());
	            List<Intern> interns = internRepo.findByBatch(batch);
	            map.put("totalInterns", interns.size());
	            map.put("interns", interns);
	            return map;
	        }).toList();
	    }
	
}
