package Arrays;

import java.util.Arrays;

public class UnionOfTwoArrays {
	public static void main(String[] args) {
		int []a= {1,2,3,4,5,6};
		int []b={7,8,1,2,9,0};
	    boolean []check=new boolean[b.length];
		int j=0;
		int ct=0;
		for(int i=0;i<a.length;i++)
		{
		   for(j=0;j<b.length;j++) {
			   if(a[i]==b[j]) {
				 check[j]=true;
				  ct++;
				  break;
			}
		  }
		}
		int []ans=new int[a.length+b.length-ct];
		for(int k=0,l=0;k<ans.length;) {
			if(k<a.length) {
              ans[k]=a[k];
            		  k++;
			}
			else {
				if(!check[l]) {
					ans[k]=b[l];
					k++;
					l++;
				}
				else {
					l++;
				}
			}
			
			
		}
	System.out.println(Arrays.toString(ans));	
		
	}
}
