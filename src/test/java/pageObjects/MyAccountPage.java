package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {

    public MyAccountPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//p[@class='smallText']")
    WebElement title;

    @FindBy(xpath = "//a[text()='Log Out']")
    WebElement logoutButton;

    public void clickLogout(){
        logoutButton.click();
    }

    public boolean isMyAccountPageExist(){
        try {
            return(title.isDisplayed());
        }catch (Exception e){
            System.out.println(e.getMessage());
            return false;
        }
    }

    @FindBy(xpath = "//h2[text()='Account Services']")
    WebElement titleServices;

    public boolean isAccountServiceExist(){
        try {
            return(titleServices.isDisplayed());
        }catch (Exception e){
            System.out.println(e.getMessage());
            return false;
        }
    }



}
