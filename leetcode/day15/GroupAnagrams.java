package day15;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagrams {
	public List<List<String>> groupAnagrams(String[] strs) {
		List<List<String>> result = new ArrayList<>();
		Map<String, List<String>> map = new HashMap<>();
		for(String s:strs) {
			char[] chars = s.toCharArray();
			Arrays.sort(chars);	
			String key = new String(chars);
			map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(s);	
		}
		 result.addAll(map.values());
	     return result;
	}

	public static void main(String[] args) {
		GroupAnagrams obj = new GroupAnagrams();
		String[] strs = { "eat", "tea", "tan", "ate", "nat", "bat" };
		List<List<String>> result = obj.groupAnagrams(strs);
		System.out.println(result);
	}

}
