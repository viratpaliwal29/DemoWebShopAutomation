package tests;

import org.testng.annotations.Test;
import base.BaseTest;
import pages.HomePage;

public class FirstTest extends BaseTest {

    @Test
    public void verifyHomePage() {
        HomePage home = new HomePage(driver);
        home.clickRegister();
        System.out.println("✅ Project setup working fine");
    }
}
