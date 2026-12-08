import java.util.Arrays;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.LongSupplier;

// Runs Part 1 (100-element demo) and Part 2 (comparison benchmark table).
public class SortingBenchmark
{
   private static final int DEMO_SIZE = 100;
   private static final int DEMO_BOUND = 1000;
   private static final int BENCHMARK_START = 1000;
   private static final int BENCHMARK_END = 10000;
   private static final int BENCHMARK_STEP = 1000;

   private static class Algorithm
   {
      final String name;
      final Consumer<int[]> sorter;
      final LongSupplier comparisons;
     
      //encapsulates the algorithms details
      //Using Consumer and LongSupplier from java.util.function 
      Algorithm(String name, Consumer<int[]> sorter, LongSupplier comparisons)
      {
         this.name = name;
         this.sorter = sorter;
         this.comparisons = comparisons;
      }
   }

   public static void main(String[] args)
   {
      Random rand = new Random();

      Algorithm[] algorithms = {
         new Algorithm("selectionsort", Select::sort, Select::getComparisons),
         new Algorithm("insertionsort", Insert::sort, Insert::getComparisons),
         new Algorithm("mergesort", Mergesort::sort, Mergesort::getComparisons),
         new Algorithm("quicksort", Quicksort::sort, Quicksort::getComparisons),
         new Algorithm("heapsort", Heapsort::sort, Heapsort::getComparisons)
      };

      runPart1(algorithms, rand);
      runPart2(algorithms, rand);
   }

   private static void runPart1(Algorithm[] algorithms, Random rand)
   {
      System.out.println("=======================================================================");
      System.out.println("Part 1: Correctness Demo (100 random integers per algorithm)");
      System.out.println("=======================================================================");

      for (Algorithm alg : algorithms)
      {
         int[] data = generateRandomArray(DEMO_SIZE, DEMO_BOUND, rand);
         System.out.println("\n--- " + alg.name + " ---");
         System.out.println("Before sorting:");
         printArray(data);
         
         //below I call the sort method of each algorithm using Consumer
         alg.sorter.accept(data);

         System.out.println("After sorting (comparisons = " +
         /*and here calling getCount through Supplier  */ alg.comparisons.getAsLong() + "):");
         printArray(data);
      }
   }

   private static void runPart2(Algorithm[] algorithms, Random rand)
   {
      System.out.println();
      System.out.println("=======================================================================");
      System.out.println("Part 2: Comparison Count Benchmark");
      System.out.println("=======================================================================");
      String divider = "--------------------------------------------------------------------------";
      System.out.println(divider);
      System.out.printf("%6s %13s %13s %9s %9s %8s %9s%n",
         "N", "selectionsort", "insertionsort", "mergesort", "quicksort", "heapsort", "NlogN");
      System.out.println(divider);

      for (int n = BENCHMARK_START; n <= BENCHMARK_END; n += BENCHMARK_STEP)
      {
         int[] base = generateRandomArray(n, 0, rand);
         long[] counts = new long[algorithms.length];

         for (int i = 0; i < algorithms.length; i++)
         {
            // Sort a fresh copy so every algorithm gets the exact same unsorted input
            int[] copy = Arrays.copyOf(base, base.length);
            algorithms[i].sorter.accept(copy);
            counts[i] = algorithms[i].comparisons.getAsLong();
         }

         long nLogN = Math.round(n * (Math.log(n) / Math.log(2)));
         System.out.printf("%6d %13d %13d %9d %9d %8d %9d%n",
            n, counts[0], counts[1], counts[2], counts[3], counts[4], nLogN);
      }
      System.out.println(divider);
   }

   private static int[] generateRandomArray(int size, int bound, Random rand)
   {
      int[] data = new int[size];
      for (int i = 0; i < size; i++)
      {
         data[i] = (bound > 0) ? rand.nextInt(bound) : rand.nextInt();
      }
      return data;
   }

   private static void printArray(int[] data)
   {
      for (int i = 0; i < data.length; i++)
      {
         System.out.printf("%5d", data[i]);
         if ((i + 1) % 10 == 0 || i == data.length - 1)
         {
            System.out.println();
         }
      }
   }
}
