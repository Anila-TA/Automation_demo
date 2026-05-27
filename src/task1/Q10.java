//Write a program to check a 3 digit number is armstrong or not
package task1;

public class Q10 {

	public static void main(String[] args) {
		int num=153,sum=0,rem=0,temp=num;
		while(num>0) {
			rem=num%10;
			sum=sum+rem*rem*rem;
			num=num/10;	
		}
				
		if(sum == temp) {
			System.out.println("Entered number is armstrong");
		}
		else {
			System.out.println("Entered number is not armstrong");
		}

	}

}
