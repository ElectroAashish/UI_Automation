package ApachePOI_TestNG_DataProvider;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * The ApachePOI2 class demonstrates reading and writing data in an Excel file using Apache POI.
 * It retrieves specific cell values and updates a cell's value.
 */
public class ApachePOI2 {

    // Global variables for workbook, sheet, row, and cell
    public static XSSFWorkbook wb;
    public static XSSFSheet sheet;
    public static XSSFRow row;
    public static XSSFCell cell;
    public static FileInputStream fis;

    /**
     * The main method serves as the entry point of the program.
     * It calls methods to retrieve cell data and update cell values in an Excel sheet.
     *
     * @param args Command-line arguments (not used in this program)
     * @throws IOException Handles file-related exceptions
     */
    public static void main(String[] args) throws IOException {

        // Retrieve data from specific cells and print their values
        String value = getCelldata(2, 2);
        System.out.println("Cell Value (Row 2, Column 2): " + value);

        String value1 = getCelldata(1, 2);
        System.out.println("Cell Value (Row 1, Column 2): " + value1);

        // Set a new cell value and print the updated value
        value = setCelldata("automation", 2, 2);
        System.out.println("Updated Cell Value (Row 2, Column 2): " + value);
    }

    /**
     * Retrieves data from a specified cell in an Excel sheet.
     *
     * @param rownum The row index (0-based)
     * @param col    The column index (0-based)
     * @return The string value of the specified cell
     * @throws IOException Handles file-related exceptions
     */
    public static String getCelldata(int rownum, int col) throws IOException {

        // Load the Excel file into FileInputStream
        FileInputStream fis = new FileInputStream("C:\\Users\\AASHISH\\Documents\\Goalsheet_Aashish_Yadav_1918023.xlsx");

        // Create a workbook instance
        XSSFWorkbook wb = new XSSFWorkbook(fis);

        // Access the sheet named "script"
        XSSFSheet sheet = wb.getSheet("script");

        // Retrieve the specified row and cell
        row = sheet.getRow(rownum);
        cell = row.getCell(col);

        // Close the workbook to prevent memory leaks
        wb.close();

        // Return the cell value as a string
        return cell.getStringCellValue();
    }

    /**
     * Updates the value of a specified cell in an Excel sheet.
     *
     * @param text   The new value to be set
     * @param rownum The row index (0-based)
     * @param col    The column index (0-based)
     * @return The updated cell value
     * @throws IOException Handles file-related exceptions
     */
    public static String setCelldata(String text, int rownum, int col) throws IOException {

        // Load the Excel file into FileInputStream
        fis = new FileInputStream("C:\\Users\\AASHISH\\Documents\\Goalsheet_Aashish_Yadav_1918023.xlsx");

        // Create a workbook instance
        wb = new XSSFWorkbook(fis);

        // Access the sheet named "script"
        sheet = wb.getSheet("script");

        // Retrieve the specified row and cell
        row = sheet.getRow(rownum);
        cell = row.getCell(col);

        // Update the cell value
        cell.setCellValue(text);

        // Retrieve the updated value
        String celldata1 = cell.getStringCellValue();

        // Close the workbook to prevent memory leaks
        wb.close();

        return celldata1;
    }
}