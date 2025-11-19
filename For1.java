package Arrays;

public class For1 {
    public static void main(String[] args) {
		String []names= {"RAM","SHYAM","JYOTI","LAXMAN"};
       for(int i=0;i<names.length;i++) {
    	   if(i<names.length-1) {
    		  System.out.print(names[i]+",");
    	   }
    	   else {
    		   System.out.print(names[i]);
    	   }
    	   
       }
    }
}
