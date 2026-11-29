



import java.util.Random;

public class SkipList implements ListInterface
{
    private SLNode head;
    private SLNode tail;
    private int height;
    private int size;
    private long keyCompare;
    private long refChanges;
    private boolean found;
    private Random rand;


    public SkipList()
    {
        head = new SLNode(true);
        tail = new SLNode(true);
        head.setRight(tail);
        tail.setLeft(head);
        height = 1;
        size = 0;
        keyCompare = 0;
        refChanges = 0;
        found = false;
        rand = new Random();
    }


    public SLNode search(String word)
    {
        found = false;
        SLNode current = head;

        while (true)
        {
            while (!current.getRight().isSentinel())
            {
                keyCompare++;
                int comparison = current.getRight().getWord().compareTo(word);
                if (comparison > 0)
                {
                    break;
                }
                if (comparison == 0)
                {
                    found = true;
                }
                current = current.getRight();
            }

            if (current.getDown() == null)
            {
                return current;
            }
            current = current.getDown();
        }
    }


    @Override
    public void add(String word)
    {
        SLNode left = search(word);
        if (found)
        {
            left.incrementCount();
            return;
        }

        SLNode lowerNode = new SLNode(word);
        SLNode right = left.getRight();
        lowerNode.setLeft(left);
        lowerNode.setRight(right);
        left.setRight(lowerNode);
        right.setLeft(lowerNode);
        refChanges += 4;
        size++;

        while (rand.nextBoolean())
        {
            while (left.getUp() == null && !left.isSentinel())
            {
                left = left.getLeft();
            }

            if (left.getUp() == null)
            {
                SLNode newHead = new SLNode(true);
                SLNode newTail = new SLNode(true);
                newHead.setDown(head);
                newTail.setDown(tail);
                head.setUp(newHead);
                tail.setUp(newTail);
                newHead.setRight(newTail);
                newTail.setLeft(newHead);
                head = newHead;
                tail = newTail;
                height++;
                refChanges += 8;
                left = head;
            }
            else
            {
                left = left.getUp();
            }

            SLNode upperNode = new SLNode(word);
            right = left.getRight();
            upperNode.setLeft(left);
            upperNode.setRight(right);
            left.setRight(upperNode);
            right.setLeft(upperNode);
            refChanges += 4;

            lowerNode.setUp(upperNode);
            upperNode.setDown(lowerNode);
            refChanges += 2;
            lowerNode = upperNode;
        }
    }

    public int getHeight()
    {
        return height;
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
        return size;
    }

    @Override
    public int getTotalWords()
    {
        SLNode current = head;
        while (current.getDown() != null)
        {
            current = current.getDown();
        }

        int total = 0;
        current = current.getRight();
        while (!current.isSentinel())
        {
            total += current.getCount();
            current = current.getRight();
        }
        return total;
    }
}
