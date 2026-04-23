package com.app;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.app.in.Teacher;
@Component
@Primary
public class TeacherB  implements  Teacher{

	@Value("890")
       private int id;
	@Value("kavitha")
	private String name;
	@Override
	public String toString() {
		return "TeacherB [id=" + id + ", name=" + name + "]";
	}
	
	
}
