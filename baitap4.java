import java.util.Scanner;

public class baitap4 {

    public static int demSoTu(String s) {
        int dem = 0;
        boolean dangTrongTu = false;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c != ' ') {
                if (dangTrongTu == false) {
                    dem++;
                    dangTrongTu = true;
                }
            } else {
                dangTrongTu = false;
            }
        }

        return dem;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chuoi: ");
        String s = sc.nextLine();

        int ketQua = demSoTu(s);

        System.out.println("So tu trong chuoi la: " + ketQua);
    }
}
