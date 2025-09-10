
import java.util.*;

public class MergedIntervalList {
	// Interval class to represent an interval
	public static class Interval {
		int start, end;
		public Interval(int start, int end) {
			this.start = start;
			this.end = end;
		}
		@Override
		public String toString() {
			return "[" + start + "," + end + "]";
		}
		@Override
		public boolean equals(Object o) {
			if (this == o) return true;
			if (o == null || getClass() != o.getClass()) return false;
			Interval interval = (Interval) o;
			return start == interval.start && end == interval.end;
		}
		@Override
		public int hashCode() {
			return Objects.hash(start, end);
		}
	}

	/**
	 * Merges two lists of intervals with no internal overlap into a single list with no overlap.
	 * @param A List of intervals, no overlap within A
	 * @param B List of intervals, no overlap within B
	 * @return Merged list of intervals with no overlap
	 */
	public List<Interval> merge(List<Interval> A, List<Interval> B) {
		// TODO: Implement the efficient merge logic here
        List<Interval> result = new LinkedList<>();
        int left = 0;
        int right = 0;
		while (left < A.size() || right < B.size()) {
			Interval next;
			if (left < A.size() && (right >= B.size() || A.get(left).start <= B.get(right).start)) {
				next = A.get(left++);
			} else {
				next = B.get(right++);
			}
			if (!result.isEmpty() && isOverLapping(result.getLast(), next)) {
				Interval merged = mergeIntervals(result.removeLast(), next);
				result.add(merged);
			} else {
				result.add(next);
			}
		}
		return result;
	}

    private Interval mergeIntervals(Interval a, Interval b) {
        return new Interval(Math.min(a.start, b.start), Math.max(b.end, a.end));
    }

    private boolean isOverLapping(Interval a, Interval b) {
        return !(a.start > b.end || b.start > a.end);
    }

	// --- Test cases ---
	public static void main(String[] args) {
		MergedIntervalList solution = new MergedIntervalList();

		List<Interval> A = Arrays.asList(
			new Interval(1, 5),
			new Interval(10, 14),
			new Interval(16, 18)
		);
		List<Interval> B = Arrays.asList(
			new Interval(2, 6),
			new Interval(8, 10),
			new Interval(11, 20)
		);
		List<Interval> expected = Arrays.asList(
			new Interval(1, 6),
			new Interval(8, 20)
		);
		System.out.println("Test 1: " + (solution.merge(A, B).equals(expected) ? "Passed" : "Failed"));

		// Edge case: one list empty
		List<Interval> C = Arrays.asList();
		List<Interval> D = Arrays.asList(
			new Interval(1, 2),
			new Interval(3, 4)
		);
		List<Interval> expected2 = Arrays.asList(
			new Interval(1, 2),
			new Interval(3, 4)
		);
		System.out.println("Test 2: " + (solution.merge(C, D).equals(expected2) ? "Passed" : "Failed"));

		// Edge case: no overlap at all
		List<Interval> E = Arrays.asList(
			new Interval(1, 2),
			new Interval(5, 6)
		);
		List<Interval> F = Arrays.asList(
			new Interval(3, 4),
			new Interval(7, 8)
		);
		List<Interval> expected3 = Arrays.asList(
			new Interval(1, 2),
			new Interval(3, 4),
			new Interval(5, 6),
			new Interval(7, 8)
		);
		System.out.println("Test 3: " + (solution.merge(E, F).equals(expected3) ? "Passed" : "Failed"));

		// Edge case: both lists empty
		List<Interval> G = Arrays.asList();
		List<Interval> H = Arrays.asList();
		List<Interval> expected4 = Arrays.asList();
		System.out.println("Test 4: " + (solution.merge(G, H).equals(expected4) ? "Passed" : "Failed"));

		// Edge case: intervals touch at endpoints
		List<Interval> I = Arrays.asList(
			new Interval(1, 2),
			new Interval(5, 7)
		);
		List<Interval> J = Arrays.asList(
			new Interval(2, 4),
			new Interval(7, 8)
		);
		List<Interval> expected5 = Arrays.asList(
			new Interval(1, 4),
			new Interval(5, 8)
		);
		System.out.println("Test 5: " + (solution.merge(I, J).equals(expected5) ? "Passed" : "Failed"));

		// Edge case: one interval fully contains another
		List<Interval> K = Arrays.asList(
			new Interval(1, 10)
		);
		List<Interval> L = Arrays.asList(
			new Interval(2, 3),
			new Interval(4, 5)
		);
		List<Interval> expected6 = Arrays.asList(
			new Interval(1, 10)
		);
		System.out.println("Test 6: " + (solution.merge(K, L).equals(expected6) ? "Passed" : "Failed"));

		// Edge case: intervals alternate and overlap
		List<Interval> M = Arrays.asList(
			new Interval(1, 3),
			new Interval(6, 8)
		);
		List<Interval> N = Arrays.asList(
			new Interval(2, 7)
		);
		List<Interval> expected7 = Arrays.asList(
			new Interval(1, 8)
		);
		System.out.println("Test 7: " + (solution.merge(M, N).equals(expected7) ? "Passed" : "Failed"));

		// Edge case: intervals with negative numbers
		List<Interval> O = Arrays.asList(
			new Interval(-10, -5),
			new Interval(0, 2)
		);
		List<Interval> P = Arrays.asList(
			new Interval(-7, -3),
			new Interval(1, 4)
		);
		List<Interval> expected8 = Arrays.asList(
			new Interval(-10, -3),
			new Interval(0, 4)
		);
		System.out.println("Test 8: " + (solution.merge(O, P).equals(expected8) ? "Passed" : "Failed"));

		// Edge case: single interval in each, no overlap
		List<Interval> Q = Arrays.asList(
			new Interval(1, 2)
		);
		List<Interval> R = Arrays.asList(
			new Interval(3, 4)
		);
		List<Interval> expected9 = Arrays.asList(
			new Interval(1, 2),
			new Interval(3, 4)
		);
		System.out.println("Test 9: " + (solution.merge(Q, R).equals(expected9) ? "Passed" : "Failed"));

		// Edge case: single interval in each, with overlap
		List<Interval> S = Arrays.asList(
			new Interval(1, 5)
		);
		List<Interval> T = Arrays.asList(
			new Interval(2, 6)
		);
		List<Interval> expected10 = Arrays.asList(
			new Interval(1, 6)
		);
		System.out.println("Test 10: " + (solution.merge(S, T).equals(expected10) ? "Passed" : "Failed"));
	}
}
