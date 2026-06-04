package DepeandcyMethod;

import org.testng.annotations.Test;

	public class Depancy{
		@Test(priority=0)
		public void register() {
			System.out.println("i am register ");
		}
		@Test(priority=1,dependsOnMethods="regisiter")
		public void login() {
			System.out.println("i am login ");
			
		}
		@Test(priority=2,dependsOnMethods= {"register","login"})
		public void homepage()
		{
			System.out.println("i am homepage");
		}

	}



