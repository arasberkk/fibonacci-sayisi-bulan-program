import java.util.Scanner;

public class fibonacci_sayisi {
    public static void main(String[] args) {
        // Kullanıcıdan giriş almak için Scanner sınıfını kullanıyoruz
        Scanner input = new Scanner(System.in);

        System.out.print("Fibonacci serisinin eleman sayısını giriniz: ");
        int n = input.nextInt();

        // Başlangıç değerlerimizi tanımlıyoruz
        int n1 = 0, n2 = 1;

        System.out.print(n + " Elemanlı Fibonacci Serisi: ");

        for (int i = 1; i <= n; i++) {
            System.out.println(n1 + " ");

            // Bir sonraki sayıyı hesapla (Önceki iki sayının toplamı)
            int toplam = n1 + n2;

            // Değerleri bir adım kaydır
            n1 = n2;
            n2 = toplam;
        }
    }
}
