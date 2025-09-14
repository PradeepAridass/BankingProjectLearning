package testCases;

import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseClass;

public class TC001Registration extends BaseClass {

    @Test(priority = 1, groups = {"sanity"})
    public void register(){

        log.info("Starting of test cases");
        log.info("Started registration");
        HomePage home = new HomePage(driver);
            home.clickRegister();

        RegistrationPage reg = new RegistrationPage(driver);
        reg.sendFirstName("Mohan");
        reg.sendLastName("Kumar");
        reg.sendAddress("Abc");
        reg.sendCity("Chennai");
        reg.sendState("Tamil Nadu");
        reg.sendZipCode("600001");
        reg.sendPhoneNo("5335435344");
        reg.sendSSNNo("534534");
        reg.createUserName("Mohankumar09");
        reg.createPassword("Mohan09");
        reg.confirmPassord("Mohan09");
        reg.clickRegisterCTA();

        log.info("Ended registration");

    }

    @Test(priority = 2, groups = {"sanity"})
    public void register01(){

        log.info("Starting of test cases");
        log.info("Started registration");
        HomePage home = new HomePage(driver);
        home.clickRegister();

        RegistrationPage reg = new RegistrationPage(driver);
        reg.sendFirstName("Mohan");
        reg.sendLastName("Kumar");
        reg.sendAddress("Abc");
        reg.sendCity("Chennai");
        reg.sendState("Tamil Nadu");
        reg.sendZipCode("600001");
        reg.sendPhoneNo("5335435344");
        reg.sendSSNNo("534534");
        reg.createUserName("Mohankumar09");
        reg.createPassword("Mohan09");
        reg.confirmPassord("Mohan09");
        reg.clickRegisterCTA();

        log.info("Ended registration");

    }

}
