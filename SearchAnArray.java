package Arrays;

public class SearchAnArray {
    public static void main(String[] args) {
		int []a={1,2,3,4,5,6};
		int check=6;
		int i;
		for(i=0;i<a.length;i++) {
			if(a[i]==check) {
				break;
			}
		}
		if(i==a.length) {
			System.out.println("Element Not Found");
		}
		else {
			System.out.println("Element Found");
		}
	}

}
