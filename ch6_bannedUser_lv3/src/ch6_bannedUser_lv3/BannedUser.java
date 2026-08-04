package ch6_bannedUser_lv3;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class BannedUser {
	
	private void count(int index, Set<String> banned, String[][] bans, Set<Set<String>> banSet) {
		if (index == bans.length) {
			banSet.add(new HashSet<>(banned));
			return;
		}
		
		for (String id: bans[index]) {
			if (banned.contains(id)) continue;
			banned.add(id);
			count(index + 1, banned, bans, banSet);
			banned.remove(id);
		}
	}
	
	private int check(String[] bannedUser, String[] allUser) {
		String[][] bans = Arrays.stream(bannedUser)
				.map(banned -> banned.replace('*', '.'))
				.map(banned -> Arrays.stream(allUser)
						.filter(id -> id.matches(banned))
						.toArray(String[]::new))
				.toArray(String[][]::new);
		
		Set<Set<String>> banSet = new HashSet<>();
		count(0, new HashSet<>(), bans, banSet);
		return banSet.size();
	}

	public static void main(String[] args) {
		BannedUser bu = new BannedUser();
		String[] allUser = new String[] {"frodo", "fradi", "crodo", "abc123", "frodoc"};
		String[] bannnedUser = new String[] {"fr*d*", "*rodo"};
		int result = bu.check(bannnedUser, allUser);
		System.out.println(result);
	}

}
