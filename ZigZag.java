package Arrays;
import java.util.Arrays;
public class ZigZag {
	public static void main(String[] args) {   
       int []a= {1,3,5,7,9};
       int []b= {2,4,6,8,10,11,12,13};
       int []c=new int[a.length+b.length];
    int i;
    int j = 0;
       if(a.length<b.length) {
       for(i=0;i<a.length;i++,j+=2) {
    	   c[j]=a[i];
    	   c[j+1]=b[i];
       }
       while(i<b.length) {
    	   c[j]=b[i];
    	   i++;
    	   j++;
      }
    }
       System.out.println(Arrays.toString(c));
  }
}
