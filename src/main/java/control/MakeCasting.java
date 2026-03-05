/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

/**
 *
 * 
 * Clase tomada de la profec Margot
 */
public class MakeCasting {
    public static boolean isAnInteger(String number) {
        int aux1 = Integer.parseInt(number);
        float aux2 = Float.parseFloat(number);
        return aux2 - aux1 == 0;
    }
    
    public static boolean isAnInteger(float number){
        int aux1 = (int) number;
        return number - aux1 == 0;
    }
    
     public static boolean isAnBoolean(String bool){
        return bool.equals("true") || bool.equals("false");
    }
    
    public static int castToInteger(float number) {
        int aux1 = (int) number;
        return aux1;
    }
}
