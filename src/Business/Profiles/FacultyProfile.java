/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Profiles;

import Business.Person.Person;

/**
 *
 * @author csong
 */
public class FacultyProfile extends Profile{

    
    String Department = null;
    
    public FacultyProfile(Person p) {
        super(p);
    }
    
    public String getDepartment() {
        return Department;
    }

    public void setDepartment(String Department) {
        this.Department = Department;
    }
    
    
    @Override
    public String getRole() {
        return "Faculty";
    }
}
