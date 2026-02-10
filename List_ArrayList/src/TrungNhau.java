import java.util.ArrayList;
public class TrungNhau {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 ArrayList<Integer> list = new ArrayList<>();
	        list.add(1);
	        list.add(2);
	        list.add(2);
	        list.add(3);
	        list.add(1);

	        ArrayList<Integer> ketQua = new ArrayList<>();

	        for (int x : list) {
	            if (!ketQua.contains(x)) {
	                ketQua.add(x);
	            }
	        }

	        System.out.println(ketQua);
	}

}
