package day16;

import java.util.HashMap;

public class TinyUrl {
	HashMap<Integer, String> map = new HashMap<>();
	int id = 1;

	public String encode(String longUrl) {

		map.put(id, longUrl);

		String shortUrl = "http://tinyurl.com/" + id;

		id++;

		return shortUrl;
	}

	public String decode(String shortUrl) {

		int key = Integer.parseInt(shortUrl.substring(shortUrl.lastIndexOf("/") + 1));

		return map.get(key);
	}

}
