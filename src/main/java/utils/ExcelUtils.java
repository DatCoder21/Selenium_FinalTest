package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.util.Iterator;

public class ExcelUtils {

    private static Sheet sheet;

    public static void loadExcel(String path, String sheetName) throws Exception {
        FileInputStream fis = new FileInputStream(path);
        Workbook workbook = new XSSFWorkbook(fis);
        sheet = workbook.getSheet(sheetName);
    }

    public static Object[][] getData() {
        int rowCount = sheet.getPhysicalNumberOfRows();
        int colCount = sheet.getRow(0).getPhysicalNumberOfCells();

        Object[][] data = new Object[rowCount - 1][colCount];

        Iterator<Row> rows = sheet.iterator();
        rows.next();

        int i = 0;
        while (rows.hasNext()) {
            Row row = rows.next();
            for (int j = 0; j < colCount; j++) {
                data[i][j] = row.getCell(j).toString();
            }
            i++;
        }
        return data;
    }
}
