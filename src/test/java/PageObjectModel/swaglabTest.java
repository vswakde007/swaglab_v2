package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class swaglabTest {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        SwagLabLoginPage Sloginpage = new SwagLabLoginPage(driver);
        Sloginpage.EnterUserName("problem_user");
        Sloginpage.EnterPassword("secret_sauce");
        Sloginpage.ClickLoginButton();

        SwagLabHomepage Shomepage = new SwagLabHomepage(driver);
        String ActText = Shomepage.GetLogoText();

        String ExpectedText = "Swag Labs";

        if(ActText.equals(ExpectedText)){
            System.out.println("Test Passed");
        }else {
            System.out.println("Test Failed");
        }
        driver.quit();
    }

}
