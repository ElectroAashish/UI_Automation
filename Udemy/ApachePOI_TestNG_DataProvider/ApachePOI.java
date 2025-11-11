package ApachePOI_TestNG_DataProvider;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * The ApachePOI class demonstrates how to read Excel files using Apache POI.
 * It extracts sheet names and retrieves a specific cell value from the "Goal Sheet".
 */
public class ApachePOI {

    /**
     * The main method reads an Excel file and extracts data using Apache POI.
     * 
     * @param args Command-line arguments (not used in this program)
     * @throws IOException Handles file-related exceptions
     */
    public static void main(String[] args) throws IOException {

        /*
         * Step 1: Load the Excel file using FileInputStream
         * Ensure the file path is correctly specified.
         */
        FileInputStream file = new FileInputStream("C:\\Users\\AASHISH\\Documents\\Goalsheet_Aashish_Yadav_1918023.xlsx");

        /*
         * Step 2: Create an XSSFWorkbook object to interact with the Excel workbook.
         */
        XSSFWorkbook WB = new XSSFWorkbook(file);

        // Step 3: Get the number of sheets in the workbook
        int sheetCount = WB.getNumberOfSheets();
        System.out.println("Total Sheets: " + sheetCount);

        // Step 4: Print the name of the third sheet (index starts from 0)
        System.out.println("Sheet Name (Index 2): " + WB.getSheetName(2));

        /*
         * Step 5: Loop through each sheet in the workbook and check for "Goal Sheet".
         */
        for (int i = 0; i < sheetCount; i++) {
            XSSFSheet sheet1 = WB.getSheetAt(i);
            System.out.println("Processing Sheet: " + sheet1.getSheetName());

            // Check if the sheet name matches "Goal Sheet"
            if (WB.getSheetName(i).equalsIgnoreCase("Goal Sheet")) {

                // Step 6: Retrieve rows using an iterator
                Iterator<Row> rowIterator = sheet1.iterator();
                
                // Skip first two rows
                rowIterator.next();
                rowIterator.next();
                
                // Retrieve the third row (R1)
                Row R1 = rowIterator.next();
                
                // Retrieve cells using an iterator
                Iterator<Cell> cellIterator = R1.cellIterator();
                
                // Skip first two cells
                cellIterator.next();
                cellIterator.next();
                
                // Get the third cell and print its value
                Cell C1 = cellIterator.next();
                System.out.println("Cell Value: " + C1.getStringCellValue());
            }
        }

        // Close workbook to prevent memory leaks
        WB.close();
    }
}