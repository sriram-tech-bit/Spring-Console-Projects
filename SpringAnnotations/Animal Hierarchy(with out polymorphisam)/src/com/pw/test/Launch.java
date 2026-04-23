package com.pw.test;

import com.pwioi.live.Deer;
import com.pwioi.live.Monkey;
import com.pwioi.live.Tiger;

public class Launch {

	public static void main(String[] args) {
		 Deer d=new Deer();
		 Tiger t=new Tiger();
		 Monkey m=new Monkey();
		 d.eat();
		 d.sleep();
		 d.foodHabit();
		 t.eat();
		 t.sleep();
		 t.foodHabit();
		 m.eat();
		 m.foodHabit();
		 m.sleep();

	}

}
