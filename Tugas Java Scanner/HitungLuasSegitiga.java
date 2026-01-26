import java.util.Scanner;

public class HitungLuasSegitiga {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int alas;
        int tinggi;
        double luas;
        System.out.print("Alas segitiga: ");
        alas=input.nextInt();
        System.out.print("Tinggi segitiga: ");
        tinggi=input.nextInt();
        luas = 0.5 * alas * tinggi;
        System.out.println("Luas segitiga: " + luas);
    }
}

