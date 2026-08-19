import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class c1 {
    public static int[] nhapMang(Scanner sc) {
        System.out.print("Nhap so luong mon do da ban: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Nhap danh sach ma cua cac mon:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        return a;
    }

    public static void monBanChayNhat(int[] a) {
        HashMap<Integer, Integer> tanSuat = new HashMap<>();

        // Đếm tần suất
        for (int x : a) {
            tanSuat.put(x, tanSuat.getOrDefault(x, 0) + 1);
        }

        int max = 0;

        for (int soLan : tanSuat.values()) {
            if (soLan > max) {
                max = soLan;
            }
        }

        System.out.print("Mon ban chay nhat: ");

        for (Map.Entry<Integer, Integer> entry : tanSuat.entrySet()) {
            if (entry.getValue() == max) {
                System.out.print(entry.getKey() + " ");
            }
        }

        System.out.println("(" + max + " lan)");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] a = nhapMang(sc);

        monBanChayNhat(a);

        sc.close();
    }
}