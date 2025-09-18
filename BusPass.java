package com.qsp.Smart_Bus_Pass.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@ToString
public class BusPass {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String userName;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private String qrCodePath;


    
    
    
	
		
	}  

