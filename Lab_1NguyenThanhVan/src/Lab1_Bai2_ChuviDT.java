/**
 * 
 */

import java.util.Scanner;

/**
 * 
 */
public class Lab1_Bai2_ChuviDT {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        // Nhập 2 cạnh
        System.out.print("Nhap canh a: ");
        double a = sc.nextDouble();

        System.out.print("Nhap canh b: ");
        double b = sc.nextDouble();

        // Tính chu vi và diện tích
        double chuVi = 2 * (a + b);
        double dienTich = a * b;

        // Tìm cạnh nhỏ
        double canhNho = Math.min(a, b);

        // Xuất kết quả
        System.out.println("\n--- KET QUA ---");
        System.out.println("Chu vi: " + chuVi);
        System.out.println("Dien tich: " + dienTich);
        System.out.println("Canh nho: " + canhNho);

        sc.close();
	}

}
