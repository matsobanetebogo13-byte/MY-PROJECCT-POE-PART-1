
import java.util.Scanner;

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
 
 

 






 

