package Arrays;
import java.util.Arrays;
public class moveLeft {
    public static void main(String[] args) {
		int []arr= {1,2,3,4,5};
	    
	    int temp=0;
	 for (int i=0;i<arr.length-1;i++) {
		 temp=arr[i];
		 arr[i]=arr[i+1];
	     arr[i+1]=temp;
		 
		 
	 }
	 arr[arr.length-1]=temp;
	 
//	  System.out.println(arr1[0]);
	  System.out.println(Arrays.toString(arr));
	    
	    
    }
}
