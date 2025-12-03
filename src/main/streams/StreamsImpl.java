package streams;

import java.util.Comparator;
import java.util.List;

import java.util.stream.Stream;
import java.util.Random;
public class StreamsImpl implements Streams{
	
	private static Streams instance = null;

	// 2.private constructor
	private StreamsImpl(){

	}
	// 3. public static instance getter
	public static Streams getInstance(){
		if(instance ==null){
			instance = new StreamsImpl();
		}
		return instance;
	}
		private final Random rand = new Random();

	@Override
	public Stream<Integer> tenRandomNumbers() {
		return rand.ints(0, 1000)
				.limit(10)
				.boxed();
		}
	@Override
    public Stream<Integer> tenEvenRandomNumbers() {
        return rand.ints(0, 1000)
                   .map(n -> n - (n % 2))   // make even
                   .limit(10)
                   .boxed();
    }
	@Override
public Stream<Integer> tenSortedEvenRandomNumbers() {
    return rand.ints(0, 1000)
            .filter(n -> n % 2 == 0)   // echte gerade Zahlen
            .distinct()                // echte Duplikate vermeiden
            .limit(10)                 // garantiert 10 Stück
            .sorted()                  // sortiert
            .boxed();
}
	@Override
    public List<Integer> filteredNumbers(String filter, int limit) {
        if (filter == null || filter.isEmpty() || !Streams.filterFunctions.containsKey(filter)) {
            throw new IllegalArgumentException("filter null, empty or unknown: \"" + filter + "\"");
        }
        if (limit < 0) {
            throw new IllegalArgumentException("negative limit: " + limit);
        }

        var fn = Streams.filterFunctions.get(filter);
            return rand.ints(100, 1000)  // Only 3-digit numbers
            .boxed()
            .filter(fn::apply)
            .distinct()
            .limit(limit)
            .toList();
    }
	@Override
    public List<String> filteredNames(List<String> names, String regex) {
        if (names == null || regex == null) {
            throw new IllegalArgumentException("names or regex argument is null.");
        }
        if (regex.isEmpty()) {
            throw new IllegalArgumentException("regex argument is empty.");
        }
        return names.stream()
                    .filter(n -> n.matches(regex))
                    .toList();
    }
	@Override
    public List<String> sortedNames(List<String> names, int limit) {
        if (names == null) {
            throw new IllegalArgumentException("names argument is null.");
        }
        if (limit < 0) {
            throw new IllegalArgumentException("limit argument is negative: " + limit + ".");
        }
        return names.stream()
                    .sorted()
                    .limit(limit)
                    .toList();
    }
	@Override
    public List<String> sortedNamesByLength(List<String> names) {
        if (names == null) {
            throw new IllegalArgumentException("names argument is null.");
        }
        return names.stream()
                    .sorted(
                        Comparator.comparingInt(String::length)
                                .thenComparing(Comparator.naturalOrder())
                    )
                    .toList();
    }
	@Override
    public long calculateOrderValue(List<Order> orders) {
        if (orders == null) {
            throw new IllegalArgumentException("orders argument is null.");
        }
        return orders.stream()
                    .mapToLong(o -> o.units() * o.unitPrice())
                    .sum();
    }
	@Override
    public List<Order> sortOrdersByValue(List<Order> orders) {
        if (orders == null) {
            throw new IllegalArgumentException("orders argument is null.");
        }
        return orders.stream()
                    .sorted(
                        Comparator.comparingLong((Order o) -> o.units() * o.unitPrice())
                                .reversed()
                    )
                    .toList();
    }
}