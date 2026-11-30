



public class Hash3 implements ListInterface
{
    private static final int TABLE_SIZE = 256;
    private LLNode[] table;
    private long keyCompare;
    private long refChanges;

    public Hash3()
    {
        table = new LLNode[TABLE_SIZE];
        keyCompare = 0;
        refChanges = 0;
    }


    private int stringToHash(String s)
    {
        long hash = 0;
        for (int i = 0; i < s.length(); i++)
        {
            hash = (hash * 15) + s.charAt(i);
        }
        return (int) (hash & 255);
    }


    @Override
    public void add(String word)
    {
        String normalizedWord = word.toLowerCase();
        int bucket = stringToHash(normalizedWord);
        LLNode current = table[bucket];
        LLNode previous = null;

        while (current != null)
        {
            keyCompare++;
            if (normalizedWord.equals(current.getWord()))
            {
                current.incrementCount();
                if (previous != null)
                {
                    previous.setNext(current.getNext());
                    refChanges++;
                    current.setNext(table[bucket]);
                    refChanges++;
                    table[bucket] = current;
                    refChanges++;
                }
                return;
            }
            previous = current;
            current = current.getNext();
        }

        LLNode newNode = new LLNode(normalizedWord, table[bucket]);
        refChanges++;
        table[bucket] = newNode;
        refChanges++;
    }

    @Override
    public long getKeyCompare()
    {
        return keyCompare;
    }

    @Override
    public long getRefChanges()
    {
        return refChanges;
    }

    @Override
    public int getDistinctWords()
    {
        int count = 0;
        for (int i = 0; i < table.length; i++)
        {
            LLNode current = table[i];
            while (current != null)
            {
                count++;
                current = current.getNext();
            }
        }
        return count;
    }

    @Override
    public int getTotalWords()
    {
        int total = 0;
        for (int i = 0; i < table.length; i++)
        {
            LLNode current = table[i];
            while (current != null)
            {
                total += current.getCount();
                current = current.getNext();
            }
        }
        return total;
    }

    public int[] getBucketLengths()
    {
        int[] lengths = new int[TABLE_SIZE];
        for (int i = 0; i < table.length; i++)
        {
            LLNode current = table[i];
            while (current != null)
            {
                lengths[i]++;
                current = current.getNext();
            }
        }
        return lengths;
    }
}
