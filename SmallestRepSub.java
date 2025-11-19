package Arrays;

public class SmallestRepSub {
	
	public static void main(String[] args) {
		int []ar= {4,2,3,4,5,6,1,1,8};
		int max=0;
		int index=0;
		int ct=0;
		for(int i=0;i<ar.length-1;i++) {
			  
				if(ar[i]==ar[i+1]) {
					ct++;	
				}
			else if(ct>0) {
				if(ct+1<=2) {
				max=ct+1;
				index=ar[i];
				}
				ct=0;
			}
		}
		System.out.println(index+" Is Repeating For "+max+" Times");
	}

}
