package Arrays;
import java.util.Arrays;
public class Sample1 {
	public static void main(String[] args) {
		int []a= {1,2,3,45,6};
//		int[]ans=new int[a.length-1];
//		int index=3;
//	for(int i=0;i<a.length;i++) {
//		if(i<index) {
//			ans[i]=a[i];
//		}
//		else if(i>index) {
//			ans[i-1]=a[i];
//		}
//	}
	
		int ele=3;
		int i=0;
		for( i=0;i<a.length;i++) {
			if(a[i]==ele) {
				break;
			}
			}
		
			if(i==a.length) {
			System.out.println("element not Found");
			}
			else {
				System.out.println("Element Found");
			}
			
//		}
//	System.out.println(Arrays.toString(ans));
//	}

}
}
