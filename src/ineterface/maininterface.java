package ineterface;

public class maininterface  implements interfacemethod,interfacemethod2{

	

	@Override
	public void schoolname() {
		System.out.println("S.M.S.M Hr. Sec school");
		
	}

	@Override
	public void place() {
		System.out.println("Suchindrum");
				
	}

	@Override
	public void food() {
		System.out.println("Biriyani");
		
	}
	public static void main(String[] args) {
		maininterface n=new maininterface();
		n.schoolname();
		n.place();
		n.food();

	}

}
