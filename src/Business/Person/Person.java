/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Business.Person;

import Business.Profiles.Profile;

/**
 *
 * @author kal bugrara
 */
public class Person {

    private static int counter = 0;
    String name;
    String id;
    String address;
    String phone;

    
    public Person(String name) {
        this.name = name;
        id = Person.getNextPersonId();
    }

    public String getPersonId() {
        return id;
    }
    
    private static String getNextPersonId() {
        counter++;
        return counter + "";
    }
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
    
    public Profile getProfile() {
        return profile;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }
    Profile profile;

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public boolean isMatch(String id) {
        if (getPersonId().equals(id)) {
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return getPersonId();
    }

    
}
