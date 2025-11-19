package Arrays;
import java.util.Arrays;
public class LongRepSub {
     public static void main(String[] args) {
		int []ar= {4,1,1,2,2,2,3,3,4,4,4,4,4,5,6,1,1,1,1,8,9,9};
		
		int max=0,index=0,ct=0;
		for(int i=0;i<ar.length-1;i++) {
			if(ar[i]==ar[i+1]) {
				ct++;
			}
			else if(ct+1>0) {
				if(ct>max){
				max=ct+1;
				index=ar[i];
			}
			ct=0;	
			}
			
		}
		System.out.println(index+" Is Repeating For "+max+" Times");
	}
}
