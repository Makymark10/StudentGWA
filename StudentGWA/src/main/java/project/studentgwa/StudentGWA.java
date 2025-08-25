/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package project.studentgwa;

import java.text.DecimalFormat;
import project.studentgwa.mainForm;

/**
 *
 * @author Acer
 */
public class StudentGWA {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        mainForm mainForm = new mainForm();
        mainForm.setVisible(true);
        mainForm.pack();
        mainForm.setLocationRelativeTo(null);
    }
    
    
//      private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {                                         
//        String totalRatingsS = jTextField253.getText();
//        String totalUnitsS = jTextField255.getText();
//        DecimalFormat df = new DecimalFormat("0.00");
//        double result;
//        if(!totalRatingsS.isEmpty() && !totalUnitsS.isEmpty()) {
//            double totalRatings = Double.parseDouble(totalRatingsS);
//            double totalUnits = Double.parseDouble(totalUnitsS);
//            result = formula.GWATotal(totalRatings, totalUnits);
//            //System.out.println(result);
//            String results = df.format(result);
//            jTextField250.setText(String.valueOf(results));
//            if(result <= 3.0) {
//                outResult.setText("You've Passed the Subject<3!!");
//                outResult.setBackground(new java.awt.Color(51, 255, 0));
//                jButton1.setVisible(false);
//            }
//            else {
//                outResult.setText("You've Failed the Subject ;{!!");
//                outResult.setBackground(new java.awt.Color(255,51,51));
//                jButton1.setVisible(false);
//            }
//           
//        }
    //}        
}
