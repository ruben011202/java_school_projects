
public class Heapsort
{
   private static long comparisons = 0;

   public static void sort(int[] a)
   {
      comparisons = 0;
      if (a == null || a.length <= 1)
         return;
      heapsort(a, a.length);
   }

   public static long getComparisons()
   {
      return comparisons;
   }

   public static void main(String[ ] args)
   {
      final String BLANKS = "  ";
      int i;

      int[ ] data = { 80, 10, 50, 70, 60, 90, 20, 30, 40, 0 };

      System.out.println("Here is the entire original array:");
      for (i = 0; i < data.length; i++)
         System.out.print(data[i] + BLANKS);
      System.out.println( );

      heapsort(data, data.length);
      System.out.println("After sorting, the numbers are:");
      for (i = 0; i < data.length; i++)
         System.out.print(data[i] + BLANKS);
      System.out.println( );
   }
   
   // Sort data[0..n-1] in ascending order.
   public static void heapsort(int[ ] data, int n)
   {
      int unsorted;
      int temp;

      comparisons = 0;
      if (n <= 1)
         return;

      makeHeap(data, n);

      unsorted = n;

      while (unsorted > 1)
      {
         unsorted--;

         // Move current max (root) to the end of the unsorted section
         temp = data[0];
         data[0] = data[unsorted];
         data[unsorted] = temp;

         reheapifyDown(data, unsorted);
      }
   }
   
   // Build a max-heap bottom-up from the first n elements.
   private static void makeHeap(int[ ] data, int n)
   {      
      for (int i = n / 2 - 1; i >= 0; i--)
      {
         reheapifyDownFrom(data, i, n);
      }
   }

   private static void reheapifyDown(int[ ] data, int n)
   {
      reheapifyDownFrom(data, 0, n);
   }

   private static void reheapifyDownFrom(int[] data, int current, int n)
   {
      int bigChildIndex;
      boolean heapOkay = false;

      while (!heapOkay && (2 * current + 1 < n))
      {
         int left = 2 * current + 1;
         int right = left + 1;

         if (right < n)
         {
            comparisons++;
            if (data[left] < data[right])
               bigChildIndex = right;
            else
               bigChildIndex = left;
         }
         else
         {
            bigChildIndex = left;
         }

         comparisons++;
         if (data[current] < data[bigChildIndex])
         {
            int temp = data[current];
            data[current] = data[bigChildIndex];
            data[bigChildIndex] = temp;
            current = bigChildIndex;
         }
         else
         {
            heapOkay = true;
         }
      }
   }
}


