import java.util.Scanner;

public class ukl_2a {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Program Menghitung Faktorial");
        System.out.println("Masukan Bilangan bulat Positif :");
        int angka = input.nextInt();

        // Mengecek apakah bilangan benar (positif)
        if (angka < 0){
            System.out.println("Bilangan harus Positif!!");
        } else {
            long faktorial = 1;

            // Perulangan untuk menghitung faktorial
        for (int a = 1; a<= angka; a++) {
            faktorial *= a;
        }
            
        // Menampilkan hasil
        System.out.println("\n=== Hasil Perhitungan ===");
        System.out.println("Bilangan : " + angka);
        System.out.println("Faktorial: " + faktorial);

        }

        input.close();
    }}
    

