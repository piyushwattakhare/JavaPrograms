package Arrays;
import java.util.Arrays;
public class Conquer {
    public static void main(String[] args) {
		int []a= {1,3,5,7,9};
		int []b={2,4,6,8,10,20,30};
		int []ans=new int[a.length+b.length];
		int i=0,j=0,k=0;
	
		while(i<a.length && j<b.length) {
			if(a[i]>b[j]) {
				ans[k]=b[j];
				j++;
				k++;
			}
			else if(a[i]<=b[j]) {
				ans[k]=a[i];
				k++;
				i++;
			}
		}
		while(i<a.length) {
			ans[k]=a[i];
				k++;
				i++;
		}
		while(j<b.length) {
			ans[k]=b[j];
			k++;
			j++;
		}
		System.out.println(Arrays.toString(ans));
		
	}
}

