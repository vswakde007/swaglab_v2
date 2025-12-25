package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.sql.Driver;

public class SwagLabHomepage {
   @FindBy(className = "app_logo") private WebElement LogoText;

   public SwagLabHomepage(WebDriver driver) {
       PageFactory.initElements(driver,this);
   }

   public String GetLogoText(){
       String ActualText = LogoText.getText();
       return ActualText;
   }



}

