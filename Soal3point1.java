package OneDay;
import java.util.Scanner;
public class Soal3point1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan Jumlah Siswa : ");
        int jumlah = input.nextInt();
        int temp = 0;
         

        for (int i = 1; i <= jumlah ; i++) {
            System.out.println("Masukkan nilai ke-" + i + ": ");
            int nilai = input.nextInt();
            temp += nilai;
        }
        System.out.println("Rata-rata nilai: " + (temp / jumlah));
    }
}
