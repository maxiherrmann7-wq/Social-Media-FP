package org.example;

public class User {
    public String username;
    private String password;
   
    User(String username, String password) {
        this.username = username;
        this.password = password;    
    }

   public String getUsername(){
    return username;
   }
}
