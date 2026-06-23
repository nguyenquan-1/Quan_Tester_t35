import java.util.Scanner;

public class baitap3 {

    public static int tinhTongSoChan(int n) {
        int tong = 0;

        for (int i = 0; i <= n; i++) {
            if (i % 2 == 0) {
                tong = tong + i;
            }
        }

        return tong;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap n: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Vui long nhap so nguyen duong!");
        } else {
            int ketQua = tinhTongSoChan(n);
            System.out.println("Tong cac so chan tu 0 den " + n + " la: " + ketQua);
        }
    }
}