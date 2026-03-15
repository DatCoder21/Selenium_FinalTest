package testcases;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utils.DataProviderUtils;

public class TC02_AddProductAndOrder extends BaseTest {

    @Test(dataProvider = "loginData",
            dataProviderClass = DataProviderUtils.class)
    public void addProductTest(
            String tcid,
            String username,
            String password,
            String newPassword,
            String browser
    ) {
        if (!tcid.equals("TC02")) return;

        new PageLogin(driver).login(username, password);
        new PageShop(driver).addFirstProduct();
    }

//    @Test
//    public void addProductAndOrder() {
//        new PageLogin(driver).login("email", "password");
//
//        PageShop shop = new PageShop(driver);
//        shop.addFirstProduct();
//
//        PageBasket basket = new PageBasket(driver);
//        basket.proceedCheckout();
//
//        PageCheckout checkout = new PageCheckout(driver);
//        checkout.placeOrderCOD(
//                "Dat", "Nguyen",
//                "dat@test.com",
//                "0123456789",
//                "Ha Noi",
//                "Ha Noi"
//        );
//
//        Assert.assertEquals(
//                checkout.getResult(),
//                "Thank you. Your order has been received."
//        );
//    }
}

