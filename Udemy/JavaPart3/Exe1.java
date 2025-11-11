package JavaPart3;

public class Exe1 {
	    
	    public static void main (String [] args) {
	        int j = 0;
	        int [] numbers = {1,2,3,4,5};
	        //int [] numbers2 = new int[5];
	        
	        System.out.println(numbers[0]);
	        System.out.println(numbers[4]);
	        
	        for(int i=numbers.length - 1; i >= 0; i--)
	        {
	            System.out.println(numbers[i]);
	            j++;
	        }
	        
	        System.out.println(j+" total numbers of elements in this array");
	        
	        
	    }

	}


