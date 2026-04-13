import java.util.Scanner;

public class CreateAccount {

    
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       
   String username;
   String password;
   String phoneNumber;
   //====================
   //USERNAME VALIDATION
   //====================
   System.out.println("Enter your username must contain _ and less than 5 characters:");
   username = scanner.nextLine();
   System.out.println("username succesfully captured:");
    if (username.contains("_") && username.length()<=5){
       
    } else { 
         
    } 
     //====================
     //PASSWORD VALIDATION
     //=====================
 System.out.print("Enter password: ");
  password = scanner.nextLine();
  
  boolean hasUppercase = false ;
  boolean hasNumber =  false ;
  boolean hasSpecial = false ;
  //LOOP FOR EACH CHARACTER
  //https://youtu.be/ZjHJrmYknrk?si=D8K1tMZeTNyygwzo
  for (int i = 0;i < password.length(); i++){
      char ch = password.charAt(i);
  if (Character.isUpperCase(ch)){
      hasUppercase = true;
  }
  if (Character.isDigit(ch)){
      hasNumber = true;
  }
  if (Character.isLetterOrDigit(ch)){
      hasSpecial = true;
     }
  }
//CHECKING ALL CONDITIONS
if (password.length() >=8 && hasUppercase && hasNumber && hasSpecial)
      {
      System.out.println("Password successfuly captured.");
    
  }
      else {  
          System.out.println("Password is correctly formatted.");
  }
  
//===========================
//CELL PHONE NUMBER VALIDATION
//===========================
  System.out.println("Enter cell phone number: ");
  String cellPhoneNumber = scanner.nextLine();
  if (cellPhoneNumber.length() == 10 && cellPhoneNumber.startsWith("0")&& cellPhoneNumber.matches("\\d+")) {
  System.out.println(" Cell phone number successfully captured.");
} else {
  System.out.println("Cell phone number is correctly formatted.");
           String name = "_";
           String surname = "_";
     System.out.println("Welcome " + name + "," + surname + "it is great to see you again. ");
}
}

    
public class Login1 {
 //=========================
//DECLARATION OF DATA TYPES
//==========================
    private String username;
    private String password;
    private String name;
    private String surname;
   
    public static void main(String[] args) { 
         Scanner scanner = new Scanner(System.in);
        //VARIABLES OUTSIDE MAIN METHOD 
   final String surname;
   final String name;
   final String password;
   final String username;
  //========import==========
  //USERNAME VALIDATION
  //===================
    System.out.println("Welcome <user first name> , <user last name> it is good to see you again. ");
    username = scanner.nextLine();
   if (username.contains("_") && username.length()<=5){
        System.out.println("username succesfully captured");
    } else { 
        System.out.println("Username or password incorrect , please try again") ;
    }
    //====================
   //PASSWORD VALIDATION
   //=====================
     System.out.print("Enter password: ");
      password = scanner.nextLine();
     if (password.contains("_") && username.length()<=5){
         System.out.println("password succesfully captured");
    } else { 
        System.out.println("Username or password incorrect , please try again");
         
    }   
  
    }
   //CONSTRUCTER USED WHEN USER REGISTERS
 public Login1(String username , String password , String name ,String surname){
    this.username = username;
    this.password = password;
    this.name = name;
    this.surname = surname;
    } 
  private Login1(){ 
    this.surname = surname;
    this.password = password;
    this.name = name;
    this.surname = surname;
  }
//LOGIN CHECK METHOD
public String loginUser(String username , String password){
    if (this.username.equals(username) && this.password.equals(password)){
      
        return "Welcome " + name + "," + surname + "it is great to see you again. ";
    }else{ 
        return null;
}
}
}
 
 

 






 


}
