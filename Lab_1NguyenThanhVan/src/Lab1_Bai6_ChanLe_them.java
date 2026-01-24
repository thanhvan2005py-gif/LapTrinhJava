/**
 * 
 */

/**
 * 
 */
import java.util.Scanner;
public class Lab1_Bai6_ChanLe_them {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        // Nhập số nguyên
        System.out.print("Nhap so nguyen n: ");
        int n = sc.nextInt();

        // Kiểm tra chẵn lẻ
        if (n % 2 == 0) {
            System.out.println(n + " la so chan");
        } else {
            System.out.println(n + " la so le");
        }

        sc.close();
	}

}
