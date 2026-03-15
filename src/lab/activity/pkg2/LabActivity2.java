/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab.activity.pkg2;

import javax.swing.JOptionPane;

/**
 *
 * @author User
 */
public class LabActivity2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        int num1 = Integer.parseInt(JOptionPane.showInputDialog("Enter First integer value:"));
        
        int num2 = Integer.parseInt(JOptionPane.showInputDialog("Enter Second integer value:"));
        
        if (num1 > num2) {
            JOptionPane.showMessageDialog(null, "Greater Than\n(" + num1 + " > " + num2 +
           ") = true");
        }else if (num1 < num2) {
            JOptionPane.showMessageDialog(null, "Greater Than\n(" + num1 + " > " + num2 +
           ") = false");     
    }
    
        if (num1 < num2) {
            JOptionPane.showMessageDialog(null, "Less Than\n(" + num1 + " < " + num2 +
           ") = true");
        }else if (num1 > num2) {
            JOptionPane.showMessageDialog(null, "Less Than\n(" + num1 + " < " + num2 +
           ") = false");
        }
    
            
        if (num1 == num2) {
            JOptionPane.showMessageDialog(null, "Equal To\n(" + num1 + " == " + num2 +
           ") = true");
        }else if (num1 != num2) {
            JOptionPane.showMessageDialog(null, "Equal To\n(" + num1 + " == " + num2 +
           ") = false");
        
    }
}

}
