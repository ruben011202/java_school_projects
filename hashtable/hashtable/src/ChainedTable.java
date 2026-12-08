public class ChainedTable
{

   private ChainedHashNode[ ] table;

   public ChainedTable(int tableSize){
      if (tableSize <= 0)
         throw new IllegalArgumentException("Table size must be MORE THAN 0.");
      // Creating ChainHashNode array to hold the table.
      table = new ChainedHashNode[tableSize];
   }

   public boolean containsKey(Object key){
      if (key == null)
         throw new NullPointerException("Key cannot be null.");
      return (get(key) != null);
   }

   public Object get(Object key)
   {
      if (key == null)
         throw new NullPointerException("Key cannot be null.");

      int index = hash(key);
      ChainedHashNode cursor = table[index];

      while (cursor != null)
      {
         if (cursor.key.equals(key))
            return cursor;
         cursor = cursor.link;
      }

      return null;
   }


   private int hash(Object key){
      return Math.abs(key.hashCode( )) % table.length;
   }

   public Object put(Object key, Object element)
   {
      if (key == null || element == null)
         throw new NullPointerException("Key and element cannot be null.");

      ChainedHashNode cursor = (ChainedHashNode) get(key);
      Object answer = null;

      if (cursor == null)
      {  // Adding a new node at the front of the list of table[hash(key)].
         int i = hash(key);
         cursor = new ChainedHashNode( );
         cursor.element = element;
         cursor.key = key;
         cursor.link = table[i];
         table[i] = cursor;
      }
      else
      {  // The new element replaces an old node.
         answer = cursor.element;
         cursor.element = element;
      }

      return answer;
   }


   public Object remove(Object key)
   {
      if (key == null)
         throw new NullPointerException("Key cannot be null.");

      int i = hash(key);
      ChainedHashNode cursor = table[i];
      ChainedHashNode precursor = null;

      while (cursor != null)
      {
         if (cursor.key.equals(key))
         {
            Object answer = cursor.element;
            if (precursor == null)
               table[i] = cursor.link;
            else
               precursor.link = cursor.link;
            return answer;
         }
         precursor = cursor;
         cursor = cursor.link;
      }

      return null;
   }

   public void show()
   {
      System.out.println();
      System.out.println("----------------------------------------");
      for (int i = 0; i < table.length; i++)
      {
         System.out.println(i);
         ChainedHashNode cursor = table[i];
         while (cursor != null)
         {
            System.out.println("     " + cursor.key + "  " + cursor.element);
            cursor = cursor.link;
         }
      }
      System.out.println("----------------------------------------");
      System.out.println();
   }
}

class ChainedHashNode
{
   Object element;
   Object key;
   ChainedHashNode link;
}
