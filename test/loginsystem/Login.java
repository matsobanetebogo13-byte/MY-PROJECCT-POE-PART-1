package loginsystem;
public class Login {
  //====================
  //USERNAME VALIDATION
  //====================
public boolean checkUsername(String username){
    return username.contains("_") && username.length()<=5;
}
//====================
  //PASSWORD VALIDATION
  //====================
public String checkPassword(String password){
    if (password.length()>=8 && password.matches("A-Z") 
        && password.matches("0-9")
        && password.matches("a-zA-Z0-9")){
        System.out.println("Enter password.");
    return "Password successfully captured";
  } else{
    return "Password is not correctly formatted; "
           + "please ensure that the password contains at least eight characters,"
           + "a capital letter,a number and a special character" ;
    }
}
  //===================================
  //CELL PHONE NUMBER VALIDATION(CHECK)
 //=====================================
public String checkCellPhoneNumber(String number){
    if (number.startsWith("+27")&& number.length() == 10){
        System.out.println("Enter your cell phone number.");
    return "Cell phone number successfully captured" ;   
  } else{
    return "Cell number is incorrectly formatted or does not contain an international code;"
            + "please enter correct number and try again" ;  
    }
} 
//==============
//REGISTER USER
//==============
public String registerUser(String username, String password, String cellphonenumber){
    if (checkUsername(username)){
    return"Username is not correctly formatted;"
           + "please ensure that your username contains an underscore"
           + "and is no longer that five characters";    
  } 
    if (checkPassword(password).equals("Password successfully captured.")){
    return "please ensure that the password contains at least eight characters,"
           + "Password is not correctly formatted, "
           + "a capital letter,a number and a special character" ;
     }
    String number = null;
    if (checkCellPhoneNumber(number).equals("Cell phone number successfully captured.")){
    return "please enter correct number and try again"
            + "Cell number is incorrectly formatted or does not contain an international code" ;  
    }
    return "Welcome <user first name> , <user last name> it is great to you.";
}
 //==========
 //LOGIN USER
 //==========
public boolean loginUser(String username , String password){
    return username.equals("ky1_1") && password.equals("Ch&&sec@ke99!");
}
}
