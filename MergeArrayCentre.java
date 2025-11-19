package Arrays;
import java.util.Arrays;
public class MergeArrayCentre { 
	public static void main(String[] args) {
     int []a= {1,2,3,7,8,9};
     int []b= {4,5,6};
     int i=0,j=0;
     int index=3;
     int []ans=new int[a.length+b.length];
     for(i=0;i<ans.length;i++) {
    	 if(i<index) {
   		 ans[i]=a[i];
    	 }
    	 else if(j<b.length) {
    		 ans[i]=b[j];
    		 j++;
    	 }
    	 else {
    		 ans[i]=a[i-b.length];
    	 }
     }
     System.out.println(Arrays.toString(ans));
	}

}
