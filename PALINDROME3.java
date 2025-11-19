package Arrays;

public class PALINDROME3 {

	public static boolean isPalindrome(int[] a)
	{
		for (int i = 0; i < a.length/2; i++) {
			if (a[i]!=a[a.length-1-i]) {
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		int[]a= {1,2,3,2,1};
		boolean flag = isPalindrome(a);
		System.out.println(flag?"It is Palandrom":"It is Not Palandrom");

	}
}
