package Arrays;
import java.util.Arrays;
public class ReverseArray1 {
         public static void main(String[] args) {
			int []a= {1,2,3,4,5};	
			int i=0,j=a.length-1;
			for(;i<j;i++,j--) {
//				a[i]=a[i]+a[j];
//				a[j]=a[j]-a[i];
//				a[i]=a[i]-a[j];  SOMETHING IS WRONG HERE
			}
			System.out.println(Arrays.toString(a));
         }
}
