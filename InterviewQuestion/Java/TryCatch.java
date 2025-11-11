package Java;

public class TryCatch {
    public static void main(String[] args) {
        try {
            System.out.println("try block");
        } catch (Exception e) {
            System.out.println("catch block");
        } finally {
            System.out.println("finally block");
        }
        System.out.println("outside block");
        
        try {
            System.out.println("try block");
            System.exit(0);
        } catch (Exception e) {
            System.out.println("catch block");
        } finally {
            System.out.println("finally block");
        }
        System.out.println("outside block");
        
        try {
            System.out.println("try block");
            throw new RuntimeException("RuntimeException");
        } catch (RuntimeException e) {
            System.out.println("catch block");
        } finally {
            System.out.println("finally block");
        }
        System.out.println("outside block");
    }
}