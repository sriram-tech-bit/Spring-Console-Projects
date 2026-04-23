package com.pwioi.live;

public class Department {
	private int departId;
	private String location;
	private String country;
	private Employee emp[];
	public Department(int departId, String location, String country, Employee[] emp) {
		super();
		this.departId = departId;
		this.location = location;
		this.country = country;
		this.emp = emp;
	}
	public int getDepartId() {
		return departId;
	}
	public String getLocation() {
		return location;
	}
	public String getCountry() {
		return country;
	}
	public Employee[] getEmp() {
		return emp;
	}
     public String toString() {
    	 String res="Department Details"+"\n"+"DepatmentId:"+departId+"\n"+"DepartLocation:"+location+"\n"+
                     "Departmentcontry: "+country +"\n"+
    			 "Employee Details: "+"\n";
    			 for(Employee ele : emp){
    		    res+=ele+"\n";
    		 
    		 
    	 }
    	 return res;
    	
     }
	
}
