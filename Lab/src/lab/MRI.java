/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab;

/**
 *
 * @author DELL
 */
public class MRI extends MedicalTest{
    int Scanduration;

    public MRI(int Scanduration, String TestId, String PatientName, int Cost) {
        super(TestId, PatientName, Cost);
        this.Scanduration = Scanduration;
    }
    public void PerformTest()
    {
        System.out.println("Scan Will Take : "+Scanduration);
    }
}
