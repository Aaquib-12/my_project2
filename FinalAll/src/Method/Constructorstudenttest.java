package Method;

import Constructor.Student;

public class Constructorstudenttest {
	public static void main(String[] args) {
		Student s1=new Student(125, "Aaquib", 98.5f);
		s1.display();
		Student s2=new Student(95.5f, "Sheikh", 101);
		s2.display();
		Student s3=new Student();
		s3.display();
	}

}
