public class Quicksort
{
   private static long comparisons = 0;

   public static void sort(int[] a)
   {
      comparisons = 0;
      if (a == null || a.length <= 1)
         return;
      quicksortRecursive(a, 0, a.length);
   }

   public static long getComparisons()
   {
      return comparisons;
   }

   public static void main(String[ ] args)
   {
      final String BLANKS = "  ";
      int i;

      int[ ] data = { 1000, 80, 10, 50, 70, 60, 90, 20, 30, 40, 0, -1000 };

      System.out.println("Here is the entire original array:");
      for (i = 0; i < data.length; i++)
         System.out.print(data[i] + BLANKS);
      System.out.println( );

      quicksort(data, 1, data.length-2);
      System.out.println("I have sorted all but the first and last numbers.");
      System.out.println("The numbers are now:");
      for (i = 0; i < data.length; i++)
         System.out.print(data[i] + BLANKS);
      System.out.println( );
   }
   
   // Sort data[first..first+n-1] in ascending order.
   public static void quicksort(int[ ] data, int first, int n)
   {
      comparisons = 0;
      quicksortRecursive(data, first, n);
   }

   private static void quicksortRecursive(int[ ] data, int first, int n)
   {
      int pivotIndex;
      int n1;
      int n2;
      
      if (n > 1)
      {
         pivotIndex = partition(data, first, n);

         n1 = pivotIndex - first;
         n2 = n - n1 - 1;
        
         quicksortRecursive(data, first, n1);
         quicksortRecursive(data, pivotIndex + 1, n2);
      }
   }
   
   // Partition data[first..first+n-1] around a pivot and return its final index.
   private static int partition(int[ ] data, int first, int n)
   {
      // Swap middle element to front so already-sorted inputs don't degrade to O(n^2)
      int mid = first + n / 2;
      int temp = data[first];
      data[first] = data[mid];
      data[mid] = temp;

      int pivot = data[first];
      int tooBigIndex = first + 1;
      int tooSmallIndex = first + n - 1;

      while (tooBigIndex <= tooSmallIndex)
      {
         while (tooBigIndex < first + n)
         {
            comparisons++;
            if (data[tooBigIndex] <= pivot)
               tooBigIndex++;
            else
               break;
         }

         while (tooSmallIndex > first)
         {
            comparisons++;
            if (data[tooSmallIndex] > pivot)
               tooSmallIndex--;
            else
               break;
         }

         if (tooBigIndex < tooSmallIndex)
         {
            temp = data[tooBigIndex];
            data[tooBigIndex] = data[tooSmallIndex];
            data[tooSmallIndex] = temp;
            tooBigIndex++;
            tooSmallIndex--;
         }
      }

      int pivotIndex = tooSmallIndex;
      data[first] = data[pivotIndex];
      data[pivotIndex] = pivot;
      return pivotIndex;
   }

}


