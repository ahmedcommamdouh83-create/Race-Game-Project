/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab;

/**
 *
 * @author DELL
 */
public class Lab {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        MedicalTest[] M= {
          new BloodTest (675,"8764172","Ali",890),
          new X_ray("gkhfhg","kjghfhgf","jfhgf",96857),
          new MRI(765786,"kdhgj","ljkghsd",897654)      
        };
        for(int i=0;i<M.length;i++)
        {
            M[i].display();
            M[i].PerformTest();
        }
    }
    
}
