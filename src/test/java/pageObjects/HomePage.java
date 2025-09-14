package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class HomePage extends BasePage{

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//a[normalize-space()='Register']")
    WebElement registerCTA;

    public void clickRegister(){
       registerCTA.click();
    }

    @FindBy(xpath = "//input[@name='username']")
    WebElement loginUsername;

    @FindBy(xpath = "//input[@name='password']")
    WebElement loginPassword;

    @FindBy(xpath = "//input[@value='Log In']")
    WebElement loginButton;

    public void sendLoginName(String userName){
        loginUsername.sendKeys(userName);
    }

    public void sendLoginPassword(String password){
        loginPassword.sendKeys(password);
    }

    public void clickLoginButton(){
        loginButton.click();
    }
}
