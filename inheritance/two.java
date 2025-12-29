package inheritance;

public class two extends one {
	public void vehicle() {
		System.out.println("Helicopter");
	}

	public void food() {
		System.out.println("Pizza");
	}

	public static void main(String[] args) {
		two cc = new two();
		cc.vehicle();
		cc.food();
		// TODO Auto-generated method stub
		cc.animal();
		cc.flower();
	}

}
