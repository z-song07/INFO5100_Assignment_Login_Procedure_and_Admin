/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Business.Profiles;

import Business.Person.Person;

import java.util.ArrayList;

/**
 *
 * @author kal bugrara
 */
public class StudentDirectory {


    ArrayList<StudentProfile> studentlist;

    public StudentDirectory() {

     studentlist = new ArrayList();

    }

    public StudentProfile newStudentProfile(Person p) {

        StudentProfile sp = new StudentProfile(p);
        studentlist.add(sp);
        return sp;
    }

    public StudentProfile findStudent(String id) {

        for (StudentProfile sp : studentlist) {

            if (sp.isMatch(id)) {
                return sp;
            }
        }
            return null; //not found after going through the whole list
    }
    
    public StudentProfile findStudentByNUID(String nuid) {

        for (StudentProfile sp : studentlist) {

            String existingNUID = sp.getNUID();
            // check if the NUID is NULL
            if (existingNUID != null) {
                if (sp.getNUID().equalsIgnoreCase(nuid)) {
                    return sp;
                }
            }
        }
        return null;
    }
    
    public boolean isNUIDUnique(String nuid) {
        for (StudentProfile sp : studentlist) {

            String existingNUID = sp.getNUID();
            // check if the NUID is NULL
            if (existingNUID != null) {
                if (sp.getNUID().equalsIgnoreCase(nuid)) {
                    return false;// not unique
                }
            }
        }
        return true; // unique
    }
    
    public void removeStudent(StudentProfile sp) {
        studentlist.remove(sp);
    }
    
    public ArrayList<StudentProfile> getStudentList() {
        return studentlist;
    }
    
}
