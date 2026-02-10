import java.util.ArrayList;
import java.util.Collections;
public class TangDan {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 ArrayList<String> names = new ArrayList<>();
	        names.add("Chi");
	        names.add("An");
	        names.add("Binh");

	        Collections.sort(names);

	        for (String n : names) {
	            System.out.println(n);
	        }
	}

}
