package day16;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class ReOrgniseString {
	public String reorganizeString(String s) {
		Map<Character, Integer> map = new HashMap<>();

		StringBuilder result = new StringBuilder();
		for (int i = 0; i < s.length(); i++) {
			map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
		}
		PriorityQueue<Character> prorityQueue = new PriorityQueue<>(
			    (x, y) -> Integer.compare(map.get(y), map.get(x))
			);
		prorityQueue.addAll(map.keySet());
			Character previous = null;

		    while (!prorityQueue.isEmpty()) {

		        char present = prorityQueue.poll();

		        result.append(present);

		        map.put(present, map.get(present) - 1);

		        if (previous != null && map.get(previous) > 0) {
		        	prorityQueue.offer(previous);
		        }

		        if (map.get(present) > 0) {
		            previous = present;
		        } else {
		            previous = null;
		        }
		    }

		    return result.length() == s.length()
		            ? result.toString()
		            : "";
	}

	public static void main(String[] args) {
		ReOrgniseString sol = new ReOrgniseString();
		String s = "aaaabcd";
		System.out.println(sol.reorganizeString(s));
	}

}
