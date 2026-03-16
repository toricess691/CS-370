const int TSIZE = 37; // this must be a prime number so it does not cause too many collisions

public class hTable 
{
    // creation of the table
    private slist[TSIZE] mTable; // Array to hold linked lists for separate chaining

    // Default constructor to initialize the hash table
    public htable()
    {
        mTable = new slist[TSIZE]; // Initialize the array of linked lists
        for (int i = 0; i < TSIZE; i++)
        {
            mTable[i] = new slist(); // Initialize each linked list
        }
    }

    private int hash(int key) // key is the user ID for look up
    {
        return key % TSIZE; // Simple hash function using modulo operator
    }

    // fills the table by reading data from the istream
    public void fillTable(String filename)
    {
        Scanner fileScanner = new Scanner(new File(filename)); // Create a Scanner to read from the file

        // holder variables for the data read from the file
        String userID = "";
        String name = "";
        String email = "";
        String password = "";
        String role = "";
        String creationDate = "";
        boolean isActive = false;


        /*
            private String mUserID; // toric001
            private String mName; // Sergio Torices
            protected String mEmail;  // toric001@csusm.edu
            private String mPassword; // password123 --> we can hash this using some algorithm like SHA-256 for better security
            private String mCreationDate; // 2024-06-01    
            public String mRole; // admin, student, guest
            
            public boolean mIsActive; // true if the account is active, false otherwise

        */

        while (fileScanner.hasNextLine()) // Read until the end of the file
        {
            user1 tempUser = new user1(); // Create a temporary user object to hold the data
            userID = 
            
        }
    }

    // adds the element and returns the slot number
    public int add(user1 newUser)
    {
        int slot = hash(newUser.getUserID()); // Get the slot number using the hash function
        mTable[slot].add(newUser); // Add the user to the linked list at the computed slot
        return slot; // Return the slot number where the user was added
    }

    // finds the element based on the string key and returns it
    public user1 find(int skey)
    {
        int slot = hash(skey); // hash with skey
        user1 sUser; // this is the element to look for in slist
        sUser.setUserID(skey); // initialize selement with just the skey (call setkey)
        int loc = table[slot].search(sUser); // call slist's search with selement which returns the location.
        if(loc == 0) // return the found element from here or a blank element
        {
            return user;
        }
        else
        {
            table[slot].getIth(loc, sUser); // you can use llist's getIth to get the element. // this is correct
        }
        return sUser; // works
    }
    // deletes the element based on the key and returns the slot number
    public int deleteIt(int skey)
    {
        int slot = hash(skey); // hash with skey
        user1 sUser; // this is the element to look for in slist
        sUser.setUserID(skey); // initialize sUser with just the skey
        int loc = table[slot].search(sUser); // call slist's search which gives you the location I and then call deleteIth
        if(loc == 0) // return the slot number or -1
        {
            return -1;
        }
        else
        {
            table[slot].deleteIth(loc, sUser);
            return slot;
        }
    }

    // displays the table including slot numbers
    public void displayTable()
    {
        for (int i = 0; i < TSIZE; i++)
        {
            System.out.println(i + ":");
            mTable[i].displayAll(); // call slist's displayAll
        }
    }

    // saves into a file in the same format as the input file
    public void saveTable(ostream&)
    {

    }

    // custom hash using the email address, suppose we need to look up an account based on the email but no password
    public int hashMyEmail(String email)
    {
        int hashValue = 0;
        for(int i = 0; i < email.length(); i++)
        {
            hashValue += email.charAt(i); // simple hash function that sums the ASCII values of the characters in the email
        }
        return hashValue % TSIZE; // Return the hash value within the bounds of the table size
    }
}