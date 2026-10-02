package pccp_geneLaw_lv2;

public class GeneLaw {
	
	private String getGene(int n, int p) {
		if (n == 1) return "Rr";
		
		int parentNum = (p - 1) / 4 + 1;
		String parentGene = getGene(n - 1, parentNum);
		
		if (parentGene.equals("RR")) return "RR";
		if (parentGene.equals("rr")) return "rr";
		
		int remain = (p - 1) % 4;
		if (remain == 0) return "RR";
		else if (remain == 3) return "rr";
		else return "Rr";
	}
	
	private String[] solution(int[][] queries) {
		String[] result = new String[queries.length];
		int i = 0;
		for (int[] query : queries) {
			result[i] = getGene(query[0], query[1]);
			i++;
		}
		
		return result;
	}

	public static void main(String[] args) {
		GeneLaw gn = new GeneLaw();
		int[][] queries = new int[][] {{4, 26}};
		String[] result = gn.solution(queries);
		
		for(String r : result) {
			System.out.printf("%s, ", r);
		}
	}

}
