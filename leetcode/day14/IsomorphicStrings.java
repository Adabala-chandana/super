package day14;

import java.util.HashMap;

public class IsomorphicStrings {
	 public boolean isIsomorphic(String s, String t) {
		 HashMap<Character, Character> map = new HashMap<Character, Character>();
		 for(int i=0;i<s.length();i++) {
			 if(map.containsKey(s.charAt(i)))
			 {
				 if(map.get(s.charAt(i))!=t.charAt(i))
				 {
					 return false;
				 }
			 }
			 else if(!map.containsValue(t.charAt(i))) {
				 map.put(s.charAt(i), t.charAt(i));
			 }
			 else {
				 return false;
			 }
		 }
		 
		return true;
	        
	    }
	 public static void main(String[] args) {

	        IsomorphicStrings obj = new IsomorphicStrings();

	        String s = "badc";
	        String t = "baba";

	        boolean result = obj.isIsomorphic(s, t);

	        System.out.println("Are strings isomorphic? " + result);
	    }

}
