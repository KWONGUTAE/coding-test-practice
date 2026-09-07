package ch11_hotelRoom_lv4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RoomRegister {
	public class Node {
		private int depth = 1;
		private Node parent = null;
		
		private long max;
		
		public Node(long roomNumber) {
			this.max = roomNumber;
		}
		
		private long max() {
			return root().max;
		}

		private boolean isConnected(Node o) {
			if (o.root() == this.root()) return true;
			return false;
		}
		
		private Node root() {
			if (parent == null) return this;
			return parent.root();
		}
		
		private void merge(Node o) {
			if(isConnected(o)) return;
			
			Node root1 = root();
			Node root2 = o.root();
			
			if (root1.depth > root2.depth) {
				root2.parent = root1;
			} else if (root1.depth < root2.depth) {
				root1.parent = root2;
			} else {
				root1.parent = root2;
				root2.depth += 1;
			}
			
			root1.max = root2.max = Math.max(root1.max, root2.max);
		}
	}
	
	public long[] solution(long k, long[] roomNumber) {
		Map<Long, Node> map = new HashMap<>();
		long[] answer = new long[roomNumber.length];
		
		for (int i = 0; i < roomNumber.length; i++) {
			
			long want = roomNumber[i];
			long room;
			
			if (!map.containsKey(roomNumber[i])) {
				room = want;
			} else {
				room = map.get(want).max() + 1;
			}	
			
			Node node = new Node(room);
			map.put(room, node);
			answer[i] = room;
			
			if (map.containsKey(room - 1)) node.merge(map.get(room - 1));
			if (map.containsKey(room + 1)) node.merge(map.get(room + 1));
		}
		
		return answer;
	}

	public static void main(String[] args) {

		long k = 10;
		long[] roomNumber = new long[] {1,3,4,1,3,1};
		
		RoomRegister rr = new RoomRegister();
		long[] result = rr.solution(k, roomNumber);
		for(long r : result) {
			System.out.print(r + " ");
		}
	}

}
