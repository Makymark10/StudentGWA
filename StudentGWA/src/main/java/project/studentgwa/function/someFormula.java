/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project.studentgwa.function;

import java.text.DecimalFormat;
import javax.swing.JTextField;

/**
 *
 * @author Acer
 */
public class someFormula {
    public double sumAll(JTextField[] column) {
        double result = 0;
        for (JTextField data : column) {
            result += Double.parseDouble(data.toString());
        }
        return result;
    }
    
    public double unitOneMulti (double num, int unitMultiplyer) {
        if(unitMultiplyer == 1) {
            num *= 1;
        }
        else if(unitMultiplyer == 2) {
            num *= 1.5;
        }
        else if(unitMultiplyer == 3) {
            num *= 2;
        }
        else if(unitMultiplyer == 4) {
            num *= 3;
        }
        else if(unitMultiplyer == 5) {
            num *= 6;
        }
        else {
            num *= 9;
        }
        return num;
    }
    
    public static final DecimalFormat decfor = new DecimalFormat("0.00");  
    
    public double GWATotal(double rating, double unit) {
        double result = 0;
        result = rating / unit;
        return result;
        
    }
    
    
//    public double GWATotal(JTextField sumGrade, JTextField sumUnits) {
//        double result;
//        double value1 = sumGrade.getText().isEmpty() ? 0.0 : Double.parseDouble(sumGrade.getText());
//        double value2 = sumUnits.getText().isEmpty() ? 0.0 : Double.parseDouble(sumUnits.getText());
//        result = value1 / value2;zz
//        return result;
//    }
    
}
