/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * Parte de esta clase fue sacada del ejericicio hecho por la profe Margot
 */
public class Calcular implements control.CalcularIf {

    private float firstValueF;

    private float secondValueF;

    private int thirdValueI;

    private int fourthValueI;

    private boolean fifthValueB;

    private boolean sixthValueB;

    private float resultF;

    private int resultI;

    private boolean resultB;

    private String resultS;

    public Calcular() {

    }

    public Calcular(float firstValueF, float secondValueF) {

        this.firstValueF = firstValueF;

        this.secondValueF = secondValueF;

        this.resultF = 0.0f;

    }

    public Calcular(int thirdValueF, int fourthValueI) {

        this.thirdValueI = thirdValueF;

        this.fourthValueI = fourthValueI;

        this.resultI = 0;

    }

    public Calcular(int thirdValueF) {

        this.thirdValueI = thirdValueF;

    }

    public Calcular(boolean fifthValueB, boolean sixthValueB) {
        this.fifthValueB = fifthValueB;
        this.sixthValueB = sixthValueB;
    }

    @Override
    public float Add(float one, float two) {

        resultF = Float.parseFloat("" + (one + two));

        return resultF;

    }

    @Override

    public float Substract(float one, float two) {

        resultF = Float.parseFloat("" + (one - two));

        return resultF;

    }

    @Override

    public float Multiply(float one, float two) {

        resultF = Float.parseFloat("" + (one * two));

        return resultF;

    }

    @Override

    public float Divide(float one, float two) {

        System.out.println(two);

        if (validateDivide(two)) {

            resultF = (one / two);

        }

        return resultF;

    }

    @Override

    public float Module(float one, float two) {

        resultF = Float.parseFloat("" + (one % two));

        return resultF;

    }

    @Override

    public String BigNumber(float one, float two) {
        if (one > two) {
            resultS = " es mayor que ";
        } else if (one < two) {
            resultS = " es menor que ";
        } else if (one == two) {
            resultS = " es igual que ";
        }
        return resultS;
    }

    @Override

    public float DenialNum(float one) {
        resultF = Float.parseFloat("" + (one * -1));

        return resultF;
    }

    @Override

    public float IncreaseNum(float one) {
        one = one + 1;
        resultF = Float.parseFloat("" + one);

        return resultF;
    }

    @Override

    public float DecreaseNum(float one) {
        one = one - 1;
        resultF = Float.parseFloat("" + one);

        return resultF;
    }

    @Override

    public int OpNot(int one) {
        resultI = ~one;

        return resultI;
    }

    @Override

    public int OpAnd(int one, int two) {
        resultI = one & two;

        return resultI;
    }

    @Override

    public int OpOr(int one, int two) {
        resultI = one | two;

        return resultI;
    }

    @Override

    public int OpXor(int one, int two) {
        resultI = one ^ two;

        return resultI;
    }

    @Override

    public int ShiftL(int one, int two) {
        resultI = one << two;

        return resultI;
    }

    @Override

    public int ShiftR(int one, int two) {
        resultI = one >> two;

        return resultI;
    }

    @Override

    public int ShiftRWS(int one, int two) {
        resultI = one >>> two;

        return resultI;
    }

    @Override
    public boolean OpNotB(boolean one) {
        resultB = !one;

        return resultB;
    }

    @Override

    public boolean OpAndB(boolean one, boolean two) {
        resultB = one & two;

        return resultB;
    }

    @Override

    public boolean OpOrB(boolean one, boolean two) {
        resultB = one | two;

        return resultB;
    }

    @Override

    public boolean OpXorB(boolean one, boolean two) {
        resultB = one ^ two;

        return resultB;
    }

    @Override

    public boolean AndB(boolean one, boolean two) {
        resultB = one && two;

        return resultB;
    }

    @Override

    public boolean OrB(boolean one, boolean two) {
        resultB = one || two;

        return resultB;
    }

    @Override

    public int RandomNumber(int n) {
        int num = (int) (Math.random() * n) + 1;

        return num;
    }

    @Override

    public String SquaredNumbers(int n) {
        int impar = 1;
        int total = 0;
        String suma = "1";
        String resultado = "";
        for (int i = 1; i <= n; i++) {
            if (i > 1) {
                suma = suma + " + " + impar;
            }
            total += impar;
            resultado += suma + " = " + total + "\n";
            impar += 2;
        }
        return resultado;
    }

    @Override

    public String CubedNumbers(int n) {
        int impar = 1;
        int total;
        String suma = "";
        String resultado = "";
        for (int i = 1; i <= n; i++) {
            total = 0;
            suma = suma + i + "^3 = " + impar;
            for (int j = 1; j <= i; j++) {
                if (j > 1) {
                    suma = suma + " + " + impar;
                }
                total += impar;
                impar += 2;
            }
            resultado += suma + " = " + total + "\n";
            suma = "";
        }
        return resultado;
    }

    public float getFirstValueF() {

        return firstValueF;

    }

    public void setFirstValueF(float firstValueF) {

        this.firstValueF = firstValueF;

    }

    public float getSecondValueF() {

        return secondValueF;

    }

    public void setSecondValueF(float secondValueF) {

        this.secondValueF = secondValueF;

    }

    public float getResultF() {

        return resultF;

    }

    @Override

    public int hashCode() {

        int hash = 7;

        hash = 19 * hash + Float.floatToIntBits(this.firstValueF);

        hash = 19 * hash + Float.floatToIntBits(this.secondValueF);

        hash = 19 * hash + Float.floatToIntBits(this.resultF);

        return hash;

    }

    @Override

    public boolean equals(Object obj) {

        if (obj == null) {

            return false;

        }

        if (getClass() != obj.getClass()) {

            return false;

        }

        final Calcular other = (Calcular) obj;

        if (Float.floatToIntBits(this.firstValueF) != Float.floatToIntBits(other.firstValueF)) {

            return false;

        }

        if (Float.floatToIntBits(this.secondValueF) != Float.floatToIntBits(other.secondValueF)) {

            return false;

        }

        if (Float.floatToIntBits(this.resultF) != Float.floatToIntBits(other.resultF)) {

            return false;

        }

        return true;

    }

    @Override

    public String toString() {

        return " " + getResultF();

    }

    public boolean validateDivide(float secNum) {

        boolean notZero = false;

        System.out.println("Dentro :" + this.getSecondValueF());

        if (this.getSecondValueF() == secNum && secNum != 0) {

            notZero = true;

        }

        return notZero;

    }
}
