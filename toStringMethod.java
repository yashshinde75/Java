//Returns the string representation of the object
//method of object class
class Student3{
	int rollno;
	String name;

	Student3(int rollno,String name){
		this.rollno = rollno;
		this.name = name;
	}
	public String toString(){
		return rollno + "\t" + name;  
	}
	public static void main(String arg[]){
		Student3 S = new Student3(12,"abc");
		System.out.println("Student details");
		System.out.println(S);    // call goes to toString() by default
	}
}

// o/p :-
/*
	Student details
	12    abc
*/