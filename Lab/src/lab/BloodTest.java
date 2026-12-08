/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab;

/**
 *
 * @author DELL
 */
public class BloodTest extends MedicalTest{
    int numofsamples;

    public BloodTest(int numofsamples, String TestId, String PatientName, int Cost) {
        super(TestId, PatientName, Cost);
        this.numofsamples = numofsamples;
    }
    
    public void PerformTest()
    {
        System.out.println("Collecting"+numofsamples);
    }
    
}
