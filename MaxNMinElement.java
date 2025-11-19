package Arrays;

public class MaxNMinElement {
	public static void main(String[] args) {
		int []a= {1,0,43,6,98,0,4,6,100,8,4};
		int firstmax=Integer.MIN_VALUE;
		int secmax=Integer.MIN_VALUE;
		for(int i=0;i<a.length;i++) {
			if(a[i]>firstmax) {
				secmax=firstmax;
				firstmax=a[i];
			}
			else if(a[i]>secmax && a[i]!=firstmax) {
				secmax=a[i];
			}
		}
		System.out.println(firstmax);
		System.out.println(secmax);
	}

}
