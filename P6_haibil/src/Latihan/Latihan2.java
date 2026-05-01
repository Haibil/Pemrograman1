/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Latihan;

import java.util.Scanner;

/**
 *
 * @author catur
 */
public class Latihan2 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukan nilai : ");
        int bilangan = input.nextInt();
        
        if (bilangan >0){
            System.out.println("Bilangan Positif");
        } else if (bilangan <0){
            System.out.println("Bilangan Negatif");                    
        } else {
            System.out.println("Bilangan Nol ");
        }
    }
}
