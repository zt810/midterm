import java.util.Scanner;

public class c3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap mot cau: ");
        String cau = sc.nextLine();
        cau = cau.trim();
        String[] tu = cau.split("\\s+");
        String tuDaiNhat = tu[0];

        for (int i = 1; i < tu.length; i++) {
            if (tu[i].length() > tuDaiNhat.length()) {
                tuDaiNhat = tu[i];
            }
        }
        System.out.println(tu.length + " tu");
        System.out.println("Tu dai nhat: \"" + tuDaiNhat + "\"");
        sc.close();
    }
}