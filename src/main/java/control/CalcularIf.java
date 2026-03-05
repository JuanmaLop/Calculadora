/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package control;

/**
 *
 * // Parte de este codigo fue sacado del proyecto Conversion realizado por la profe Margot
 */
public interface CalcularIf {    
    public float Add(float uno, float dos);
    public float Substract(float uno, float dos);
    public float Multiply(float uno, float dos);
    public float Divide(float uno, float dos);
    public float Module(float uno, float dos);
    public String BigNumber(float uno, float dos);
    public float DenialNum(float uno);
    public float IncreaseNum(float uno);
    public float DecreaseNum(float uno);
    public int OpNot(int uno);
    public int OpAnd(int uno, int dos);
    public int OpOr(int uno, int dos);
    public int OpXor(int uno, int dos);
    public int ShiftL(int uno, int dos);
    public int ShiftR(int uno, int dos);
    public int ShiftRWS(int uno, int dos);
    public boolean OpNotB(boolean uno);
    public boolean OpAndB(boolean uno, boolean dos);
    public boolean OpOrB(boolean uno, boolean dos);
    public boolean OpXorB(boolean uno, boolean dos);
    public boolean AndB(boolean uno, boolean dos);
    public boolean OrB(boolean uno, boolean dos);
    public String SquaredNumbers(int n);
    public String CubedNumbers(int n);
    public int RandomNumber(int n);
}
