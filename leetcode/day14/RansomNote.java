package day14;

import java.util.HashMap;

public class RansomNote {
	public boolean canConstruct(String ransomNote, String magazine) {
		HashMap<Character, Integer> map = new HashMap<Character, Integer>();
		for (int i = 0; i < magazine.length(); i++) {
			map.put(magazine.charAt(i), map.getOrDefault(magazine.charAt(i), 0) + 1);
		}
		for (int j = 0; j < ransomNote.length(); j++) {
			if (map.getOrDefault(ransomNote.charAt(j),0) == 0) {
				return false;
			} else {
				map.put(ransomNote.charAt(j), map.get(ransomNote.charAt(j)) - 1);
			}
		}

		return true;

	}
}
