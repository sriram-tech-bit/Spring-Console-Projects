package com.app;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

@Entity
@Table(name="CreationAccount")
public class BankDetails {
	@Column
	@Id
	
	private int accNum;
	@Column
	private String accName;
	@Column
	private String accType;
	@Column
	private long  balance;
	@Version
	private int count;
	@CreationTimestamp
	private LocalDateTime opening;
	@UpdateTimestamp
	private LocalDate udate ;
	public int getAccNum() {
		return accNum;
	}
	public void setAccNum(int accNum) {
		this.accNum = accNum;
	}
	public String getAccName() {
		return accName;
	}
	public void setAccName(String accName) {
		this.accName = accName;
	}
	public String getAccType() {
		return accType;
	}
	public void setAccType(String accType) {
		this.accType = accType;
	}
	public long getBalance() {
		return balance;
	}
	public void setBalance(long balance) {
		this.balance = balance;
	}
	public int getCount() {
		return count;
	}
	
	public LocalDateTime getOpening() {
		return opening;
	}
	
	public LocalDate getUdate() {
		return udate;
	}
	
	
	
	

}
