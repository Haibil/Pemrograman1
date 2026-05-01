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
    public static void main(String[]args){
        try (Scanner input = new Scanner(System.in)) {
            float kehadiran, totalPertemuan, tugas, uts, uas;
            float nilai_akhir;
            char grade;
            
            System.out.println("Input Pertemuan:");
            totalPertemuan = input.nextFloat();
            
            System.out.print("Input Kehadiran : ");
            kehadiran = input.nextFloat();
            
            System.out.print("Input Nilai Tugas : ");
            tugas = input.nextFloat();
            
            System.out.print("Input Nilai UTS : ");
            uts = input.nextFloat();
            
            System.out.print("Input Nilai UAS : ");
            uas = input.nextFloat();
            
            float Poin_kehadiran = (kehadiran / totalPertemuan) * 10;
            float Poin_tugas = (tugas * 20) / 100;
            float Poin_uts = (uts * 30) / 100;
            float Poin_uas = (uas * 40) / 100;
            
            nilai_akhir = Poin_kehadiran + Poin_tugas + Poin_uts + Poin_uas;
            
              float presensi = kehadiran * 100 / 21;
              
            if (presensi <75){
                grade = 'E';
            } else if(nilai_akhir >=80){
                grade = 'A';
            } else if (nilai_akhir >=70){
                grade = 'B';
            } else if (nilai_akhir >=60){
                grade = 'C';
            } else if (nilai_akhir >=55){
                grade = 'D';
            } else {
                grade = 'E';
            }  
            System.out.println( "Grade : " + grade);
            if (presensi>=75 && nilai_akhir >=55){
                System.out.print("Lulus");
            }else {
                System.out.print("Tidak Lulus");
            }}
    }
}
