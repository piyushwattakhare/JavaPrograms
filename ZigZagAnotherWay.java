package Arrays;
import java.util.Arrays;
public class ZigZagAnotherWay {
   public static void main(String[] args) {
	   int []a= {1,3,5,7,9};
       int []b= {2,4,6,8,10,11,12,13};
     
       
       System.out.println(Arrays.toString(ZigZag(a,b)));
}
   public static int[]ZigZag(int[]a,int []b)
   {
	   int []c=new int[a.length+b.length];
	   int i=0,j=0;
	   while(j<c.length) {
		   if(i<(a.length<b.length?a.length:b.length)) {
			   c[j]=a[i];
			   c[j+1]=b[i];
			   i++;
			   j+=2;
	   }
		   else {
			   if(a.length<b.length){
				   c[j++]=b[i++];
			   }
			   else {
				   c[j++]=a[i++];
			   }
		   
		   }
   }
	   return c;
}
}

