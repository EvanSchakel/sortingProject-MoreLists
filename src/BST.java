

public class BST implements ListInterface
{
    private BSTNode root;
    private long keyCompare;
    private long refChanges;

    public BST()
    {
        root = null;
        keyCompare = 0;
        refChanges = 0;
    }


    @Override
    public void add(String word)
    {
        BSTNode current = root;
        BSTNode parent = null;
        int comparison = 0;

        while (current != null)
        {
            parent = current;
            keyCompare++;
            comparison = word.compareTo(current.getWord());

            if (comparison == 0)
            {
                current.incrementCount();
                return;
            }
            else if (comparison < 0)
            {
                current = current.getLeft();
            }
            else
            {
                current = current.getRight();
            }
        }

        BSTNode newNode = new BSTNode(word);
        if (parent == null)
        {
            root = newNode;
            refChanges++;
        }
        else if (comparison < 0)
        {
            parent.setLeft(newNode);
            newNode.setParent(parent);
            refChanges += 2;
        }
        else
        {
            parent.setRight(newNode);
            newNode.setParent(parent);
            refChanges += 2;
        }
    }
    public BSTNode minimum(BSTNode x)
    {

if ( x== null){ return null;}
while (x.getLeft() != null){x = x.getLeft();}
return x;
}


    public BSTNode successor(BSTNode x)
    {
        if (x == null)
        {
            return null;
        }

        if (x.getRight() != null)
        {
            return minimum(x.getRight());
        }

        BSTNode parent = x.getParent();

        while (parent != null && x == parent.getRight())
        {
            x = parent;
            parent = parent.getParent();
        }

        return parent;
    }

    public int getHeight()
    {
        return getHeight(root);
    }

    private int getHeight(BSTNode node)
    {
        if (node == null)
        {
            return 0;
        }
        return 1 + Math.max(getHeight(node.getLeft()), getHeight(node.getRight()));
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
        return getDistinctWords(root);
    }

    private int getDistinctWords(BSTNode node)
    {
        if (node == null)
        {
            return 0;
        }
        return 1 + getDistinctWords(node.getLeft()) + getDistinctWords(node.getRight());
    }

    @Override
    public int getTotalWords()
    {
        return getTotalWords(root);
    }

    private int getTotalWords(BSTNode node)
    {
        if (node == null)
        {
            return 0;
        }
        return node.getCount()
            + getTotalWords(node.getLeft())
            + getTotalWords(node.getRight());
    }


    public void printFirst100()
    {

    }
}
