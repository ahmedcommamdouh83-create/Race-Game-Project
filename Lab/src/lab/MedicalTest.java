/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab;

/**
 *
 * @author DELL
 */
public abstract class MedicalTest {
    String TestId;
    String PatientName;
    int Cost;

    public MedicalTest(String TestId, String PatientName, int Cost) {
        this.TestId = TestId;
        this.PatientName = PatientName;
        this.Cost = Cost;
    }

    public void display() {
        System.out.println("MedicalTest{" + "TestId=" + TestId + ", PatientName=" + PatientName + ", Cost=" + Cost + '}');
    }
    public abstract void PerformTest();
}
