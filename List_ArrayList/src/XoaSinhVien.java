import java.util.ArrayList;
public class XoaSinhVien {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 ArrayList<String> sinhVien = new ArrayList<>();

	        sinhVien.add("An");
	        sinhVien.add("Binh");
	        sinhVien.add("Chi");

	        sinhVien.remove("Binh");

	        for (String sv : sinhVien) {
	            System.out.println(sv);
	        }
	}

}
