package Arrays;

public class MinArrayElement {
     public static void main(String[] args) {
		 int []a= {10,1,20,-4,50,1,30};	
		 int min=Integer.MIN_VALUE;
		 min=a[0];
		 for(int i=0;i<a.length;i++) {
		    
			 if(a[i]<min) {
				 min=a[i];
			 }
		 }
		 System.out.println(min);
		}
}
