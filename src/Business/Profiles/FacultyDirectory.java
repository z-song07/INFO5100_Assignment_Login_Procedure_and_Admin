/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Profiles;

import Business.Business;
import java.util.ArrayList;
/**
 *
 * @author csong
 */
public class FacultyDirectory {

    Business business;
    ArrayList<FacultyProfile> facultyList;
    
    public FacultyDirectory (Business b) {
        business = b;
        facultyList = new ArrayList();
    }
    
}
