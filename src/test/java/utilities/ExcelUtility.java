package utilities;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelUtility {

    private static Workbook workbook;
    private static Sheet    sheet;
    private static final String FILE_PATH = "testdata/OrderTestData.xlsx";

    // ── Read ──────────────────────────────────────────────────────────────────

    /**
     * Opens the workbook and sets the active sheet by name.
     */
    public static void openSheet(String sheetName) throws IOException {
        FileInputStream fis = new FileInputStream(FILE_PATH);
        workbook = new XSSFWorkbook(fis);
        sheet    = workbook.getSheet(sheetName);
        fis.close();
    }

    /**
     * Returns the total number of data rows (excludes header row).
     */
    public static int getRowCount() {
        return sheet.getLastRowNum(); // row 0 = header, so lastRowNum = data count
    }

    /**
     * Returns cell value as String from given row and column index.
     * Row 0 = header, Row 1 = first data row.
     */
    public static String getCellData(int rowIndex, int colIndex) {
        Row  row  = sheet.getRow(rowIndex);
        Cell cell = row.getCell(colIndex);

        if (cell == null) return "";

        switch (cell.getCellType()) {

            case STRING:
                return cell.getStringCellValue().trim();

            case NUMERIC:
                // Prevents scientific notation like 1.23457E+15
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                }
                // Format as plain long number — no decimals, no E notation
                return new java.math.BigDecimal(cell.getNumericCellValue())
                           .toPlainString()
                           .replaceAll("\\.0+$", ""); // removes trailing .0

            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());

            case FORMULA:
                return cell.getCellFormula();

            default:
                return "";
        }
    }

    // ── Write ─────────────────────────────────────────────────────────────────

    /**
     * Writes a result value into a specific cell and saves the file.
     * Use this to write PASS/FAIL results back to Excel.
     */
    public static void setCellData(String sheetName, int rowIndex,
                                   int colIndex, String value) throws IOException {
        FileInputStream  fis      = new FileInputStream(FILE_PATH);
        Workbook         wb       = new XSSFWorkbook(fis);
        Sheet            sh       = wb.getSheet(sheetName);
        fis.close();

        Row  row  = sh.getRow(rowIndex);
        if (row == null) row = sh.createRow(rowIndex);
        Cell cell = row.createCell(colIndex);
        cell.setCellValue(value);

        // Color the cell green for PASS, red for FAIL
        CellStyle style = wb.createCellStyle();
        if (value.equalsIgnoreCase("PASS")) {
            style.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
        } else if (value.equalsIgnoreCase("FAIL")) {
            style.setFillForegroundColor(IndexedColors.RED.getIndex());
        }
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        cell.setCellStyle(style);

        FileOutputStream fos = new FileOutputStream(FILE_PATH);
        wb.write(fos);
        fos.close();
        wb.close();
    }
}