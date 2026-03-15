package testcases;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utils.ConfigReader;
import utils.DataProviderUtils;


public class TC01_UpdateAccount extends BaseTest {

    @Test(dataProvider = "loginData",
            dataProviderClass = DataProviderUtils.class)
    public void updateAccountTest(
            String tcid,
            String username,
            String password,
            String newPassword,
            String browser
    ) {
        PageLogin login = new PageLogin(driver);
        login.login(username, password);

        PageMyAccount acc = new PageMyAccount(driver);
        acc.updateAccount("Nguyen", "Dat", password, newPassword);

        driver.get(ConfigReader.get("url"));
        login.login(username, newPassword);

        PageAccountDetail detail = new PageAccountDetail(driver);
        Assert.assertEquals(detail.getFirstName(), "Nguyen");
        Assert.assertEquals(detail.getLastName(), "Dat");
    }
//    @Test
//    public void updateAccountTest() {
//        PageLogin login = new PageLogin(driver);
//        login.login("email", "oldPass");
//
//        PageMyAccount acc = new PageMyAccount(driver);
//        acc.updateAccount("Nguyen", "Dat", "oldPass", "newPass");
//
//        driver.get(ConfigReader.get("url"));
//        login.login("email", "newPass");
//
//        PageAccountDetail detail = new PageAccountDetail(driver);
//        Assert.assertEquals(detail.getFirstName(), "Nguyen");
//        Assert.assertEquals(detail.getLastName(), "Dat");
//    }


}
