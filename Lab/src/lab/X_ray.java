/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab;

/**
 *
 * @author DELL
 */
public class X_ray extends MedicalTest{
    String BodyPart;

    public X_ray(String BodyPart, String TestId, String PatientName, int Cost) {
        super(TestId, PatientName, Cost);
        this.BodyPart = BodyPart;
    }
    public void PerformTest(){
        System.out.println("Scanning"+BodyPart);
    }
}
