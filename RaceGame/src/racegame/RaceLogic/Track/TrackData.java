/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package racegame.RaceLogic.Track;

/**
 *
 * @author Ahmed Mamdouh
 */
public class TrackData {
    public double Width=1000;
    public double Height=700;
public record Rect(double x, double y, double w, double h) {
    public boolean contains(double px, double py) {
        return px >= x && px <= x + w
            && py >= y && py <= y + h;
    }

    public boolean intersects(double bx, double by,
                               double bw, double bh) {
        return bx < x + w && bx + bw > x
            && by < y + h && by + bh > y;
    }

    public double centerX() { return x + w / 2; }
    public double centerY() { return y + h / 2; }
}
public record Sample(double x, double y,
                     double width, double angle) {}

public record StartPosition(double x, double y,
                            double heading) {}

public record Checkpoint(String name, Rect area) {}
public enum ObjectKind {
    CONE, BARREL, ROCK, BOOST, OIL
}
public record ObjectSpec(
    ObjectKind kind,
    Rect area,
    double heading
) {}
public record Decoration(
    double x,
    double y,
    double r,
    int variant
) {}
public record Fence(
    int from,
    int to,
    double offset
) {}
private static final double[][] WAYPOINTS = {
        { 330, 615, 110 },  //  0 main straight
        { 520, 615, 110 },  //  1 main straight
        { 680, 608, 105 },  //  2 sweeper
        { 800, 575, 95 },  //  3 sweeper
        { 850, 500, 90 },  //  4 S-bend
        { 800, 435, 82 },  //  5 S-bend
        { 790, 365, 82 },  //  6 S-bend
        { 860, 300, 90 },  //  7 climb
        { 900, 210, 95 },  //  8 climb
        { 870, 115, 95 },  //  9 top-right hairpin
        { 780, 72, 95 },  // 10 top-right hairpin
        { 690, 108, 90 },  // 11 hairpin exit
        { 620, 158, 80 },  // 12 bridge
        { 540, 168, 78 },  // 13 bridge
        { 460, 148, 85 },  // 14 top straight
        { 380, 108, 95 },  // 15 top straight
        { 280, 80, 100 },  // 16 top-left bend
        { 170, 98, 100 },  // 17 top-left bend
        { 108, 178, 95 },  // 18 left descent
        { 148, 268, 88 },  // 19 left descent
        { 250, 294, 82 },  // 20 infield hairpin
        { 322, 328, 80 },  // 21 infield hairpin
        { 330, 402, 80 },  // 22 infield hairpin
        { 256, 440, 82 },  // 23 hairpin exit
        { 150, 452, 88 },  // 24 tunnel
        { 95, 520, 84 },  // 25 tunnel
        { 108, 592, 84 },  // 26 tunnel exit
        { 190, 622, 100 },  // 27 main straight
    };

    }    

