package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;

public class ExcelUtilities {
    @SuppressWarnings("unused")
	private String path;
    private Workbook workbook;

    public ExcelUtilities(String path) throws IOException {
        this.path = path;
        FileInputStream fis = new FileInputStream(path);
        workbook = WorkbookFactory.create(fis);
        fis.close();
    }

    public int getRowCount(String sheetName) {
        Sheet sheet = workbook.getSheet(sheetName);
        return sheet.getLastRowNum();
    }

    public int getCellCount(String sheetName, int rowNum) {
        Row row = workbook.getSheet(sheetName).getRow(rowNum);
        return row.getLastCellNum();
    }

    public String getCellData(String sheetName, int rowNum, int colNum) {
        Cell cell = workbook.getSheet(sheetName).getRow(rowNum).getCell(colNum);
        DataFormatter formatter = new DataFormatter();
        return formatter.formatCellValue(cell);
    }
}
