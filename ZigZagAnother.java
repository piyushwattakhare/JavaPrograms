package Arrays;
import java.util.Arrays;
public class ZigZagAnother {
     public static void main(String[] args) {
    	 int []a= {1,3,5,7,9};
         int []b= {2,4,6,8,10,11,12,13};
         int []c=new int[a.length+b.length];
        
         if(a.length<b.length) {
        	 int i=0,j=0;
        	 while(i<a.length) {
        		 if(i<a.length) {
        			 c[j]=a[i];
        			 c[j+1]=b[i];
        			 j+=2;
        			 i++;
        		 }
        		 else {
        			 if(a.length<b.length)
        			 c[j++]=b[i++];
        			 else {
        				 c[j++]=a[i++];
        			 }	
        		 }
        	 }
        	 System.out.println(Arrays.toString(c));	 
         }
         
	}
}
