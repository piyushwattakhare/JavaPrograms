package Arrays;

import java.util.Arrays;

public class Practice {
	 
	public static void main(String[] args) {
	int []ar= {1,3,5,7,9,11,13,48};
	int []ar1= {2,4,6,8,10,12,14,16,90,34,6};
	int []c=new int[ar.length+ar1.length];
	
	int i=0,j=0,k=0;
	
	while(i<ar.length && j<ar1.length) {
		c[k++]=ar[i++];
		c[k++]=ar1[j++];
	}
	while(i<ar.length) {
		c[k++]=ar[i++];
	}
	while(j<ar1.length) {
		c[k++]=ar1[j++];
	}
	System.out.println(Arrays.toString(c));
	}
   
    } 




