package loginsystem;

public class LoginTest {
  Login login = new Login();
//=============
//USERNAME TEST
//=============
  // USERNAME TEST 1
public void testUsernameCorrectFormattedTrue(){
   assertTrue(login.checkUsername("ky1_1"));
} 
  // USERNAME TEST 2
public void testUsernameIncorrectFormattedFalse(){
    assertFalse(login.checkUsername("kyle!!!"));
}
  // USERNAME FINAL TEST 1
public void testUsernameCorrectMessage(){
    String expected = "Welcome <user first name>,"
            + "<user last name> it is great to see you";
    String var= login.registerUser("ky1_1", "Ch&&sec@ke99!","+27 ********");
     assertEquals(expected,var);
}
   //USERNAME FINAL TEST 2
public void testUsernameIncorrectMessage(){
    String expected = "Username is mot correctly formatted,"
            + "please ensure that your username contains an underscpre and is no more than five characters in length.";
    String var = login.registerUser("kyle!!1","Ch&&sec@ke99!", "+27 ********");
     assertEquals(expected,var);
}
//=============
//PASSWORD TEST
//=============
  //PASSWORD TEST 1
public void testValidPasswordMessage(){
    String expected = "Password successfully captured.";
    String var = login.checkPassword("Ch&&sec@ke99!");
    assertEquals(expected,var);
}
  //PASSWORD TEST 2
public void testInvalidPasswordMessage(){
    String expected = "Password is not correctly formatted; "
           + "please ensure that the password contains at least eight characters,"
           + "a capital letter,a number and a special character" ;
    String var = login.checkPassword("Password");
    assertEquals(expected,var); 
}
//======================
//CELL PHONE NUMBER TEST
//=====================
   //CELL PHONE NUMBER TEST 1
public void testValidCellPhoneNumber(){ 
    String expected = "Cell phone number successfully captured" ;  
    String var = login.checkCellPhoneNumber("+27 ********");
     assertEquals(expected,var);
}
 //CELL PHONE NUMBER TEST 2
public void testInalidCellPhoneNumber(){
    String expected = "Cell number is incorrectly formatted or does not contain an international code;"
            + "please enter correct number and try again";
    String var = login.checkCellPhoneNumber("**********");
     assertEquals(expected,var);
}
//===========
//LOGIN TEST
//===========
   //LOGIN TEST 1
public void testLoginSuccessful(){
    assertTrue(login.loginUser("ky1_1", "Ch&&sec@ke99!"));
}
public void testLoginFailed(){
    assertFalse(login.loginUser("wrong user", "password"));
}

    private void assertTrue(boolean checkUsername) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    private void assertFalse(boolean checkUsername) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    private void assertEquals(String expected, String var) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
   public static void main(String[] args) {
 
   } 
}
 
 
 
 
