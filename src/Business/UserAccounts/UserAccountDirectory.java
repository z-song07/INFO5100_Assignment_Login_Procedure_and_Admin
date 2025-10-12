/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Business.UserAccounts;

import Business.Profiles.Profile;

import java.util.ArrayList;

/**
 *
 * @author kal bugrara
 */
public class UserAccountDirectory {
    
      ArrayList<UserAccount> useraccountlist ;
    
      public UserAccountDirectory (){
          
       useraccountlist = new ArrayList();

    }

    public UserAccount newUserAccount(Profile p, String un, String pw) {

        if (findUserAccountByName(un) != null) {
            System.out.println("ERROR: Cannot create account with duplicate username: " + un);
            return null;
        }
        UserAccount ua = new UserAccount (p,  un,  pw);
        
        // link to the profile
        p.setUserAccountLinked(ua);
        
        useraccountlist.add(ua);
        return ua;
    }

    public UserAccount findUserAccountByName (String un) {
    
        for (UserAccount ua: useraccountlist) {
            if(ua.getUserLoginName().equalsIgnoreCase(un)) {
                return ua;
            }
        }
        return null;
    }
    
    public UserAccount findUserAccount(String id) {

        for (UserAccount ua : useraccountlist) {

            if (ua.isMatch(id)) {
                return ua;
            }
        }
            return null; //not found after going through the whole list
         }
    
     public UserAccount AuthenticateUser(String un, String pw) {

        for (UserAccount ua : useraccountlist) {

            if (ua.IsValidUser(un, pw)) {
                return ua;
            }
        }
            return null; //not found after going through the whole list
    }
    
    public void deleteUserAccount(UserAccount ua) {
        useraccountlist.remove(ua);
    }
     
    public boolean isUserNameUnique(String un) {
        for (UserAccount ua : useraccountlist) {

            String currentAccountName = ua.getUserLoginName();
            // check if the account name exist
            if (currentAccountName != null) {
                if (currentAccountName.equalsIgnoreCase(un)) {
                    return false;// not unique
                }
            }
        }
        return true; // unique
    }
    
    public ArrayList<UserAccount> getUserAccountList(){
         return useraccountlist;
    }
     
}
