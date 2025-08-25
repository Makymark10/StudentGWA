/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project.studentgwa.function;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

/**
 *
 * @author Acer
 */
public class updaterS {
//    final boolean[] isUpdating = {false};
    public void syncTextUnit(JTextField source1, JTextField source2, JTextField target) {
        try {

            String text1 = source1.getText();
            String text2 = source2.getText();

            double value1 = text1.isEmpty() ? 0.0 : Double.parseDouble(text1);
            double value2 = text2.isEmpty() ? 0.0 : Double.parseDouble(text2);

            double sum = value1 * value2;


            target.setText(Double.toString(sum));
 
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, 
                "Please enter valid numeric values in both fields.", 
                "Input Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void updateTotalSum(String total, JTextField locUpdate) {
        locUpdate.setText(total);
    }
    
    public void updateFunction(JTextField outPut1, JTextField outPut2, JButton result) {
        outPut1.setEnabled(true);
        outPut2.setEnabled(true);
        result.setEnabled(true);
    }
    
    public void disabledOutputName(JTextField outPut1, JTextField outPut2, JButton result) {
        outPut1.setEnabled(false);
        outPut2.setEnabled(false);
        result.setEnabled(false);
    }
    public void defaultState(JLabel outputResult, JButton btnResult, JTextField gwa) {
        gwa.setText("");
        outputResult.setBackground(new java.awt.Color(255, 255, 0));
        outputResult.setText("");
        btnResult.setVisible(true);
    }
    
    public void activeUpdateEnable(JTextField[] allUnitsGrade) {
        for(JTextField eachJTextField : allUnitsGrade) {
            eachJTextField.setEnabled(true);
            eachJTextField.setBackground(new java.awt.Color(255,102,102));
        }
    }
    public void updateDisabled(JTextField[] allUnitsGrade) {
        for(JTextField eachJTextField : allUnitsGrade) {
            eachJTextField.setEnabled(false);
            eachJTextField.setBackground(new java.awt.Color(255,51,0));
        }
    }

}
