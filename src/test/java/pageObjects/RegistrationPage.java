package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage{

    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//input[@id='customer.firstName']")
    WebElement firstName;
    @FindBy(xpath = "//input[@id='customer.lastName']")
    WebElement lastName;
    @FindBy(xpath = "//input[@id='customer.address.street']")
    WebElement address;
    @FindBy(xpath = "//input[@id='customer.address.city']")
    WebElement city;
    @FindBy(xpath = "//input[@id='customer.address.state']")
    WebElement state;
    @FindBy(xpath = "//input[@id='customer.address.zipCode']")
    WebElement zipCode;
    @FindBy(xpath = "//input[@id='customer.phoneNumber']")
    WebElement phoneNumber;
    @FindBy(xpath = "//input[@id='customer.ssn']")
    WebElement ssnNumber;
    @FindBy(xpath = "//input[@id='customer.username']")
    WebElement userName;
    @FindBy(xpath = "//input[@id='customer.password']")
    WebElement userPassword;
    @FindBy(xpath = "//input[@id='repeatedPassword']")
    WebElement confirmPassword;
    @FindBy(xpath = "//input[@value='Register']")
    WebElement registerButton;

    public void sendFirstName(String s){
        firstName.sendKeys("Mohan");
    }

    public void sendLastName(String s){
        lastName.sendKeys("Kumar");
    }

    public void sendAddress(String s){
        address.sendKeys("Marina");
    }

    public void sendCity(String s){
        city.sendKeys("Chennai");
    }

    public void sendState(String s){
        state.sendKeys("TamilNadu");
    }

    public void sendZipCode(String s){
        zipCode.sendKeys("600001");
    }

    public void sendPhoneNo(String s){
        phoneNumber.sendKeys("5232323423");
    }

    public void sendSSNNo(String s){
        ssnNumber.sendKeys("3745433");
    }

    public void createUserName(String s){
        userName.sendKeys("Mohan99");
    }

    public void createPassword(String s){
        userPassword.sendKeys("Mohan99@");
    }

    public void confirmPassord(String s){
        confirmPassword.sendKeys("Mohan99@");
    }

    public void clickRegisterCTA(){
        registerButton.click();
    }








}
