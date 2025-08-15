/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pythagoras;

/**
 *
 * @author 344_13
 */
public class Calculate {

    private double a, b, c;

    public Calculate() {
        this.a = 0.0;
        this.b = 0.0;
        this.c = 0.0;
    }

    public double getC() {
        return this.c;
    }

    public double getA() {
        return this.a;
    }

    public double getB() {
        return this.b;
    }

    public void setA(double a) {
        this.a = a;
    }

    public void setB(double b) {
        this.b = b;
    }

    public void calArea(double a, double b) {
        
        double x = Math.pow(2, a) + Math.pow(b, 2);
        this.c = Math.sqrt(x);
    }

}