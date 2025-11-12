package com.example.demo.Entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Intern {
	
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private Long id;
	
	
	private  String name;
	private String email;
	private String mobile;
	
	@Column(name= "id_card_type")
	private String idCardType;

	@Column(name ="intern_id", unique = true)
	private String internId;
	
	@Column(name="date_of_joining")
	private LocalDate dateOfJoining;
	
	@ManyToOne
	@JoinColumn(name = "batch_id")
	@JsonBackReference
	private Batch batch;
	// --- Constructors ---
    public Intern() {}

    public Intern(String name, String email, String mobile, String idCardType, LocalDate dateOfJoining, Batch batch) {
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.idCardType = idCardType;
        this.dateOfJoining = dateOfJoining;
        this.batch = batch;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getIdCardType() {
		return idCardType;
	}

	public void setIdCardType(String idCardType) {
		this.idCardType = idCardType;
	}

	public String getInternId() {
		return internId;
	}

	public void setInternId(String internId) {
		this.internId = internId;
	}

	public LocalDate getDateOfJoining() {
		return dateOfJoining;
	}

	public void setDateOfJoining(LocalDate dateOfJoining) {
		this.dateOfJoining = dateOfJoining;
	}

	public Batch getBatch() {
		return batch;
	}

	public void setBatch(Batch batch) {
		this.batch = batch;
	}
	
    
}
