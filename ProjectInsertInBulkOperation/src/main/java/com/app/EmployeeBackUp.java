package com.app;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@Entity
@Table

public class EmployeeBackUp {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	  private int id;
	 private String empname;
	 private String empdept;
	
	 private int empid;
	

}
