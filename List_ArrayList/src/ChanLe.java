import java.util.ArrayList;
public class ChanLe {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 ArrayList<Integer> list = new ArrayList<>();
	        list.add(1);
	        list.add(2);
	        list.add(3);
	        list.add(4);

	        int chan = 0, le = 0;

	        for (int x : list) {
	            if (x % 2 == 0) chan++;
	            else le++;
	        }

	        System.out.println("So chan: " + chan);
	        System.out.println("So le: " + le);
	}

}
