package Arrays;
import java.util.Arrays;
public class RemoveFromIndex {
      public static void main(String[] args) {
    	  int []a= {1,2,3,4,5,6,7,8};
//    	  int index= 4;
    	    
    	  System.out.println(Arrays.toString(removeIndex(a,4)));
      }
    	  public static int[]removeIndex(int []a,int index) {
    		  if(index>=0 && index<=a.length) {
    			  
    			  int []ans=new int [a.length-1];
    			  for(int i=0; i<a.length;i++)
    			      {
    				  if(i<index) {
    					  ans[i]=a[i];
    				  }
    				  else if(i>index) {
    					  ans[i-1]=a[i];
    				  }
    			  }
    			  return ans;
    		  }
    		 return a;
    		  
    	  }
   	
	}


