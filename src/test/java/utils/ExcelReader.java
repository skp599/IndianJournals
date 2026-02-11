package utils;

import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelReader {

    private static final String FILE_PATH =
            "src/test/resources/testdata/LoginData.xlsx";

    // ===============================
    // READ DATA
    // ===============================
    public static Object[][] getData(String sheetName) {

        Object[][] data;

        try (FileInputStream fis = new FileInputStream(FILE_PATH);
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);

            int rows = sheet.getPhysicalNumberOfRows();
            int cols = sheet.getRow(0).getLastCellNum();

            data = new Object[rows - 1][cols];

            for (int i = 1; i < rows; i++) {

                Row row = sheet.getRow(i);

                for (int j = 0; j < cols; j++) {

                    Cell cell = row.getCell(j, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                    data[i - 1][j] = getCellValue(cell);
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("❌ Unable to read Excel file: " + FILE_PATH, e);
        }

        return data;
    }

    // ===============================
    // WRITE ACTUAL RESULT
    // ===============================
    public static void writeResult(String sheetName, int rowNumber, String result) {

        try {
            FileInputStream fis = new FileInputStream(FILE_PATH);
            Workbook workbook = WorkbookFactory.create(fis);
            Sheet sheet = workbook.getSheet(sheetName);

            Row row = sheet.getRow(rowNumber);

            // column index 3 = 4th column = ACTUAL
            Cell cell = row.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
            cell.setCellValue(result);

            fis.close();

            FileOutputStream fos = new FileOutputStream(FILE_PATH);
            workbook.write(fos);
            workbook.close();
            fos.close();

        } catch (Exception e) {
            throw new RuntimeException("❌ Unable to write result into Excel", e);
        }
    }

    // ===============================
    // CELL CONVERTER
    // ===============================
    private static String getCellValue(Cell cell) {

        switch (cell.getCellType()) {

            case STRING:
                return cell.getStringCellValue().trim();

            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    return String.valueOf((long) cell.getNumericCellValue());
                }

            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());

            case FORMULA:
                return cell.getCellFormula();

            case BLANK:
                return "";

            default:
                return "";
        }
    }
}
