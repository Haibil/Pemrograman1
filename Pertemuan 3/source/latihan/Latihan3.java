import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;


public class Latihan2 {
    public static void main(String[] args){
         BufferedReader dataIn = new BufferedReader(new InputStreamReader(System.in));
         int nilai = 0;

         try {
            System.out.println("Masukan Nilai   :");
            nilai = Integer.parseInt(dataIn.readLine());
         } catch (IOException e) {
            System.out.println( "Terjadi Error Saat Input   :");
         }
         System.out.println("Nilai Yang Dimasukkan     " + nilai);
    }

}
