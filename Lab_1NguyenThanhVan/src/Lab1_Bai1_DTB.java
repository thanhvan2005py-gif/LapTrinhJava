/**
 * 
 */

import java.util.Scanner;

/**
 * 
 */
public class Lab1_Bai1_DTB {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        // Nhập họ tên
	        System.out.print("Nhap ho va ten sinh vien: ");
	        String hoTen = sc.nextLine();

	        // Nhập điểm trung bình
	        System.out.print("Nhap diem trung binh: ");
	        double diemTB = sc.nextDouble();

	        // Xuất ra màn hình
	        System.out.println("\n--- THONG TIN SINH VIEN ---");
	        System.out.println("Ho va ten: " + hoTen);
	        System.out.println("Diem trung binh: " + diemTB);

	        sc.close();
	}

}
