/**
 * 
 */

import java.util.Scanner;

/**
 * 
 */
public class Lab1_Bai4_Delta {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        // Nhập các hệ số
        System.out.print("Nhap a: ");
        double a = sc.nextDouble();

        System.out.print("Nhap b: ");
        double b = sc.nextDouble();

        System.out.print("Nhap c: ");
        double c = sc.nextDouble();

        // Tính delta
        double delta = b * b - 4 * a * c;

        System.out.println("Delta = " + delta);

        // Xuất căn delta (nếu có)
        if (delta >= 0) {
            double canDelta = Math.sqrt(delta);
            System.out.println("Can delta = " + canDelta);
        } else {
            System.out.println("Delta am, khong co can delta trong tap so thuc");
        }

        sc.close();
	}

}
