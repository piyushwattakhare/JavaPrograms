package Arrays;

public class SumOfArray {
	public static void main(String[] args) {
		int sum=0;
	int []arr= {1,2,3,4};
	System.out.println("Given Array");
	  for(int a=0;a<arr.length;a++) {
		  if(a<arr.length-1) {
			  System.out.print(arr[a]+",");
		  }
		  else
		  {
			  System.out.print(arr[a]);
		  }
	  }
	  System.out.println("Sum Of Array:");
	for(int i=0;i<arr.length;i++) {
		sum= sum+arr[i];
	}
		System.out.println(sum);
		
	}
   } 

