package revision_practice;

public class Throw_throws_example {
	
	public void checkAge(int age)
	{
		if(age<18)
		{
			throw new ArithmeticException("not eligible to vote");
		}
		System.out.println("eligible to vote");
	}

	public static void main(String[] args) throws InterruptedException {
		/*System.out.println("helo");
		Thread.sleep(4000);
		System.out.println("bye");
		throw new NullPointerException();*/
		
		Throw_throws_example t1=new Throw_throws_example();
		t1.checkAge(21);

	}

}
