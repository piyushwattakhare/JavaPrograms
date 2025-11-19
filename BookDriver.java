package Arrays;

public class BookDriver {
     public static void main(String[] args) {
	ArrayBook [] b=new ArrayBook[3];
	b[0]= new ArrayBook("Classmate",200.00,200);
	b[1]=new ArrayBook("Camlin",150.00,150);
	b[2]=new ArrayBook("Yuva",130.00,150);
	
	
	for(int i=0;i<b.length;i++) {
	 
		System.out.println(b[i].toString());
		b[i].displayBook();
        }

    }
}
