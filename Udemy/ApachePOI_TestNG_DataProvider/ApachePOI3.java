package ApachePOI_TestNG_DataProvider;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * The ApachePOI3 class reads data from an Excel sheet using Apache POI.
 * It identifies a specific test case row and retrieves all related data.
 */
public class ApachePOI3 {

    /**
     * Extracts test case data from an Excel file.
     * 
     * Steps:
     * 1. Identify the "TestCases" column by scanning the first row.
     * 2. Locate the row containing the specified test case.
     * 3. Retrieve all cell data from that row and store it in a list.
     * 
     * @param testcaseName The name of the test case to search for
     * @return ArrayList containing the row data for the specified test case
     * @throws IOException Handles file-related exceptions
     */
    public ArrayList<String> getData(String testcaseName) throws IOException {

        // Initialize an ArrayList to store retrieved data
        ArrayList<String> dataList = new ArrayList<>();

        // Load the Excel file into FileInputStream
        FileInputStream fis = new FileInputStream("C:\\Users\\AASHISH\\Documents\\Goalsheet_Aashish_Yadav_1918023.xlsx");

        // Create a workbook instance
        XSSFWorkbook workbook = new XSSFWorkbook(fis);

        // Iterate through sheets to find "testdata"
        int sheetCount = workbook.getNumberOfSheets();
        for (int i = 0; i < sheetCount; i++) {
            if (workbook.getSheetName(i).equalsIgnoreCase("testdata")) {
                XSSFSheet sheet = workbook.getSheetAt(i);

                // Identify "TestCases" column by scanning the first row
                Iterator<Row> rowIterator = sheet.iterator(); // Sheet consists of rows
                Row firstRow = rowIterator.next();
                Iterator<Cell> cellIterator = firstRow.cellIterator(); // Row consists of cells
                int columnIndex = -1;
                int k = 0;

                while (cellIterator.hasNext()) {
                    Cell cell = cellIterator.next();
                    if (cell.getStringCellValue().equalsIgnoreCase("TestCases")) {
                        columnIndex = k; // Store index of "TestCases" column
                        break;
                    }
                    k++;
                }
                System.out.println("TestCases Column Index: " + columnIndex);

                // Scan "TestCases" column to find the row corresponding to the given test case name
                while (rowIterator.hasNext()) {
                    Row currentRow = rowIterator.next();
                    if (currentRow.getCell(columnIndex).getStringCellValue().equalsIgnoreCase(testcaseName)) {

                        // Extract all data from the identified row
                        Iterator<Cell> cellValueIterator = currentRow.cellIterator();
                        while (cellValueIterator.hasNext()) {
                            Cell cell = cellValueIterator.next();
                            
                            // Convert cell data to String
                            if (cell.getCellType() == CellType.STRING) {
                                dataList.add(cell.getStringCellValue());
                            } else {
                                dataList.add(NumberToTextConverter.toText(cell.getNumericCellValue()));
                            }
                        }
                    }
                }
            }
        }
        workbook.close(); // Close workbook to prevent memory leaks
        return dataList;
    }

    public static void main(String[] args) throws IOException {
        // Entry point of the program (currently unused)
    }
}