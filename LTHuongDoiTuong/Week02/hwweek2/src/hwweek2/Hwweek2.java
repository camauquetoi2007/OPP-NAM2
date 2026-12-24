package hwweek2;

import java.util.Scanner;

public class Hwweek2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhập tháng và năm từ bàn phím
        System.out.print("Nhap thang (1-12): ");
        int thang = sc.nextInt();

        System.out.print("Nhap nam: ");
        int nam = sc.nextInt();

        // 1. Kiểm tra năm nhuận
        boolean laNamNhuan = (nam % 400 == 0) || (nam % 4 == 0 && nam % 100 != 0);
        if (laNamNhuan) {
            System.out.println(nam + " la nam nhuan.");
        } else {
            System.out.println(nam + " khong phai la nam nhuan.");
        }

        // 2. Dùng switch-case in số ngày của tháng
        switch (thang) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.printf("Thang %d nam %d co 31 ngay.\n", thang, nam);
                break;

            case 4:
            case 6:
            case 9:
            case 11:
                System.out.printf("Thang %d nam %d co 30 ngay.\n", thang, nam);
                break;

            case 2:
                if (laNamNhuan) {
                    System.out.printf("Thang 2 nam %d co 29 ngay.\n", nam);
                } else {
                    System.out.printf("Thang 2 nam %d co 28 ngay.\n", nam);
                }
                break;

            default:
                System.out.println("Thang khong hop le! Vui long nhap tu 1 den 12.");
        }

        sc.close();
    }
}
