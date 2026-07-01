package weirdCharMaker_Lv1;

public class CharMaker {

	public static void main(String[] args) {
		String input = "try hello world";
		StringBuilder builder = new StringBuilder();
		boolean toUpper = true;
		
		for(char c : input.toCharArray()) {
			if (Character.isAlphabetic(c)) {
				if (toUpper) builder.append(Character.toUpperCase(c));
				else builder.append(Character.toLowerCase(c));
				toUpper = !toUpper;
			} else {
				builder.append(c);
				toUpper = true;
			}
		}

		System.out.println(builder.toString());
	}

}
