/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Business.Person;

import Business.Profiles.Profile;
import java.util.ArrayList;

/**
 *
 * @author kal bugrara
 */
public class PersonDirectory {
    
      ArrayList<Person> personlist ;
    
      public PersonDirectory (){
          
       personlist = new ArrayList();

    }

    public Person newPerson(String name) {

        Person p = new Person(name);
        personlist.add(p);
        return p;
    }

    public Person findPerson(String id) {

        for (Person p : personlist) {

            if (p.isMatch(id)) {
                return p;
            }
        }
            return null; //not found after going through the whole list
         }
    
    public void deletePerson(Person p) {
        personlist.remove(p);
    }
            
    public ArrayList<Person> getPersonDirectory() {
        return personlist;
    }
    
    public ArrayList<Profile> getNoAccountProfiles() {
        ArrayList<Profile> pendingProfiles = new ArrayList<>();
        for (Person p: personlist) {
            Profile assignedProfile = p.getProfile();
            // check if the person has a profile
            if (assignedProfile != null) {
                // check if the person does NOT have an account
                if(assignedProfile.getUserAccountLinked() == null) {
                    // This person has profile but no account
                    pendingProfiles.add(assignedProfile);
                }
            }
            
        }
        return pendingProfiles;
    }
}
