package Arrays;
import java.util.Arrays;
public class InsertElement {
       public static void main(String[] args) {
    	   int []a= {1,0,43,6,98,0,4,6,100,8,4};
    	   
    	   System.out.println(Arrays.toString(insertElement(a,20)));
    	   
	}
       public static int[] insertElement(int []a,int val) {
    	   int []ans=new int[a.length+1] ;
    	     for(int i=0;i<ans.length; i++) {
    	    	 if(i<a.length) {
    	    		 ans[i]=a[i];
    	    	 }
    	    	 else {
    	    		 ans[i]=val;
    	    		 
    	    	 } 
    	     }   
    	 return ans;  
       }
       
       
}
