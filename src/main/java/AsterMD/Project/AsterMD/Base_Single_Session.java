package AsterMD.Project.AsterMD;

import java.io.IOException;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

// Base for single-session runs: one browser for the whole test class instead of a new browser per @Test method / data-provider row.
// It reuses Base's browser setup and d.quit(); only the timing changes. Extend this class instead of Base when all tests of a class must share one browser.
public class Base_Single_Session extends Base {

	@BeforeClass // Runs once before the first test method of the class. Overriding setup() means Base's per-method @BeforeMethod is not used here.
	public void setup() throws IOException {
		super.setup(); // Base's browser launch.
		Class<?> Test_Class = getClass();
		String Test_Class_Name = Test_Class.getSimpleName();
		System.out.println();
		System.out.println("================ SINGLE SESSION | Browser launched once for " + Test_Class_Name + " ================");
	}

	@AfterClass(alwaysRun = true) // Runs once after the last test method of the class, even when tests fail.
	public void Kill() {
		Class<?> Test_Class = getClass();
		String Test_Class_Name = Test_Class.getSimpleName();
		System.out.println();
		System.out.println("================ SINGLE SESSION | " + Test_Class_Name + " finished - running Base.Kill() (d.quit) ================");
		super.Kill(); // Base's d.quit().
	}
}
