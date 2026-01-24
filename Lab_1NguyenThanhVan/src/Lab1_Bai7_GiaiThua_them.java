/**
 * 
 */

/**
 * 
 */
import java.util.Scanner;
public class Lab1_Bai7_GiaiThua_them {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so nguyen n: ");
        int n = sc.nextInt();

        long giaiThua = 1;

        for (int i = 1; i <= n; i++) {
            giaiThua *= i;
        }

        System.out.println("Giai thua cua " + n + " la: " + giaiThua);

        sc.close();
	}

}
