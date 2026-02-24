package testNg;
import org.testng.annotations.Test;

public class LoginTest {

    @Test(priority = 1)
    public void validLoginTest() {
        System.out.println("Valid login test executed");
    }

    @Test(priority = 2)
    public void invalidLoginTest() {
        System.out.println("Invalid login test executed");
    }
}