package testcases;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utils.DataProviderUtils;


public class TC03_DeleteProduct extends BaseTest {

    @Test(dataProvider = "loginData",
            dataProviderClass = DataProviderUtils.class)
    public void deleteProductTest(
            String tcid,
            String username,
            String password,
            String newPassword,
            String browser
    ) {
        if (!tcid.equals("TC03")) return;

        new PageLogin(driver).login(username, password);

        PageShop shop = new PageShop(driver);
        shop.addFirstProduct();

        PageBasket basket = new PageBasket(driver);
        basket.removeProduct();

        Assert.assertTrue(
                basket.getRemoveMessage().contains("removed")
        );
    }

//    @Test
//    public void deleteProductTest() {
//        new PageLogin(driver).login("email", "password");
//
//        PageShop shop = new PageShop(driver);
//        shop.addFirstProduct();
//
//        PageBasket basket = new PageBasket(driver);
//        basket.removeProduct();
//
//        Assert.assertTrue(
//                basket.getRemoveMessage().contains("removed")
//        );
//    }
}
