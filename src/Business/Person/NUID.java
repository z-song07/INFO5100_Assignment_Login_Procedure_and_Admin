/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Person;

/**
 *
 * @author csong
 */
public class NUID {
    
    static int counter = 1;
    static int fixedLength =6;
    
    public NUID() {
        // not allow to create instance
    }
    
    public static String generateId() {
        String formatPadding = String.format("%%0%dd", fixedLength);
        String prefixFormat = "NUID" + formatPadding;
        String id = String.format(prefixFormat, counter);
        counter++;
        return id;
    }
}
