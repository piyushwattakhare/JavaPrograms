package Arrays;

public class ReccursionExp {
    
	public static void printNum(int num) {
		if(num>5)
			return;
		System.out.println(num);
		printNum(num+1);
		
	}
	public static void main(String[] args) {
		int num=1;
		printNum(num);
	}
}
