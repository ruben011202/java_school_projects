public class Insert
{
   private static long comparisons = 0;

   public static void sort(int[] a)
   {
      comparisons = 0;
      if (a == null || a.length <= 1)
         return;
      insertionsort(a, 0, a.length);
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

      insertionsort(data, 1, data.length-2);
      System.out.println("I have sorted all but the first and last numbers.");
      System.out.println("The numbers are now:");
      for (i = 0; i < data.length; i++)
         System.out.print(data[i] + BLANKS);
      System.out.println( );
   }
   
   // Sort data[first..first+n-1] in ascending order.
   public static void insertionsort(int[ ] data, int first, int n)
   {
      int i, j;
      int entry;
      comparisons = 0;
      if (n <= 1)
         return;

      for (i = 1; i < n; i++)
      {
         entry = data[first+i];
         j = first + i;
         // Only count comparisons when we actually compare data[j-1] against entry
         while (j > first)
         {
            comparisons++;
            if (data[j-1] > entry)
            {
               data[j] = data[j-1];
               j--;
            }
            else
            {
               break;
            }
         }
         data[j] = entry;   
      }
  } 
   
}


