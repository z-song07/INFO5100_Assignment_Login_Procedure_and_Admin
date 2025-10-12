/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Business.UserAccounts;

import Business.Person.Person;
import Business.Profiles.Profile;
import java.text.SimpleDateFormat;
import java.util.Date;



/**
 *
 * @author kal bugrara
 */
public class UserAccount {
    
    Profile profile;
    String username;
    String password;
    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    String lastActivityTime;
    String lastUpdatedTime;
    
    public UserAccount (Profile profile, String un, String pw){
        username = un;
         password = pw;
         this.profile = profile;

    }

    public String getPersonId(){
        return profile.getPerson().getPersonId();
    }
    
    public Person getPerson() {
        return profile.getPerson();
    }
    
    public String getUserLoginName(){
        return username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
    public boolean isMatch(String id){
        if(getPersonId().equals(id)) return true;
        return false;
    }
    public boolean IsValidUser(String un, String pw){
        
        if (username.equalsIgnoreCase(un) && password.equals(pw)) return true;
        else return false;
        
    }
    
    public String getRole(){
        return profile.getRole();
    }
        
    public Profile getAssociatedPersonProfile(){
        return profile;
    }
    public void setProfile(Profile p) {
        profile = p;
    }
    
    public void setLastActivityTime() {
        Date currentTime = new Date();
        lastActivityTime = formatter.format(currentTime);
    }
    
    public String getLastActivityTime() {
        // handle  if the user never logged in
        if (lastActivityTime == null) {
            return "Never logged in";
        }
        return lastActivityTime;
    }
    
    public void setLastUpdatedTime() {
        Date currentTime = new Date();
        lastUpdatedTime = formatter.format(currentTime);
    }
    
    public String getLastUpdatedTime() {
        // handle  if the user never updated
        if (lastUpdatedTime == null) {
            return "Never updated";
        }
        return lastUpdatedTime;
    }
        
    @Override
        public String toString(){
            
            return getUserLoginName();
        }
        
}

