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
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        float kehadiran,nilai_akhir;
        char grade;
        
        final int TOTAL_PERTEMUAN = 21;
        
        System.out.print("Input Kehadiran :");
        kehadiran = input.nextFloat();
        
        System.out.print("Input Nilai Akhir :");
        nilai_akhir = input.nextFloat();
        
        if (nilai_akhir >= 80){
            grade = 'A';
        } else if (nilai_akhir >=70){
            grade = 'B';
        } else if (nilai_akhir >=60){
            grade = 'C';
        } else if (nilai_akhir >=55){
            grade = 'D';
        } else {
            grade='E';
        }
        
        float presentasi_kehadiran = kehadiran * 100 /TOTAL_PERTEMUAN;
        if (presentasi_kehadiran < 75) {
            if (nilai_akhir >= 55) {
                nilai_akhir = 55;
                grade = 'D';
            } else {
                grade ='E';
            }
            System.out.println("Nilai : " + nilai_akhir + "Dengan grade " + grade);
            System.out.println("Tidak Lulus");
    } else {
            System.out.println("Nilai :" + nilai_akhir +"Dengan grade " +grade);
        }
        input.close();
    }
    
}
