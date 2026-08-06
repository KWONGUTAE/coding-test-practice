package ch7_stringAsc_lv1;

public class StringAsc {
	
	private String toAsc(String input) {		
		return input.chars()
			.boxed()
			.sorted((v1, v2) -> Integer.compare(v2, v1))
			.collect(StringBuffer::new,
					StringBuffer::appendCodePoint,
					StringBuffer::append)
			.toString();
	}

	public static void main(String[] args) {
		String str = "Zbdcefg";
		StringAsc sd = new StringAsc();
		System.out.println(sd.toAsc(str));
	}

}
