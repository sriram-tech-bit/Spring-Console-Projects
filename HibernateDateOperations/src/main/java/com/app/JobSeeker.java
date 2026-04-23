package com.app;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name="sriram")
public class JobSeeker {
	
	private String jsname;
	private String jsAdr;
	@Id
	
	private int jsid;
	
	LocalDate dob;
	LocalTime doj;
	LocalDate dom;
	public String getJsname() {
		return jsname;
	}
	public void setJsname(String jsname) {
		this.jsname = jsname;
	}
	public String getJsAdr() {
		return jsAdr;
	}
	public void setJsAdr(String jsAdr) {
		this.jsAdr = jsAdr;
	}
	public int getJsid() {
		return jsid;
	}
	public void setJsid(int jsid) {
		this.jsid = jsid;
	}
	public LocalDate getDob() {
		return dob;
	}
	public void setDob(LocalDate dob) {
		this.dob = dob;
	}
	public LocalTime getDoj() {
		return doj;
	}
	public void setDoj(LocalTime doj) {
		this.doj = doj;
	}
	public LocalDate getDom() {
		return dom;
	}
	public void setDom(LocalDate dom) {
		this.dom = dom;
	}
	
	

}
