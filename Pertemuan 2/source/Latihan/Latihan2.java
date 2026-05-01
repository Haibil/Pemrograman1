import java.util.Scanner;

public class Latihan2 {

    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        String nama;
        int usia;
        System.out.println("input Nama  :");
        nama = input.nextLine();
        System.out.println("Input Usia  :");
        usia = input.nextInt();

        
        System.out.println("Nama    : " + nama);
        System.out.println("Usia    : " + usia);
    }
}