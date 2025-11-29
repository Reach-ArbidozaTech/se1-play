package streams;

import java.util.List;
import java.util.stream.Stream;

class StreamsImpl implements Streams{
	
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
	@Override
	public Stream<Integer> tenRandomNumbers() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'tenRandomNumbers'");
	}
	@Override
	public Stream<Integer> tenEvenRandomNumbers() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'tenEvenRandomNumbers'");
	}
	@Override
	public Stream<Integer> tenSortedEvenRandomNumbers() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'tenSortedEvenRandomNumbers'");
	}
	@Override
	public List<Integer> filteredNumbers(String filter, int limit) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'filteredNumbers'");
	}
	@Override
	public List<String> filteredNames(List<String> names, String regex) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'filteredNames'");
	}
	@Override
	public List<String> sortedNames(List<String> names, int limit) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'sortedNames'");
	}
	@Override
	public List<String> sortedNamesByLength(List<String> names) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'sortedNamesByLength'");
	}
	@Override
	public long calculateOrderValue(List<Order> orders) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'calculateOrderValue'");
	}
	@Override
	public List<Order> sortOrdersByValue(List<Order> orders) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'sortOrdersByValue'");
	}
}
