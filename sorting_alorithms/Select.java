public class Select
{
   private static long comparisons = 0;

   public static void sort(int[] a)
   {
      comparisons = 0;
      if (a == null || a.length <= 1)
         return;
      selectionsort(a, 0, a.length);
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

      selectionsort(data, 1, data.length-2);
      System.out.println("I have sorted all but the first and last numbers.");
      System.out.println("The numbers are now:");
      for (i = 0; i < data.length; i++)
         System.out.print(data[i] + BLANKS);
      System.out.println( );
   }
   
   // Sort data[first..first+n-1] in ascending order.
   public static void selectionsort(int[ ] data, int first, int n)
   {
      int i, j;
      int big;
      int temp;
      comparisons = 0;
      if (n <= 1)
         return;
      for (i = n-1; i > 0; i--)
      {  
         // Find the largest value in data[first..first+i]
         big = first;
         for (j = first+1; j <= first+i; j++)
         {
            comparisons++;
            if (data[big] < data[j])
               big = j;
         }
      
         temp = data[first+i];
         data[first+i] = data[big];
         data[big] = temp;
      }
   } 
   
}


