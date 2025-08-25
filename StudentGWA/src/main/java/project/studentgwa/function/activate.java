/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project.studentgwa.function;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import project.studentgwa.function.updaterS;
/**
 *
 * @author Acer
 */
public class activate {
    updaterS push = new updaterS();
    public void updateActive(JTextField outPut1, JTextField outPut2, JButton result) {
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
                    if (!outPut1.getText().isEmpty() && !outPut2.getText().isEmpty()) {
                        push.updateFunction(outPut1, outPut2, result);
                        
                    } else {
                        push.disabledOutputName(outPut1, outPut2, result);
                    } 
                } catch (Exception ex) {
                    System.out.print(ex);
                }
            }
        };

        outPut1.getDocument().addDocumentListener(listener);
        outPut2.getDocument().addDocumentListener(listener);
    }
    public void updateToDefault(JTextField outPut1, JTextField outPut2, JButton result, JLabel resultOutput, JTextField gwa) {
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
                    push.defaultState(resultOutput, result, gwa);
                } catch (Exception ex) {
                    System.out.print(ex);
                }
            }
        };

        outPut1.getDocument().addDocumentListener(listener);
        outPut2.getDocument().addDocumentListener(listener);
    }

}
