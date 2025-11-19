package Arrays;
import java.lang.reflect.Array;
import java.util.Arrays;
public class InsertAtIndex {
	   public static void main(String[] args) {
    	   int []a= {1,2,3,4,5,6,7,8};
    	   int []ans=new int[a.length+1];
    	   int val=20;
    	   int index=5;
    	   for(int i=0; i<ans.length;i++) {
    		   if(i<index) {
    			 
    			   ans[i]=a[i];
    			  
    		   }
    		   else if(i==index) {
    			   ans[i]=val;
    		   }
    		   else {
    			   ans[i]=a[i-1];
    		   }
    	   }
    	   System.out.println(Arrays.toString(ans));
	}

}
