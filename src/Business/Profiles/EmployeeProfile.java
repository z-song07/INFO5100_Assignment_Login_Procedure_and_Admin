/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Business.Profiles;

import Business.Person.Person;

/**
 *
 * @author kal bugrara
 */
public class EmployeeProfile extends Profile {

    String title;
    String officeUnit;
    int yearsAsEmployee;
    
    public EmployeeProfile(Person p) {
        super(p); 
    }
    
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getOfficeUnit() {
        return officeUnit;
    }

    public void setOfficeUnit(String officeUnit) {
        this.officeUnit = officeUnit;
    }
    
    public int getYearsAsEmployee() {
        return yearsAsEmployee;
    }

    public void setYearsAsEmployee(int yearsAsEmployee) {
        this.yearsAsEmployee = yearsAsEmployee;
    }
    @Override
    public String getRole(){
        return  "Admin";
    }

}