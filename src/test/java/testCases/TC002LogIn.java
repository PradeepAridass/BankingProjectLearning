package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002LogIn extends BaseClass {

    @Test(groups = {"smoke"})
    public void login(){

        log.info("Started login");
        HomePage home = new HomePage(driver);
        home.sendLoginName(pro.getProperty("user"));
        home.sendLoginPassword(pro.getProperty("password"));
        home.clickLoginButton();

        MyAccountPage mc = new MyAccountPage(driver);
        try {
            boolean targetPage = mc.isMyAccountPageExist();
            Assert.assertTrue(targetPage, "Welcome");
            log.info("Test cases passed");
        }catch (Exception e){
            Assert.fail("Test cases failed due to an exception ");
            log.info("Test cases failed");
        }

        log.info("Ended login");

    }
}
