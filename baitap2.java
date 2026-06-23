import java.util.Scanner;

public class baitap2 {

    public static int timLonThuHai(int[] arr) {
        if (arr.length < 2) {
            return Integer.MIN_VALUE;
        }

        int lonNhat = Integer.MIN_VALUE;
        int lonThuHai = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            int x = arr[i];

            if (x > lonNhat) {
                lonThuHai = lonNhat;
                lonNhat = x;
            } else if (x > lonThuHai && x != lonNhat) {
                lonThuHai = x;
            }
        }

        return lonThuHai;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so phan tu cua mang: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Nhap cac phan tu cua mang:");
        for (int i = 0; i < n; i++) {
            System.out.print("arr[" + i + "] = ");
            arr[i] = sc.nextInt();
        }

        int ketQua = timLonThuHai(arr);

        if (ketQua == Integer.MIN_VALUE) {
            System.out.println("Ket qua: Integer.MIN_VALUE");
        } else {
            System.out.println("Gia tri lon thu hai la: " + ketQua);
        }
    }
}