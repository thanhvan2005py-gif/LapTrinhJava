import java.util.ArrayList;
public class MaxMin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(2);
        list.add(9);
        list.add(1);

        int max = list.get(0);
        int min = list.get(0);

        for (int x : list) {
            if (x > max) max = x;
            if (x < min) min = x;
        }

        System.out.println("Max = " + max);
        System.out.println("Min = " + min);
	}

}
