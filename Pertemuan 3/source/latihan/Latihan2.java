import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Latihan2 {
    public static void main(String[] args) {
        BufferedReader dataIn = new BufferedReader(new InputStreamReader(System.in));
       String nama ="";

       try {
        System.out.print("Masukan nama anda : ");m
        nama =dataIn.readLine();
       } catch (IOException e) {
        System.out.println("Error!");
       }

       System.out.println("Haolo Nama Saya  :" + nama);
    }
}