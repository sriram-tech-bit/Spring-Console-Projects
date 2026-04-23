package com.app;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
@Entity
@NamedQueries(value={
		@NamedQuery(name="EmployeeBackUp.FindAll",query="insert into EmployeeBackUp"
				+ "(empid,empname,empdept) "
					  		+ "select  w.empid,w.empname,w.empdept from Workers w")
	})
public class Workers {
	
	private String empname;
	 private String empdept;
	 @Id
	 private int empid;

}
