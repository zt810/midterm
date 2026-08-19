import java.util.Scanner;

public class c5 {
    public static int finding(int[] a, int l, int r, int x) {
        if (l > r) return -1;
        int m=(r+l)/2;

        if(a[m] == x) return m;
        if(x > a[m]) return finding(a, m + 1, r, x);
        return finding(a, l, m - 1, x); 
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so phan tu n: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Nhap mang tang dan:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("x: ");
        int x = sc.nextInt();

        int viTri = finding(a, 0, n, x);

        if (viTri != -1) {
            // +1 vì đề yêu cầu vị trí tính từ 1
            System.out.println("Vi tri " + (viTri + 1));
        } else {
            System.out.println("Khong tim thay");
        }

        sc.close();
    }
}