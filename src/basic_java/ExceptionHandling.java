package basic_java;
//Throwable--->Exception(parent to child class)
public class ExceptionHandling {

	public static void main(String[] args) {
		
		try {//Arithmetic exception
		 int a =20,b=0;
		 int c= a/b;
		 System.out.println(c);
		}
		catch (Exception e) {
			System.out.println("Error Message");
		}
		
		try {
			String name= null;
			System.out.println(name.length());
		}
		catch (Exception e1) {
			System.out.println(e1.getMessage());
		}
		System.out.println("Hello ");
	}

}
