/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project.studentgwa.function;

/**
 *
 * @author Acer
 */
public class validation {
    
    public boolean checkLetter(String input) {
         if (input.equals("")) {
            return false;
        }
        for (int i = 0; i < input.length(); i++) {
            if (!Character.isLetter(input.charAt(i)) &&  input.charAt(i) != ' ' && input.charAt(i) != '.') {
                return false;
            }
        }
        return true;
    }
     public boolean checkCell(String input) {
         if (input.equals("")) {
            return false;
        }
        for (int i = 0; i < input.length(); i++) {
            if (!Character.isLetter(input.charAt(i)) &&  input.charAt(i) != ' ') {
                return false;
            }
        }
        return true;
    }
}
