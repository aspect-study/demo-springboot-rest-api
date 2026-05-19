package com.aspectjump.programs.problems;

public class AssestmentTest {
	//What is the output of the following program?
	class Deer {
		public Deer() {System.out.print("Deer");}
		public Deer(int age) {System.out.print("DeerAge");}
		private boolean hasHorns() {return false;}
	}
	class Reindeer extends Deer {
		public Reindeer(int age) {System.out.print("Reindeer");}
		public boolean hasHorns() {return true;}
	} 

	public static void main(String[] args) {
		Reindeer deer = new AssestmentTest().new Reindeer(5);
		System.out.println(","+deer.hasHorns());
	}
}
//Which of the following statements are true? (Choose all that apply)

//A. Checked exceptions are intended to be thrown by the JVM 
//(and not the programmer).
//B. Checked exceptions are required to be caught or declared.
//C. Errors are intended to be thrown by the JVM (and not the programmer).
//D. Errors are required to be caught or declared.
//E. Runtime exceptions are intended to be thrown by the JVM 
//(and not the programmer).
//F. Runtime exceptions are required to be caught or declared.


