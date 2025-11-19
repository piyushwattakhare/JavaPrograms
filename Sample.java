//package Arrays;
//
//import java.util.Iterator;
//
//public class studentDB {
//   private String user;
//   private String pass;
//   
//   private student[] db=new student[10];
//   private boolean checkLogin;
//   
//   private int size;
//   public studentDB() {
//	   
//   }
//   public studentDB(String user, String pass, student[] db, boolean checkLogin, int size) {
//	super();
//	     		this.user = user;
//	     		this.pass = pass;
//	     		System.out.println("DB Created");
//   }
//   public boolean login(String user,String pass) {
//	   if(user==this.user && pass==this.pass) {
//		   checkLogin=true;
//		   System.out.println("LogIn Success");
//		   return true;
//	   }
//	   System.out.println("Invalid Credantiols");
//	   return false;
//   }
//     public boolean addStudent(String name,int age,int year,String degree,int marks,String blood,char gender,int roll) {
//       if(checkLogin) {
//    	   if(size<db.length*0.7) {
//    		   db[size]=new student(name,age,year,degree,marks,blood,gender,roll);
//    		   size++;
//    		    System.out.println(name+"Students Added!");
//    		    return true;
//    	   }
//    	   else {
//    		   student []temp=new student[db.length*2];
//    		   for(int i=0;i<size;i++) {
//    			   temp[i]=db[i];
//    		   }
//    		   db[size]=new student(name,age,year,degree,marks,blood,gender,roll);
//    		   size++;
//    		   System.out.println(name+"Student Added");
//    		   return true;
//    	   }
//       }
//       System.out.println("Please Log In");
//       return false;
//     }
//     public void printDB() {
//    	 if(checkLogin) {
//    		 for(int i=0;i<size;i++) {
//    			 System.out.println(db[i]);
//    		 }
//    	 }
//    	 else {
//    		 System.out.println("Please Login");
//    	 }
//     }
//     public boolean searchByName(String name)
//     {
//    	 if(checkLogin) {
//    		 for(int i=0;i<size;i++) {
//    			 if(db[i].name.equalsIgnoreCase(name)) {
//    				 return true;
//    			 }
//    		 }
//    	 }
//    	 public void searchByRoll() {
//    		 if(checkLogin) {    	 
//    		 for(int i=0;i<size-1;i++) {
//    			 for(int j=0;j<size-1-i;j++) {
//    			 if(db[j].roll>db[j+1].roll) {
//    				 student temp=db[j];
//    				 db[j]=db[j+1];
//    				 db[j+1]=temp;
//    			 }
//    		 }
//    	 }
//     }
//    		 System.out.println("Please LogIn");
//   }
//    	 public bloolean romoveByName(String name) {
//    		 if(checkLogin) {
//    			 int i=0;
//    			 for(i=0;i<size;i++) {
//    				 if(db[i].name.equals(name)) {
//    					 break;
//    				 }
//    			 }
//    			 if(i<size) {
//    				 student temp[]=new student[db.length-1];
//    				 for(int j=0;j<size;j++) {
//    					 if(j<i) {
//    						 temp[j]=db[j];
//    					 }
//    					 else if(j>i) {
//    						 temp[j-1]=db[j];
//    					 }
//    				 }
//    				 size--;
//    				 db=temp;
//    				 
//    				 System.out.println(name+"removed from DB");
//    				 return true;
//    				 
//    				 
//    			 }
//    			 else {
//    				 System.out.println("Student Not Found");
//    				 return false;
//    			 }
//    				 
//    			 }
//    		 }
//    	 }
//
