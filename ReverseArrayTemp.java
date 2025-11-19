package Arrays;
import java.util.Arrays;
public class ReverseArrayTemp {
	public static void main(String[] args) {
	        int []a= {1,2,3,4,5,6};
	        int temp;
	        for(int i=0,j=a.length-1;i<j;i++,j--) {
	        	temp=a[i];
	        	a[i]=a[j];
	        	a[j]=temp;
	        }
	        System.out.println(Arrays.toString(a));
	        		
	}

}
