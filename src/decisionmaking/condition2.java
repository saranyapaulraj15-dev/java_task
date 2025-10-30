package decisionmaking;

public class condition2 {

	public static void main(String[] args) {
		System.out.println("Grades ");
		
		System.out.println("");
		
		int mark=36;
		
		if(mark>=80 && mark<=100)
		{
			System.out.println("S Grade");
		}
			else if(mark>=60 && mark<=79)
			{
				System.out.println("A Grade");
			}
			else if(mark>=40 && mark<=59)
			{
				System.out.println("B grade");
			}
			else if(mark>=35 && mark<=39)
			{
				System.out.println("C Grade");
			}
			else if(mark>=0 && mark<34)
				
				
			{
				System.out.println("Fail");
			}
			else
			{
				System.out.println("Invalid Grades");
			}
		}

	}

