package loginsystem;

public class LoginSystem {
    private String username;
    private String password;
    private String cellPhoneNumber;
    
public static void main(String[] args) {
      String username;
      String password;
      String cellPhoneNumber;
}
   //CONSTRUCTER 
    public LoginSystem(String username , String password , String cellPhoneNumber ){
    this.username = username;
    this.password = password;
    this.cellPhoneNumber =  cellPhoneNumber;
   }
    //https://youtu.be/JKecvKiNX2I?si=G3R3sUKjVYWkuT2-
 //============================
 //1.CHECK USERNAME VALIDATION
//==============================
 public boolean checkUsername(){
     return username.contains("_") && username.length()<=5;
 }
 //============================
 //2.CHECK PASSWORD VALIDATION
 //============================
 public boolean checkPasswordComplexity(){
     if (password.length()<8)
     return false;
     boolean hasUppercase = false;
     boolean hasNumber = false;
     boolean hasSpecial = false;
  for (char c: password.toCharArray()){
     if (Character.isUpperCase(c))hasUppercase = true;
else if
   (!Character.isDigit(c)) {
    
}    else {
    hasNumber = true;
    }
    if (Character.isLetterOrDigit(c)){
      hasSpecial = true;
}
    return hasUppercase && hasNumber && hasSpecial;  
}
    return false;
} 
 //==========================
 //4.REGISTER USER VALIDATIOM
 //==========================
 public String registerUser(){
    System.out.println("Username successfully entered."); 
     if (checkUsername()){
    return "Username is not correctly formatted";
}
    System.out.println("Enter password.");
    if (checkPasswordComplexity()){
    return "Password does not meet requirments." ;
}
    System.out.println("Enter your cell phone number.");
    if (checkCellphoneNumber()){
    System.out.println("Enter your cell phone number.");   
    }
    return "User registered successfully." ;     
    }
   

 //==============
//5.LOGIN CHECK
 //==============
 public boolean loginUser(String enteredUsername, String enteredPssword){
    return enteredUsername.equals(username)&& enteredPssword.equals(password);
}
 //======================
 //6.LOGIN STATUS CHECK
 //======================
 public String returnLoginStatus(boolean LoginSuccess){
    if (LoginSuccess){
     return "Login successful.";
}   else{
     return "Login faild";   
    }
}

    private boolean checkCellphoneNumber() {
        throw new UnsupportedOperationException("Not supported yet."); 
        
    }
}
    
    

