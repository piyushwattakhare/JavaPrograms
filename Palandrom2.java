package Arrays;

public class Palandrom2 {
     public static void main(String[] args) {
		int[]a= {1,2,3,2,1};
		int i=0,j=a.length-1;
		boolean flag=false;
		while(i<=j) {
			if(a[i]==a[j]) {
				flag=true;
				i++;
				j--;
			}
			else{
				flag=false;
				break;
			}
		}
		System.out.println(flag?"It is Palandrom":"It is Not Palandrom");
		
	}
}
