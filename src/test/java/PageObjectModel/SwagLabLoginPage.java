package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

//pom class 1
public class SwagLabLoginPage {
    //declaration
    @FindBy(xpath="//input[@id='user-name']") private WebElement UN;
    @FindBy(xpath = "//input[@id='password']") private WebElement PASS;
    @FindBy(xpath = "//input[@id='login-button']") private WebElement LOGINBTN;

    //initialization
    public SwagLabLoginPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    //usage
    public void EnterUserName(String userName) {
        UN.sendKeys(userName);
    }

    public void EnterPassword(String password) {
        PASS.sendKeys(password);
    }

    public void ClickLoginButton() {
        LOGINBTN.click();
    }



}
