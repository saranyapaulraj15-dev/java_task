package abstraction;

public abstract class mainclass extends abstactclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		abstactclass ab=new abstactclass()
		{
			
			@Override
			void place() {
				
				System.out.println("Nagercoil");
			}
			
			@Override
			void name() {
				
				System.out.println("Saranya");
			}
			
			@Override
			void fathernme() {
				
				System.out.println("Paulraj");
				
			}
		};
		
		ab.name();
		ab.fathernme();
		ab.place();

	}

}
