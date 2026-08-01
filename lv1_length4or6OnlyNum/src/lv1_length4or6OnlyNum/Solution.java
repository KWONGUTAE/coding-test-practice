package lv1_length4or6OnlyNum;

public class Solution {
	
	public boolean solution(String s) {
		if (s.length() != 4 && s.length() != 6) return false;
		
		for (char c : s.toCharArray()) {
			if (!Character.isDigit(c)) return false;
		}
		
		return true;
	}

	public static void main(String[] args) {
		String s = "1234";
		if (s.matches("[0-9]{4}|[0-9]{6}")) System.out.println("true");
		else System.out.println("false");
	}

}
