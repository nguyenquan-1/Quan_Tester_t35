import java.util.Scanner;

 public class baitap1  {

    public static String xoaNguyenAm(String s) {
        String ketQua = "";

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c != 'a' && c != 'e' && c != 'i' && c != 'o' && c != 'u'
                    && c != 'A' && c != 'E' && c != 'I' && c != 'O' && c != 'U') {
                ketQua = ketQua + c;
            }
        }

        return ketQua;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chuoi: ");
        String s = sc.nextLine();

        System.out.println("Chuoi sau khi xoa nguyen am: " + xoaNguyenAm(s));
    }
}