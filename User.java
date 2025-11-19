package Arrays;

public class User {
       String name;
       int age;
       char gen;
       long phno;
       String boarding ;
       String dest;
       String email;
       
       public User() {
    	   
       }

	   public User(String name, int age, char gen, long phno, String boarding, String dest, String email) {
		super();
		this.name = name;
		this.age = age;
		this.gen = gen;
		this.phno = phno;
		this.boarding = boarding;
		this.dest = dest;
		this.email = email;
	 }
     public void displayUser() {
    	 System.out.println("Name: "+name);
    	 System.out.println("Age: "+age);
    	 System.out.println("Gender: "+gen);
    	 System.out.println("PhNo: "+phno);
    	 System.out.println("Boarding: "+boarding);
    	 System.out.println("dest: "+dest);
    	 System.out.println("Email: "+email);
    	 
    	 System.out.println("-------------------------------"); 
     }
     public String toString() 
     {
    	return"[Name:"+name+",Gen: "+gen+"]"; 
     }
}
