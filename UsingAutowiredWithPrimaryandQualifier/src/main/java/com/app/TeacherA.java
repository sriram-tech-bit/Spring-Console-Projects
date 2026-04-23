package com.app;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.app.in.Teacher;
@Component("ta")

public class TeacherA  implements Teacher{
	
	@Value("90")
       private int id;
	@Value("sriram")
	private String  name;
	@Override
	public String toString() {
		return "TeacherA [id=" + id + ", name=" + name + "]";
	}
	
	
}
