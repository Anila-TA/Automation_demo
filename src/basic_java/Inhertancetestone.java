package basic_java;
import  basic_java.AccessModifier;

class TvRemote{
	public void channel() {//channel
		System.out.println("Channel");
	}
	public void volume() {//volume
		System.out.println("Volume");
	}
}
class SmartTVRemote extends TvRemote{
	public void ott() {//ott
		System.out.println("Ott");
	}
}
class Tv extends SmartTVRemote {
	public void wifi() {//wifi
		System.out.println("Wifi");
	}
}
public class Inhertancetestone {

	public static void main(String[] args) {
		Tv ob = new Tv();
		ob.ott();
		ob.wifi();
		ob.channel();
		ob.volume();
	}

}
