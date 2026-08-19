import java.util.Scanner;

public class c6 {
    public static void nhiPhan(int n) {
        if (n > 1) {
            nhiPhan(n / 2);
        }
        System.out.print(n % 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap n: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("n phai la so nguyen duong chu not am");
        } else {
            nhiPhan(n);
        }
        sc.close();
    }
}