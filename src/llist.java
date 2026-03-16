public class Node
{
    public user1 Elem;
    public Node Next;

    public Node(user1 elem)
    {
        Elem = elem;
        Next = null;
    }
}

public class llist
{
    // Data members
    protected Node Front;
    protected Node Rear;
    protected int Count;

    // Constructor
    public llist()
    {
        Front = null;
        Rear = null;
        Count = 0;
    }

    /* Methods */

    public boolean isEmpty()
    {
        // it is important to check these conditions since changing the following info can misplace data
        return (Front == null && Rear == null && Count == 0);
    }

    public void displayAll()
    {
        if (isEmpty())
        {
            System.out.println("[ empty ]");
            return;
        }

        System.out.print("[ ");
        Node p = Front;

        while (p != null)
        {
            System.out.print(p.Elem + " ");
            p = p.Next;
        }

        System.out.println("]");
    }

    public void addRear(user1 newUser)
    {
        Node temp = new Node(newUser);

        if (isEmpty())
        {
            Front = temp;
            Rear = temp;
        }
        else
        {
            Rear.Next = temp;
            Rear = temp;
        }

        Count++;
    }

    public void addFront(user1 newUser)
    {
        Node temp = new Node(newUser);

        if (isEmpty())
        {
            Front = temp;
            Rear = temp;
        }
        else
        {
            temp.Next = Front;
            Front = temp;
        }

        Count++;
    }

    public user deleteFront()
    {
        if (isEmpty())
        {
            throw new RuntimeException("Underflow");
        }

        user1 oldUser = Front.Elem;
        Front = Front.Next;

        Count--;

        if (Front == null)
        {
            Rear = null;
        }

        return oldUser;
    }

    public user1 deleteRear()
    {
        if (isEmpty())
        {
            throw new RuntimeException("Underflow");
        }

        user1 oldUser = Rear.Elem;

        if (Front == Rear)
        {
            Front = null;
            Rear = null;
        }
        else
        {
            Node temp = Front;

            moveTo(Count - 1, temp);

            Rear = temp;
            Rear.Next = null;
        }

        Count--;

        return oldUser;
    }

    public user getIth(int i)
    {
        if (i < 1 || i > Count)
        {
            throw new RuntimeException("OutOfRange");
        }

        Node temp = null;
        moveTo(i, temp);

        return temp.Elem;
    }

    protected void moveTo(int j, Node temp)
    {
        temp = Front;

        for (int i = 1; i < j; i++)
        {
            temp = temp.Next;
        }
    }

    public void deleteIth(int i)
    {
        if (isEmpty())
        {
            throw new RuntimeException("Underflow");
        }

        if (i < 1 || i > Count)
        {
            throw new RuntimeException("OutOfRange");
        }

        if (i == 1)
        {
            deleteFront();
        }
        else if (i == Count)
        {
            deleteRear();
        }
        else
        {
            Node temp = Front;

            for (int k = 1; k < i - 1; k++)
            {
                temp = temp.Next;
            }

            Node temp2 = temp.Next;

            temp.Next = temp2.Next;

            Count--;
        }
    }

    public void insertIth(int i, user1 newUser)
    {
        if (i < 1 || i > Count + 1)
        {
            throw new RuntimeException("OutOfRange");
        }

        if (i == 1)
        {
            addFront(newUser);
        }
        else if (i == Count + 1)
        {
            addRear(newUser);
        }
        else
        {
            Node temp = Front;

            for (int k = 1; k < i - 1; k++)
            {
                temp = temp.Next;
            }

            Node newNode = new Node(newUser);

            newNode.Next = temp.Next;
            temp.Next = newNode;

            Count++;
        }
    }
}