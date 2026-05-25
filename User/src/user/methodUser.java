/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package user;

/**
 *
 * @author Mahlatse Phaka
 */
public class methodUser {
    
public static boolean checkUsername(String Username){
    //This method willcheck the Username complexity if it has an underscore and does not contain
    boolean check = false;
    for(int i=0; i<Username.length(); i++){
     if (Username.length()==5){
      
     if (Username.charAt(i)== 95){
     check = true;
         System.out.println("==========================");
         System.out.println("Username succesffully captured");
          System.out.println("==========================");
         break;
       }    
    }
     
     else{
          System.out.println("==========================");
         System.out.println("Username incorrect");
         
     check=false;
     break;
     }
     
    }
    return check;
    }
    
public static boolean checkPasswordComplexity(String Password){
    //This methods will check if the password has a Capital a Number a Special character and check
    boolean CapitalLetter = false;
    boolean Number = false;
    boolean Special = false;
    
    for(int i=0; i<Password.length();i++){
        
     if (Password.length()>=8){
         
     if (Password.charAt(i) >=65 && Password.charAt(i)<=90){
    CapitalLetter = true;
    }
     if (Password.charAt(i)>=48 && Password.charAt(i)<=57){
    Number = true;
    }
     if (Password.charAt(i)>=32 && Password.charAt(i)<=58 || Password.charAt(i) >=58 && Password.charAt(i) <=64 ){
    Special = true;
    }
     
         System.out.println("Password correct");
         break;
    }
     else{
         
           CapitalLetter = false;
           Number = false;
           Special = false;
           
         System.out.println("Password incorrectly");}
     break;
   
    }
     return CapitalLetter && Number && Special;
    //return false;
}
 
    public static String registerUser(String Username, String Password) {
    boolean USERLOG = checkUsername(Username);
    boolean PASSLOG= checkPasswordComplexity(Password);

    if (PASSLOG && USERLOG) {
        return "Two above conditions have been met the user has been registered";
    } else if (!PASSLOG) {
        return "the password does not meet the complexity requirements";
    } else {
        return "the username is incorrectly formatted";
    } 
 }
    
    public static boolean loginUser(String usernameLogin,String passwordLogin ){
        
    boolean Compare = false;
    
    //this methods will compare the register and login username and password if they match it will run
    if(POE.Username.equals(usernameLogin) && POE.Password.equals( passwordLogin)){
    Compare=true;
     returnLoginstatus(Compare);
    }
    else{
     Compare = false;
      returnLoginstatus(Compare);
    }
    return Compare;
   
    }
        static  String returnLoginstatus(boolean founds){
        if(founds){
           System.out.println("Succefull login");
    
           System.out.println("Welcome"+" "+POE.Firstname+""+" "+""+POE.Lastname+""+"it is great to see you again");
    
    
        }else if(!founds){
             System.out.println("failed to login");
             System.out.println("username or password incorrect please try again");
        }
        
        return null;
        
    
   
}



}
