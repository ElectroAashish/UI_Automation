package DownloadUploadFile;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

/**
 * The DownloadUploadFile class automates file download, modification using Apache POI,
 * and uploading an updated Excel file in a web application.
 */
public class DownloadUploadFile {
    public static void main(String[] args) throws IOException {

        // Define variables for fruit name and updated value
        String fruitName = "Apple";
        String updatedValue = "603";
        String fileName = "/Users/rahulshetty/downloads/download.xlsx";

        // Initialize WebDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));

        // Open webpage containing file upload/download functionality
        driver.get("https://rahulshettyacademy.com/upload-download-test/index.html");

        // Step 1: Download the Excel file
        driver.findElement(By.cssSelector("#downloadButton")).click();

        // Step 2: Modify Excel file - Update value in the "Price" column
        int col = getColumnNumber(fileName, "Price"); // Find column index
        int row = getRowNumber(fileName, "Apple"); // Find row index
        Assert.assertTrue(updateCell(fileName, row, col, updatedValue));

        // Step 3: Upload the modified Excel file
        WebElement upload = driver.findElement(By.cssSelector("input[type='file']"));
        upload.sendKeys(fileName);

        // Step 4: Verify success message after uploading
        By toastLocator = By.cssSelector(".Toastify__toast-body div:nth-child(2)");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(toastLocator));
        String toastText = driver.findElement(toastLocator).getText();
        System.out.println("Upload Confirmation: " + toastText);
        Assert.assertEquals("Updated Excel Data Successfully.", toastText);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(toastLocator));

        // Step 5: Validate updated data in the web table
        String priceColumn = driver.findElement(By.xpath("//div[text()='Price']")).getAttribute("data-column-id");
        String actualPrice = driver.findElement(By.xpath("//div[text()='" + fruitName +
                "']/parent::div/parent::div/div[@id='cell-" + priceColumn + "-undefined']")).getText();
        System.out.println("Updated Price in Web Table: " + actualPrice);
        Assert.assertEquals(updatedValue, actualPrice);
    }

    /**
     * Updates a cell's value in the given Excel file.
     *
     * @param fileName Path to the Excel file
     * @param row Row index (0-based)
     * @param col Column index (0-based)
     * @param updatedValue New value to set in the cell
     * @return True if update is successful
     * @throws IOException Handles file-related exceptions
     */
    private static boolean updateCell(String fileName, int row, int col, String updatedValue) throws IOException {
        FileInputStream fis = new FileInputStream(fileName);
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheet("Sheet1");

        Row rowField = sheet.getRow(row);
        Cell cellField = rowField.getCell(col);
        cellField.setCellValue(updatedValue);

        FileOutputStream fos = new FileOutputStream(fileName);
        workbook.write(fos);
        workbook.close();
        fis.close();
        fos.close();
        return true;
    }

    /**
     * Finds the row number for a given text in an Excel sheet.
     *
     * @param fileName Path to the Excel file
     * @param text Text to search for in rows
     * @return Row index where text is found, -1 if not found
     * @throws IOException Handles file-related exceptions
     */
    private static int getRowNumber(String fileName, String text) throws IOException {
        FileInputStream fis = new FileInputStream(fileName);
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheet("Sheet1");

        Iterator<Row> rows = sheet.iterator();
        int rowIndex = -1;
        int k = 0;

        while (rows.hasNext()) {
            Row row = rows.next();
            Iterator<Cell> cells = row.cellIterator();
            while (cells.hasNext()) {
                Cell cell = cells.next();
                if (cell.getCellType() == CellType.STRING && cell.getStringCellValue().equalsIgnoreCase(text)) {
                    rowIndex = k;
                    break;
                }
            }
            k++;
        }

        workbook.close();
        fis.close();
        return rowIndex;
    }

    /**
     * Finds the column index for a given column name in an Excel sheet.
     *
     * @param fileName Path to the Excel file
     * @param colName Column name to search for
     * @return Column index if found, -1 otherwise
     * @throws IOException Handles file-related exceptions
     */
    private static int getColumnNumber(String fileName, String colName) throws IOException {
        FileInputStream fis = new FileInputStream(fileName);
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheet("Sheet1");

        Row firstRow = sheet.getRow(0);
        Iterator<Cell> cellIterator = firstRow.cellIterator();
        int colIndex = -1;
        int k = 0;

        while (cellIterator.hasNext()) {
            Cell cell = cellIterator.next();
            if (cell.getStringCellValue().equalsIgnoreCase(colName)) {
                colIndex = k;
                break;
            }
            k++;
        }

        workbook.close();
        fis.close();
        return colIndex;
    }
}