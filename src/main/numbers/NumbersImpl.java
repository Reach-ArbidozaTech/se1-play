package numbers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Package-private implementation of the Numbers interface.
 * Follows the "lazy" Singleton pattern.
 */
class NumbersImpl implements Numbers {

    // 1.) Private static instance, initialized to null for "lazy" loading
    private static Numbers instance = null;

    // 2.) Private constructor to prevent external instantiation
    private NumbersImpl() {
    }

    /**
     * Static getter for the singleton instance.
     * Creates the instance on the first call.
     * * @return The single instance of NumbersImpl
     */
    public static Numbers getInstance() {
        if (instance == null) {
            instance = new NumbersImpl();
        }
        return instance;
    }

    /**
     * Aufgabe 1.) Calculate the sum of numbers[].
     */
    @Override
    public long sum(int[] numbers) {

    if (numbers == null) {
        throw new IllegalArgumentException("illegal argument: null");
    }

    if (numbers.length == 0) {
        return 0L;
    }

    long totalSum = 0L;

    for (int n : numbers) {
        totalSum += n;
    }

    return totalSum;
}
    @Override
    public long sum_positive_even_numbers(int[] numbers) {
    if (numbers == null) {
        throw new IllegalArgumentException("illegal argument: null");
    }

    long total = 0L;
    for (int n : numbers) {
        if (n > 0 && n % 2 == 0) {
            total += n;
        }
    }
    return total;
}
    @Override
    public long sum_recursive(int[] numbers, int i) {
    if (numbers == null) {
        throw new IllegalArgumentException("illegal argument: null");
    }
    // Basisfall: wenn wir am Ende des Arrays angekommen sind
    if (i >= numbers.length) {
        return 0L;
    }
    // Rekursiver Fall: aktuelle Zahl + Summe des Restes
    return numbers[i] + sum_recursive(numbers, i + 1);
}
    @Override
   public int findFirst(int[] numbers, int x) {
    if (numbers == null) {
        throw new IllegalArgumentException("illegal argument: null");
    }

    for (int i = 0; i < numbers.length; i++) {
        if (numbers[i] == x) {
            return i; // erste Übereinstimmung gefunden
        }
    }

    return -1; // x wurde nicht gefunden
}
    @Override
    public int findLast(int[] numbers, int x) {
    if (numbers == null) {
        throw new IllegalArgumentException("illegal argument: null");
    }

    // Rückwärts durch das Array iterieren
    for (int i = numbers.length - 1; i >= 0; i--) {
        if (numbers[i] == x) {
            return i; // letztes Vorkommen gefunden
        }
    }

    return -1; // x wurde nicht gefunden
}
    @Override
    public List<Integer> findAll(int[] numbers, int x) {
    if (numbers == null) {
        throw new IllegalArgumentException("illegal argument: null");
    }

    List<Integer> indices = new ArrayList<>();
    for (int i = 0; i < numbers.length; i++) {
        if (numbers[i] == x) {
            indices.add(i);
        }
    }

    return indices; // Gibt eine leere Liste zurück, wenn x nicht gefunden wurde
}
    @Override
    public Set<Pair> findSums(int[] numbers, int sum) {
    if (numbers == null) {
        throw new IllegalArgumentException("illegal argument: null");
    }

    Set<Pair> result = new HashSet<>();
    Set<String> seenPairs = new HashSet<>();

    for (int i = 0; i < numbers.length; i++) {
        for (int j = i + 1; j < numbers.length; j++) {
            if (numbers[i] + numbers[j] == sum) {
                // Größere Zahl zuerst
                int a = Math.max(numbers[i], numbers[j]);
                int b = Math.min(numbers[i], numbers[j]);
                String key = a + "," + b;

                if (!seenPairs.contains(key)) {
                    result.add(new Pair(a, b));
                    seenPairs.add(key);
                }
            }
        }
    }
    return result;
}
    @Override
public Set<Set<Integer>> findAllSums(int[] numbers, int sum) {
    if (numbers == null) throw new IllegalArgumentException("illegal argument: null");

    int[] sorted = numbers.clone();
    Arrays.sort(sorted); // Sortieren für branch-and-bound
    Set<Set<Integer>> result = new HashSet<>();
    findAllSumsBB(sorted, 0, sum, new HashSet<>(), 0, result);
    return result;
}

private void findAllSumsBB(int[] numbers, int index, int target, Set<Integer> current, int currentSum, Set<Set<Integer>> result) {
    if (currentSum == target) {
        result.add(new HashSet<>(current));
        return;
    }
    if (index >= numbers.length || currentSum > target) return;

    // Zahl einbeziehen
    current.add(numbers[index]);
    findAllSumsBB(numbers, index + 1, target, current, currentSum + numbers[index], result);
    current.remove(numbers[index]);

    // Zahl ausschließen
    findAllSumsBB(numbers, index + 1, target, current, currentSum, result);
    }
}