/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project.studentgwa.function;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import project.studentgwa.function.validation;
import project.studentgwa.function.updaterS;
import project.studentgwa.function.someFormula;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 *
 * @author Acer
 */
public class eventListener {
    validation check = new validation();
    updaterS push = new updaterS();
    someFormula formula = new someFormula();
    
    public void updateLableName(JTextField  root, JTextField change) {
        root.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                updateOutputName();
            }

            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                updateOutputName();
            }

            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                updateOutputName();
            }

            private void updateOutputName() {
                if (check.checkLetter(root.getText())) { 
                    change.setText(root.getText());
                } else {
                    change.setText(""); 
                }
            }
        });
    }
    public void updateLableCourse(JTextField  root, JTextField change) {
        root.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                updateOutputName();
            }

            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                updateOutputName();
            }

            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                updateOutputName();
            }
            private void updateOutputName() {
                change.setText(root.getText());
            }

        });
    }

    public void numListener(JTextField input) {
        input.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                
                if (!Character.isDigit(c) && c != '.' && c != KeyEvent.VK_BACK_SPACE) {
                    e.consume();
                    JOptionPane.showMessageDialog(null, "Only numbers and one decimal point are allowed!", "Invalid Input", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                if (c == '.' && input.getText().contains(".")) {
                    e.consume();
                    JOptionPane.showMessageDialog(null, "Only one decimal point is allowed!", "Invalid Input", JOptionPane.WARNING_MESSAGE);
                }else {
                    
                }
            }
        });
    }
    
    public void sumListener(JTextField input1, JTextField input2, JTextField update) {
        DocumentListener listener = new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                push.syncTextUnit(input1, input2, update);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                push.syncTextUnit(input1, input2, update);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                push.syncTextUnit(input1, input2, update);
            }
        };

        input1.getDocument().addDocumentListener(listener);
        input2.getDocument().addDocumentListener(listener);
    }
    
    public void sumTotalListener(JTextField[] sumOf, JTextField location, int Multiplyer) {
        DocumentListener listener = new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                updateResult();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                updateResult();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                updateResult();
            }

            private void updateResult() {
                double sum = 0.0;
                for (JTextField field : sumOf) {
                    if (field != null) {
                        String text = field.getText().trim();
                        if (!text.isEmpty()) {
                            try {
                                sum += Double.parseDouble(text);
                            } catch (NumberFormatException ex) {
                                // Ignore invalid inputs
                            }
                        }
                    }
                }
                
                push.updateTotalSum(String.valueOf(formula.unitOneMulti(sum, Multiplyer)), location);
            }
        };
        for (JTextField field : sumOf) {
            field.getDocument().addDocumentListener(listener);
        }
    }
    
    public void sumOfAll(JTextField[] sumOf, JTextField locationSum) {
        DocumentListener listener = new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                updateResult();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                updateResult();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                updateResult();
            }

            private void updateResult() {
                double sum = 0.0;
                for (JTextField field : sumOf) {
                    if (field != null) {
                        String text = field.getText().trim();
                        if (!text.isEmpty()) {
                            try {
                                sum += Double.parseDouble(text);
                            } catch (NumberFormatException ex) {
                                // Ignore invalid inputs hackdog
                            }
                        }
                    }
                }
                push.updateTotalSum(String.valueOf(sum), locationSum);
//                double result = 0;
//                if(numberOfMultiplayer >= 6) {
//                   result = formula.unitOneMulti(sum, 1);
//                   push.updateTotalSum(String.valueOf(sum), locationSumTotal);
//                } 

            }
        };
        //locationSum.getDocument().addDocumentListener(listener);
        for (JTextField field : sumOf) {
            field.getDocument().addDocumentListener(listener);
        }
    }
    
    public void unitSumTotal(JTextField input, JTextField update, int Multiplyer) {
        // Add a DocumentListener to dynamically update the result
        DocumentListener listener = new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                updateResult();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                updateResult();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                updateResult();
            }

            private void updateResult() {
                try {
                    String text = input.getText();
                    if (!text.isEmpty()) {
                        double inputValue = Double.parseDouble(text);
                        double result = formula.unitOneMulti(inputValue, Multiplyer);
                        push.updateTotalSum(String.valueOf(result), update);
                    } else {
                        update.setText("");
                    }
                } catch (NumberFormatException ex) {
                   // update.setText("Invalid input");
                }
            }
        };

        input.getDocument().addDocumentListener(listener);
    }
    
    public void listenerOfInputUnitsGrade(JTextField outputName, JTextField outputCourse, JTextField[] allUnitsGrades) {
        DocumentListener listener = new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                updateResult();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                updateResult();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                updateResult();
            }

            private void updateResult() {
                try {
                     if (!outputName.getText().isEmpty() && !outputCourse.getText().isEmpty()) {
                        //push.updateFunction(outPut1, outPut2, result);
                        push.activeUpdateEnable(allUnitsGrades);
                        
                    } else {
                        push.updateDisabled(allUnitsGrades);
                    } 
                } catch (Exception ex) {
                    System.out.print(ex);
                }
            }
        };

        outputName.getDocument().addDocumentListener(listener);
        outputCourse.getDocument().addDocumentListener(listener);

    }

     
    
}
