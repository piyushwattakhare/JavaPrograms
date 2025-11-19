package Arrays;
import java.util.Arrays;
public class MergeArrays {
      public static void main(String[] args) {
		     int []a= {10,20,30,40,50,60};
		     int []b= {90,80,70,60,50};
		     int []c=new int[a.length+b.length];
		     int mem=0;
		     
		     for(int i=0; i<a.length;i++,mem++) {
		    	 c[mem]=a[i];
		     }
		     for(int j=0;j<b.length;j++,mem++) {
		    	 c[mem]=b[j];
		    	 
		     }
		     System.out.println(Arrays.toString(c));
		    	 
		     }
	}

