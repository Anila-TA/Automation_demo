package basic_java;

public class Operators {

	public static void main(String[] args) {
		//Arithmetic operators
		int a =20,b=10;
		System.out.println("Value of a+b= "+(a+b));
		System.out.println("Value of a-b= "+(a-b));
		System.out.println("Value of a*b= "+(a*b));
		System.out.println("Value of a/b= "+(a/b));
		System.out.println("Value of a%b= "+(a%b));
		
		//Relational Operators
		System.out.println("Is a greater than b: "+(a>b));
		System.out.println("Is a less than b: "+(a<b));
		System.out.println("Is a greater than or equal to b: "+(a>=b));
		System.out.println("Is a less than or equal  to b: "+(a<=b));
		System.out.println("Is a equal to b: "+(a==b));
		System.out.println("Is a not equal to b: "+(a!=b));
		
		//Assignment Operators
		System.out.println("Value of a+=b: "+(a+=b));
		System.out.println("Value of a-=b: "+(a-=b));
		System.out.println("Value of a*=b: "+(a*=b));
		System.out.println("Value of a/=b: "+(a/=b));
		
		//Logical Operator
		String userName="Abcd";
		String password="Abc1234";
		System.out.println((userName=="Abcd")&&(password=="Abc1234"));
		System.out.println((userName=="Abcd")|| (password=="Abc"));
		System.out.println(!(userName=="Abcd"));
		
		//Unary Operator
		int z=9;
		System.out.println(z++);//postincrement
		System.out.println(++z);//preincrement
		System.out.println(z--);//postdecrement
		System.out.println(--z);//predecrement
		
		//Ternary operator
		int c1=10,c2=20;
		String st=c1>c2?"c1 is greater":"c2 is greater";
		System.out.println(st);
		
		
	}

}
