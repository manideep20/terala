package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "LoginData")
    public String[][] getLoginData() throws IOException {
        String path = "C:\\Users\\user\\eclipse-workspace\\OpenCart\\testData\\Book1.xlsx";

        ExcelUtilities xlutil = new ExcelUtilities(path);

        int totalRows = xlutil.getRowCount("Sheet1");
        int totalCols = xlutil.getCellCount("Sheet1", 0);

        String loginData[][] = new String[totalRows][totalCols];

        for (int i = 1; i <= totalRows; i++) {  // starting from row 1 (skip header)
            for (int j = 0; j < totalCols; j++) {
                loginData[i - 1][j] = xlutil.getCellData("Sheet1", i, j);
            }
        }
        return loginData;
    }
}
