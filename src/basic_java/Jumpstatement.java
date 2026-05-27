//break continue
package basic_java;

public class Jumpstatement {

	public static void main(String[] args) {
		
		for(int i=1;i<=10;i++) {
			if(i==5) {
//				break;
				continue;
			}
			System.out.println(i);
		}
	}

}
