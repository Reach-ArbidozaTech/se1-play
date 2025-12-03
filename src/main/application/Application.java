package application;

import streams.Streams;
import numbers.Numbers;

/**
 * Application class with a main function.
 */
public class Application {

    public static void main(String[] args) {
        // 1. Begrüßung ausgeben
        var module = Application.class.getModule().getName();
        var greeting = String.format(module == null ? "%s, se1-play" : "%s, %s (modular)", "Hello", module);
        System.out.println(greeting);

        // 2. Streams vorbereiten (für tenSortedEvenRandomNumbers)
        Streams streams = Streams.getInstance();
        Runner streamsRunner = Streams.createRunner(streams);

        // 3. Numbers vorbereiten (für findAllSums)
        Numbers numbers = Numbers.getInstance();
        Runner numbersRunner = Numbers.createRunner(numbers);

        // 4. BEIDE nacheinander ausführen
        // Erst versucht der Streams-Runner sein Glück:
        streamsRunner.run(args);
        
        // Dann versucht der Numbers-Runner sein Glück:
        numbersRunner.run(args);
    }
}