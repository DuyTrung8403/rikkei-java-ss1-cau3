

import java.util.Scanner;

public class Bai3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap phan so thu nhat (lan luot tu so va mau so): ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Nhap phan so thu hai (lan luot tu so va mau so): ");
        int c = sc.nextInt();
        int d = sc.nextInt();

        int numerator = a*d + b*c;
        int denominator = b * d;

        System.out.printf("Tong cua 2 phan so la %d/%d\n", numerator, denominator);

    }
}
