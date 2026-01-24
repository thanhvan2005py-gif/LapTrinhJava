/**
 * 
 */

import java.util.Scanner;

/**
 * 
 */
public class Lab1_Bai3_TheTich {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        // Nhập cạnh
        System.out.print("Nhap canh cua khoi lap phuong: ");
        double a = sc.nextDouble();

        // Tính thể tích
        double theTich = a * a * a;

        // Xuất kết quả
        System.out.println("The tich cua khoi lap phuong: " + theTich);

        sc.close();
	}

}
