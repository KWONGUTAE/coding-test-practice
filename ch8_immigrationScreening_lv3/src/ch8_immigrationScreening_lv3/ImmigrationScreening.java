package ch8_immigrationScreening_lv3;

public class ImmigrationScreening {
	
	private long getMin(long n, long[] times) {
	    long max = 0;
	    for (long t : times) max = Math.max(t, max);
	    
	    System.out.println(max);
	    
	    long start = 1;
	    long end = n * max;
	    long answer = end;
	    while(start < end) {
	    	long mid = (start + end) / 2;
	    	System.out.println(mid);

	    	
	    	long sum = 0;
	    	for (long t : times) sum += mid / t;
	    	
	    	if (sum >= n) {
	    		answer = mid;
	    		end = mid;
	    	} else {
	    		start = mid + 1;
	    	}
	    }
	    
	    return answer;
	}

	public static void main(String[] args) {
		long n = 16;
		long[] times = new long[] {6, 8, 11, 17, 21};
		
		ImmigrationScreening is = new ImmigrationScreening();
		long result = is.getMin(n, times);
		System.out.println(result);
	}

}
