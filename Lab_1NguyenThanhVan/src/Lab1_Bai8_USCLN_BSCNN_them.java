/**
 * 
 */

/**
 * 
 */
import java.util.Scanner;
public class Lab1_Bai8_USCLN_BSCNN_them {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Nhap a: ");
	        int a = sc.nextInt();

	        System.out.print("Nhap b: ");
	        int b = sc.nextInt();

	        int x = Math.abs(a);
	        int y = Math.abs(b);

	        // Tính USCLN bằng thuật toán Euclid
	        while (y != 0) {
	            int r = x % y;
	            x = y;
	            y = r;
	        }

	        int uscln = x;
	        int bscnn = Math.abs(a * b) / uscln;

	        System.out.println("USCLN = " + uscln);
	        System.out.println("BSCNN = " + bscnn);

	        sc.close();
	}

}
