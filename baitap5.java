import java.util.Scanner;

public class baitap5 {

    public static String layChuCaiDau(String s) {
        String ketQua = "";
        boolean dangBatDauTu = true;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c != ' ') {
                if (dangBatDauTu == true) {
                    if (ketQua.length() == 0) {
                        ketQua = ketQua + c;
                    } else {
                        ketQua = ketQua + " " + c;
                    }

                    dangBatDauTu = false;
                }
            } else {
                dangBatDauTu = true;
            }
        }

        return ketQua;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chuoi: ");
        String s = sc.nextLine();

        String ketQua = layChuCaiDau(s);

        System.out.println("Cac chu cai dau la: " + ketQua);
    }
}
    

