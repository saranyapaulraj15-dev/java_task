package decisionmaking;

public class forloop2 {

	public static void main(String[] args) {
		String name="Jupiter";
		String s = "";
		for(int i=0;i<name.length();i++)
		{
			//System.out.println(i);
			//System.out.println(name.charAt(i));
			
			
			
			
			//reverse method
			char c=name.charAt(i);
			s=c+s;
			
		}
		
		System.out.println(s);
	}

}
