import java.util.Scanner;

public class baitap3 {

    public static String removeDuplicate(String s) {
        String result = "";

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (result.indexOf(c) == -1) {
                result += c;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chuoi: ");
        String s = sc.nextLine();

        System.out.println(removeDuplicate(s));

        sc.close();
    }
}
