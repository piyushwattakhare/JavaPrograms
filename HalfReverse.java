package Arrays;
import java.util.Arrays;
// USING SINGLE INDEX
// SECOND ARRAYS SHOUD GET INSERTED IN REVERSE
public class HalfReverse {
	public static void main(String[] args) {
	int []a= {1,2,3,4,5};
	int []b= {6,7,8,9,0};
	  
	System.out.println(Arrays.toString(HalfReverseCopy(a,b)));
	}
	public static int[]HalfReverseCopy(int []a,int []b) 
	{
		int []ans=new int[a.length+b.length];
		int i=0;
		while(i<ans.length) {
			if(i<a.length) {
				ans[i]=a[i];
				i++;
			}
			else {
				ans[i]=b[ans.length-1-i];
				i++;
			}
		}
		return ans;
	}
}


