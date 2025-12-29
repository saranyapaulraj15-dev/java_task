package inheritance;

public class three  extends two{
public void electric()
{
	System.out.println("computer");
	}
public void god()
{
	System.out.println("Vishnu");}

	public static void main(String[] args) {
		three aa=new three();
		aa.electric();
		aa.god();
		aa.electric();
		aa.food();
		aa.animal();
		aa.flower();
		// TODO Auto-generated method stub

	}

}
