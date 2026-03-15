package utils;

import org.testng.annotations.DataProvider;

public class DataProviderUtils {

    @DataProvider(name = "loginData")
    public static Object[][] loginData() throws Exception {
        ExcelUtils.loadExcel(
                "C:\\Dat\\Work\\FPT\\Layer3_Assignment\\HanCN\\Practice_DatNXT3\\testdata.xlsx",
                "LoginData"
        );
        return ExcelUtils.getData();
    }
}
