package Arrays;

import java.util.Iterator;

public class FreqOfWord {
	public static void main(String[] args) {
		String []ar= {"1,A,u","4,u,F","5,q,X",
					 "7,u,V","9,s,Y","8,l,T",
					 "2,S,k","6,N,N","3,f,3"};
		
		System.out.println();
		
	}
	public static void reconstruct(int n,String [] ar) {
		for(int i=0; i<ar.length-1;i++) {
			for(int j=0;j<ar.length-1-i;j++) {
				if(ar[j].charAt(0)>ar[j+1].charAt(0)) {
					String temp=ar[j];
					ar[j]=ar[j+1];
					ar[j+1]=temp;
				}
			}
		}
		for(int i=1;i<ar[0].length();i++) {
			String passcode="";
			for(int j=0;j<ar.length;j++) {
				passcode=passcode+ar[j].charAt(i);
			}
			System.out.println(passcode);
			passcode="";
		}
		
	}

}
