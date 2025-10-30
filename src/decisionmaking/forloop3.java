package decisionmaking;

public class forloop3 {

	public static void main(String[] args) {
		
		//count the particular letter
		
		
		String s="coconut";
		String r="";
		int count=0;
		for(int i = 0;i<s.length();i++)
		{
			char n=s.charAt(i);
			r=n+r;
			if('c'==n)
			{
				count++;
			}
			
			
		}
		System.out.println(r);
		System.out.println("Count = "+count);

	}

}
