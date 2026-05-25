/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package user;

import java.util.Scanner;

/**
 *
 * @author Mahlatse Phaka
 */
public class POE {
    
     static methodUser users = new methodUser();
public static String Username="";
public static String Password="";
public static String Firstname="";
public static String Lastname="";
public static String usernameLogin="";
public static  String passwordLogin="";

public void display(){
      //this will allow the user to be able to respond to the compliler
    Scanner input = new Scanner(System.in);
    POE poe =new POE();
    
        System.out.println("---------------------REGISTRATION-----------------------------");
    //prompt the user to enter their first name
    System.out.println("Enter Firstname");
     Firstname = input.next();
    
    //prompt the user to enter their lastname
   System.out.println("Enter Lastname");
     Lastname = input.next();
    do{
    //prompt the user to create a Username
    System.out.println("Create Username");
     Username = input.next();
    } while( users.checkUsername(Username)!=true);
    do{
    //prompt the user to creat a Password
    System.out.println("Create Password");
    Password = input.next();
    }while(users.checkPasswordComplexity(Password)!=true);
    do{
     System.out.println("--------------Login----------------");
    //prompt the user to input with information they registered with
    System.out.println("Enter username");
    poe.usernameLogin = input.next();
    
    //prompt the user to login with the password they registered with 
    System.out.println("Enter password");
   poe.passwordLogin = input.next ();
    }while(users.loginUser(usernameLogin,passwordLogin)!=true);
    
    }
}

   
    

