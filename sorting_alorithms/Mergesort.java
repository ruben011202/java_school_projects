public class Mergesort
{
   private static long comparisons = 0;

   public static void sort(int[] a)
   {
      comparisons = 0;
      if (a == null || a.length <= 1)
         return;
      mergesortRecursive(a, 0, a.length);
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

      mergesort(data, 1, data.length-2);
      System.out.println("I have sorted all but the first and last numbers.");
      System.out.println("The numbers are now:");
      for (i = 0; i < data.length; i++)
         System.out.print(data[i] + BLANKS);
      System.out.println( );
   }
   
   // Sort data[first..first+n-1] in ascending order.
   public static void mergesort(int[ ] data, int first, int n)
   {
      comparisons = 0;
      mergesortRecursive(data, first, n);
   }

   private static void mergesortRecursive(int[ ] data, int first, int n)
   {
      int n1;
      int n2;

      if (n > 1)
      {
         n1 = n / 2;
         n2 = n - n1;

         mergesortRecursive(data, first, n1);
         mergesortRecursive(data, first + n1, n2);
         merge(data, first, n1, n2);
      }
   } 
  
   // Merge two sorted adjacent halves: [first..first+n1-1] and [first+n1..first+n1+n2-1].
   private static void merge(int[ ] data, int first, int n1, int n2)
   {
      int[ ] temp = new int[n1+n2];
      int copied  = 0;
      int copied1 = 0;
      int copied2 = 0;
      int i;

      while ((copied1 < n1) && (copied2 < n2))
      {
         comparisons++;
         if (data[first + copied1] < data[first + n1 + copied2])
            temp[copied++] = data[first + (copied1++)];
         else
            temp[copied++] = data[first + n1 + (copied2++)];
      }

      // Copy leftovers from whichever half still has elements
      while (copied1 < n1)
         temp[copied++] = data[first + (copied1++)];
      while (copied2 < n2)
         temp[copied++] = data[first + n1 + (copied2++)];

      for (i = 0; i < n1+n2; i++)
         data[first + i] = temp[i];
   }
   
}


