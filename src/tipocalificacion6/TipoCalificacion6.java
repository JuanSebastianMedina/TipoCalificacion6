/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tipocalificacion6;
/**
 * @author juanse
 * fecha: viernes 05 de septiembre de 2025
 * Requerimiento: Solicitar una calificación (de 0 a 100) e indicar si el estudiante aprueba, reprueba o tiene un desempeño excelente
 */
import javax.swing.JOptionPane;
public class TipoCalificacion6 {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // ENTRADAS
        int nota = Integer.parseInt(JOptionPane.showInputDialog("Ingrese una nota de 0 a 100"));
        // PROCESOS Y SALIDAS
        if (nota>=0 && nota<=100) {
            if (nota>=90){
                JOptionPane.showMessageDialog(null, "El estudiante tiene un desempeño excelente");
            } else if (nota>=60) {
                JOptionPane.showMessageDialog(null, "El estudiante aprueba");
            } else {
                JOptionPane.showMessageDialog(null, "El estudiante reprueba");
            }
        } else {
            JOptionPane.showMessageDialog(null, "La nota no es valida");
        }
    }
}
