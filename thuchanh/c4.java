import java.util.Scanner;

public class c4 {
    public static int ucln(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap tu so a: ");
        int a = sc.nextInt();
        System.out.print("Nhap mau so b: ");
        int b = sc.nextInt();

        if (b == 0) {
            System.out.println("Mau so khong la 0 duoc ");
            return;
        }

        if (b < 0) {
            a = -a;
            b = -b;
        }

        int ucln = ucln(a, b);
        a = a / ucln;
        b = b / ucln;

        System.out.println("Phan so toi gian: " + a + "/" + b);
        sc.close();
    }
}