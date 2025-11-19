package Arrays;
import java.util.Arrays;
public class Palandrom {
	public static void main(String[] args) {
		int []a= {10,20,30,40,50};
		int []b=new int[5];
		int i=0;
		int j=0;
		for(i=0;i<a.length;i++) {
			b[a.length-1-i]=a[i];
		}
		
		while(j<a.length) {
			if(a[j]!=a[j]) {
				break;
			}
			j++;
		}
		System.out.println(Arrays.toString(b));
	}

}
