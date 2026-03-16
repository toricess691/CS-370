// Key is basically the username, hashed, and put into the hash table. 
// The value is the user object itself, which contains all the information about the user, including the username, password, and any other relevant data.

public class slist extends llist
{
    public slist()
    {
        super();
    }

    public int search(user key)
    {
        int index = 1;
        Node temp = Front;

        while (temp != null)
        {
            if (temp.Elem.equals(key))
            {
                return index;
            }

            temp = temp.Next;
            index++;
        }

        return 0;
    }

    public void replace(user1 element, int pos)
    {
        if (pos < 1 || pos > Count)
        {
            throw new RuntimeException("OutOfRange");
        }

        Node temp = Front;

        for (int i = 1; i < pos; i++)
        {
            temp = temp.Next;
        }

        temp.Elem = element;
    }

    public boolean equals(slist other)
    {
        if (this.Count != other.Count)
        {
            return false;
        }

        Node temp1 = this.Front;
        Node temp2 = other.Front;

        while (temp1 != null)
        {
            if (!temp1.Elem.equals(temp2.Elem))
            {
                return false;
            }

            temp1 = temp1.Next;
            temp2 = temp2.Next;
        }

        return true;
    }
}