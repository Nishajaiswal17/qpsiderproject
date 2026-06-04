package listners;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.crm.listeners.sample.class)

public class Samletwo {
	@Test
	public void main() {
		Reporter.log("hii ",true);
		
	}

}
