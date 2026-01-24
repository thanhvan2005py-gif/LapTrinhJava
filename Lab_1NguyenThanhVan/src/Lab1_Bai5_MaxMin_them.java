/**
 * 
 */

/**
 * 
 */
import java.util.Scanner;
public class Lab1_Bai5_MaxMin_them {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        // Nhập 3 số thực
        System.out.print("Nhap so thu nhat: ");
        double a = sc.nextDouble();

        System.out.print("Nhap so thu hai: ");
        double b = sc.nextDouble();

        System.out.print("Nhap so thu ba: ");
        double c = sc.nextDouble();

        // Tìm max và min
        double max = Math.max(a, Math.max(b, c));
        double min = Math.min(a, Math.min(b, c));

        // Xuất kết quả
        System.out.println("So lon nhat: " + max);
        System.out.println("So nho nhat: " + min);

        sc.close();
    }
	}


