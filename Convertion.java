/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package vu.convertion;
import java.util.Scanner;
/**
 *
 * @author HP
 */
public class Convertion {

    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        System.out.println("Enter a hexadecimal digit (0-9,A-F)");
        String hexDigit = scanner.next().toUpperCase();
        try{
            int decimalValue = convertHexToDecimal(hexDigit);
            System.out.println("The decimal value of" +hexDigit+"is:"+decimalValue);
        }catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        
        scanner.close();
    }
    
    public static int convertHexToDecimal(String hex){
        try{
            return Integer.parseInt(hex, 16);
        }catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid hexadecimal digit:" + hex);
        }
    }
}
