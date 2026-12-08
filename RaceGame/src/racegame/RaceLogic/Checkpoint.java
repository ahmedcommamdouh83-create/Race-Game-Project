/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package racegame.RaceLogic;

/**
 *
 * @author Ahmed Mamdouh
 */
public class Checkpoint {
    private int index;
    private double X;
    private double Y;
    private double Width;
    private double Heigth;

    public Checkpoint(int index, double X, double Y, double Width, double Heigth) {
        this.index = index;
        this.X = X;
        this.Y = Y;
        this.Width = Width;
        this.Heigth = Heigth;
    }

    public int getIndex() {
        return index;
    }

    public double getX() {
        return X;
    }

    public double getY() {
        return Y;
    }

    public double getWidth() {
        return Width;
    }

    public double getHeigth() {
        return Heigth;
    }
    public boolean intersect(double VX,double VY,double VWidth,double VHeigth)
    {
        if(X<VX+VWidth && X+Width>VX && Y<VY+VWidth && Y+Width>VY)
            return true;
        else
            return false;
            
            
          
    }
    
}
