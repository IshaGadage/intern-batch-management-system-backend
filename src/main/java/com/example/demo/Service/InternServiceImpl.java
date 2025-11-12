package com.example.demo.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Batch;
import com.example.demo.Entity.Intern;
import com.example.demo.Repository.BatchRepository;
import com.example.demo.Repository.InternRepository;

@Service
public class InternServiceImpl  implements InternService{

	@Autowired
	private InternRepository internRepo;
	
	@Autowired
	private BatchRepository batchRepository;

	public Intern addIntern(Intern intern, Long batchId) {

	    // 1️⃣ Get batch
	    Batch batch = batchRepository.findById(batchId)
	            .orElseThrow(() -> new RuntimeException("Batch not found"));

	    // 2️⃣ Format date
	    String datePart = intern.getDateOfJoining().format(DateTimeFormatter.ofPattern("yyyyMMdd"));

	    // 3️⃣ Count existing interns
	    int count = internRepo.findByBatchAndIdCardType(batch, intern.getIdCardType()).size();
	    String number = String.format("%03d", count + 1); // 001, 002...

	    // 4️⃣ Prefix
	    String prefix = intern.getIdCardType().equalsIgnoreCase("Premium") ? "EMP" : "TDA";

	    // 5️⃣ Generate ID
	    intern.setInternId(prefix + datePart + "-" + number);

	    // 6️⃣ Set batch & save
	    intern.setBatch(batch);
	    return internRepo.save(intern);
	}

	
	@Override
    public List<Intern> getAllInterns() {
        return internRepo.findAll();
    }
	
}
