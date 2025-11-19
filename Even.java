package Arrays;

public class Even {
	public static void main(String[] args) {
		System.out.println("Given Array:");
		int []arr= {1,2,3,4,5,7};
		for(int j=0;j<arr.length;j++) {
			if(j<arr.length-1) {
				System.out.print(arr[j]+",");
			}
			else {
				System.out.println(arr[j]);
			}
		}
		System.out.println("Even Numbers");
		for(int i=0;i<arr.length;i++)
			if(arr[i]%2==0) {
				if(i<arr.length-1-i) {
					System.out.print(arr[i]+",");
				}
				else {
					System.out.println(arr[i]);
				}
			}
			
	}

}
