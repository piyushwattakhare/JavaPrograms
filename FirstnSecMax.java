package Arrays;

public class FirstnSecMax {
	public static void main(String[] args) {
	     int []a= {12,43,56,31,1,23,19};
	     int firstMax=Integer.MIN_VALUE;
	     int secMax=Integer.MIN_VALUE;
	     for(int i=0;i<a.length;i++) {
	    	 if(a[i]>firstMax) {
	    		 secMax=firstMax;
	    		 firstMax=a[i];
	    	 }
	    	 else if(a[i]>secMax && a[i]!=firstMax) {
	    		 secMax=a[i];
	    	 }
	     }
	     System.out.println(firstMax);
	     System.out.println(secMax);
}
}
