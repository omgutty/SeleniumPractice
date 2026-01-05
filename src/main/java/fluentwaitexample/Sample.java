package fluentwaitexample;

public class Sample {

	public static void main(String[] args) {
		
		new OM() 
		{
			public void display() {
				
				System.out.println("I am in ann method");
				
			}
		};

	}

}
