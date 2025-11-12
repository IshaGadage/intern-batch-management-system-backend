package com.example.demo.Controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Intern;
import com.example.demo.Repository.InternRepository;
import com.example.demo.Service.InternService;

@RestController
@RequestMapping("/api")
public class InternController {
	
	
	@Autowired
    private InternService internService;
	
	@Autowired
	private InternRepository internRepo;

	
   
    @PostMapping("/intern_add")
    public Intern addIntern(@RequestBody Intern intern, @RequestParam Long batchId) {
        return internService.addIntern(intern, batchId);
    }

    
    
    @GetMapping("/intern_show")
    public List<Intern> getAllInterns() {
        return internService.getAllInterns();
    }
    
    @GetMapping("/update_intern")
    public Intern updateIntern(Long id, Intern newIntern) {
    	
    	Intern up = internRepo.findById(id).orElseThrow(()-> new RuntimeException("User not found"));
    	up.setName(newIntern.getName());
    	up.setEmail(newIntern.getEmail());
    	up.setMobile(newIntern.getMobile());
    	up.setIdCardType(newIntern.getIdCardType());
    	up.setBatch(newIntern.getBatch());
		return internRepo.save(up);
    	
    }
    
    @GetMapping("/delete_intern")
    public void deleteIntern(@RequestParam Long id) {
    	internRepo.deleteById(id);
    }

}
