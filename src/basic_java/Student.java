package basic_java;

public class Student {
	int id;//Instance variable
	String name;

	public static void main(String[] args) {
		Student st1=new Student();
		st1.id=101;
		st1.name="Anila";
		st1.detailsStudent();
		
		Student st2=new Student();
		st2.id=102;
		st2.name="Anit";
		st2.detailsStudent();
		
		Student st3=new Student();
		st3.id=103;
		st3.name="Ajin";
		st3.detailsStudent();
	
	}
	public void detailsStudent() {
		System.out.println(id);
		System.out.println(name);
	}

}
