package Arrays;

public class MaxElement {
        public static void main(String[] args) {
			int []a= {1,0,43,6,98,0,4,6,100,8,4};
			int max=Integer.MIN_VALUE;
			for(int i=0;i<a.length;i++) {
				if(a[i]>max)
				{
					max=a[i];
				}
			}
			System.out.println(max);
		}
}
