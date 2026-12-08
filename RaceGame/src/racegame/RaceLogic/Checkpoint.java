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
    private double Height;

    public Checkpoint(int index, double X, double Y, double Width, double Height) {
        this.index = index;
        this.X = X;
        this.Y = Y;
        this.Width = Width;
        this.Height = Height;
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

    public double getHeight() {
        return Height;
    }
    public boolean intersect(double VX,double VY,double VWidth,double VHeight)
    {
        if(X<VX+VWidth && X+Width>VX && Y<VY+VHeight && Y+Height>VY)
            return true;
        else
            return false;
    };
    
            
          
}
    

