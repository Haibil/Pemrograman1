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
public class Latihan1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukan angka  :");
        int angka = input.nextInt();
        
        if (angka %2 == 0){
            System.out.println(angka + "  Adalah Angka Genap");
    } else {
            System.out.println(angka + "  Adalah Angka Ganjil");
        }
    }
}
