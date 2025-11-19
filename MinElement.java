package Arrays;

public class MinElement {
   public static void main(String[] args) {
		int []a= {1,0,43,6,98,0,4,6,100,8,4};
		int min=a[0];
		for(int i=0;i<a.length;i++) {
			if(a[i]<min) {
				min=a[i];
			}
		}
		System.out.println(min);
}
}
