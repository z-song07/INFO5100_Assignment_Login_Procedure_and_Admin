/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Business.Profiles;

import Business.Person.Person;
import Business.UserAccounts.UserAccount;

/**
 *
 * @author kal bugrara
 */
public abstract class Profile {
    Person person;
    UserAccount userAccountLinked;
    
     public Profile(Person p){
        person = p;
        
        // establish a two way link with the person
        p.setProfile(this);
    }
    
    public abstract String getRole();
    
    public Person getPerson(){
        return person;
    }
    
    public void setUserAccountLinked(UserAccount ua) {
        this.userAccountLinked =ua;
    }
    
    public UserAccount getUserAccountLinked() {
        return userAccountLinked;
    }

    public boolean isMatch(String id) {
        if (person.getPersonId().equals(id)) {
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return getPerson().getPersonId();
    }
}
