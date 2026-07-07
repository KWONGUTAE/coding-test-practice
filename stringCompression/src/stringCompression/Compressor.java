package stringCompression;
import java.util.ArrayList;
import java.util.List;

public class Compressor {
	
	private static int compress(String input, int length) {
		String last = "";
		int count = 0;
		
		StringBuilder builder = new StringBuilder();
		List<String> tokens = split(input, length);
		
		for (String token : tokens) {
			if (token.equals(last)) {
				count++;
			} else {
				if (count > 1) {
					builder.append(count);
				}
				builder.append(last);
				last = token;
				count = 1;
			}
		}
		if (count > 1) builder.append(count);
		builder.append(last);
		return builder.toString().length();
	}
	
	private static List<String> split(String input, int length) {
		List<String> tokens = new ArrayList<String>();
		
		int startIndex = 0;
		int endIndex = 0;
		int strLength = input.length();
		for (; startIndex < strLength; startIndex += length) {
			endIndex = startIndex + length;
			if (endIndex > strLength) {
				endIndex = strLength;
			}
			tokens.add(input.substring(startIndex, endIndex));
		}
		return tokens;
	}

	public static void main(String[] args) {
		String input = "ababcdcdababcdcd";
		
		int min = Integer.MAX_VALUE;
		for (int length = 1; length <= input.length(); length++) {
			int result = compress(input, length);
			
			if (result < min) {
				min = result;
			}
		}
		
		System.out.println(min);
	}
}
