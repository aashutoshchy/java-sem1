package Tutorial;

import java.util.TreeSet;

public class SetsExample{
	public static void main(String[] args) {
		TreeSet<String> citizenshipIDs = new TreeSet<>();
		
		citizenshipIDs.add("Ashutosh");
		citizenshipIDs.add("Merry");
		citizenshipIDs.add("Harry");
		citizenshipIDs.add("Carry");
		citizenshipIDs.add("Merry");
	
		System.out.print(citizenshipIDs);
	}
}
