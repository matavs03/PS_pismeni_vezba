/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author lazar
 */
public class MatOp {
    private int operand1;
    private int operand2;
    private String operacija;
    private double rez;

    public MatOp() {
    }

    public MatOp(int operand1, int operand2, String operacija, double rez) {
        this.operand1 = operand1;
        this.operand2 = operand2;
        this.operacija = operacija;
        this.rez = rez;
    }

    public int getOperand1() {
        return operand1;
    }

    public void setOperand1(int operand1) {
        this.operand1 = operand1;
    }

    public int getOperand2() {
        return operand2;
    }

    public void setOperand2(int operand2) {
        this.operand2 = operand2;
    }

    public String getOperacija() {
        return operacija;
    }

    public void setOperacija(String operacija) {
        this.operacija = operacija;
    }

    public double getRez() {
        return rez;
    }

    public void setRez(double rez) {
        this.rez = rez;
    }

    @Override
    public String toString() {
        return operand1+" "+operacija+" "+operand2+" = "+rez;
    }
    
    
}
