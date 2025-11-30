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
        return tenEvenRandomNumbers()
                .sorted();
    }
	@Override
    public List<Integer> filteredNumbers(String filter, int limit) {
        var fn = Streams.filterFunctions.get(filter);
        if (fn == null) {
            throw new IllegalArgumentException("Unknown filter: " + filter);
        }

        return rand.ints(0, 1000)
                   .boxed()
                   .filter(fn::apply)
                   .limit(limit)
                   .toList();
    }
	@Override
    public List<String> filteredNames(List<String> names, String regex) {
        return names.stream()
                    .filter(n -> n.matches(regex))
                    .toList();
    }
	@Override
    public List<String> sortedNames(List<String> names, int limit) {
        return names.stream()
                    .sorted()
                    .limit(limit)
                    .toList();
    }
	@Override
    public List<String> sortedNamesByLength(List<String> names) {
        return names.stream()
                    .sorted(
                        Comparator.comparingInt(String::length)
                                  .thenComparing(Comparator.naturalOrder())
                    )
                    .toList();
    }
	@Override
    public long calculateOrderValue(List<Order> orders) {
        return orders.stream()
                     .mapToLong(o -> o.units() * o.unitPrice())
                     .sum();
    }
	@Override
    public List<Order> sortOrdersByValue(List<Order> orders) {
        return orders.stream()
                     .sorted(
                         Comparator
                             .comparingLong((Order o) -> o.units() * o.unitPrice())
                             .reversed()
                     )
                     .toList();
    	}
	}
