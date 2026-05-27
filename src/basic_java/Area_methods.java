package basic_java;

public class Area_methods {

	public static void main(String[] args) {
		Area_methods ob = new Area_methods();
		 ob.areaCir();
		 ob.areaRect(10, 20);
		 System.out.println(ob.areaSquare(4));
		 System.out.println(ob.areaTriangle());
	}
	
	public void areaCir() {
		double r=3;
		double area=3.14*r*r;
		System.out.println(area);
	}
	public void areaRect(int l,int b) {
		int area =l*b;
		System.out.println(area);
	}
	
	public double areaTriangle() {
		double b=10;
		double h=20;
		double area =0.5*b*h;
		return area;
	}
	public int areaSquare(int a) {
		int area =a*a;
		return area;
	}
	

}
