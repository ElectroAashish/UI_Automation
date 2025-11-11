package ApachePOI_TestNG_DataProvider;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * The DataProvider1 class demonstrates the usage of TestNG DataProvider.
 * It supplies test data to test methods dynamically without hardcoding values.
 */
public class DataProvider1 {

    /**
     * The main method calls the 'testcase' method with default values.
     * @param args Command-line arguments (not used in this program)
     */
    public static void main(String[] args) {
        testcase(null, null, 0); // Calling the method with null values as placeholders
    }

    /**
     * The testcase method prints the provided values.
     * This method simulates a test scenario where data is passed dynamically.
     *
     * @param Name   The name of the person
     * @param Cast   The surname or category (for example)
     * @param Mobile The mobile number
     */
    @Test(enabled = false)
	private static void testcase(String Name, String Cast, int Mobile) {
        System.out.println("Name: " + Name);
        System.out.println("Cast: " + Cast);
        System.out.println("Mobile: " + Mobile);
    }

    /*
     * Uncomment the below method when using TestNG to run tests with DataProvider.
     * The @Test annotation allows this method to be executed as a test case.
     */

    //@Test(dataProvider="Test")
    //public static void testcase(String Name, String Cast, int Mobile)
    //{
    //    System.out.println(Name);
    //    System.out.println(Cast);
    //    System.out.println(Mobile);
    //}

    /**
     * Provides test data dynamically using TestNG's @DataProvider annotation.
     * The method supplies multiple sets of input data for test execution.
     * 
     * @return A two-dimensional Object array containing test case data
     */
    @DataProvider(name = "Test")
    public Object[][] getData() {

        /*
         * Data format:
         * Each inner array represents a single test case with three values:
         * Name, Cast, and Mobile number.
         */
        Object[][] data = {
                {"Aashish", "Yadav", 123},
                {"Monika", "Yadav", 1234},
                {"Sourabh", "Verma", 12345}
        };
        return data;
    }
}