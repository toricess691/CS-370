
public class user 
{
    private String mUserID; // toric001
    private String mName; // Sergio Torices
    protected String mEmail;  // toric001@csusm.edu
    private String mPassword; // password123 --> we can hash this using some algorithm like SHA-256 for better security
    private String mCreationDate; // 2024-06-01    
    public String mRole; // admin, student, guest
    
    public boolean mIsActive; // true if the account is active, false otherwise

    // Default constructor (blank object)
    public user()
    {
        mUserID = "";
        mName = "";
        mEmail = "";
        mPassword = "";
        mRole = "";
        mCreationDate = "";
        mIsActive = false;
    }

    // Constructor with initialization
    public user(String userID, String name, String email, String password, String role, String creationDate, boolean isActive)
    {
        mUserID = userID;
        mName = name;
        mEmail = email;
        mPassword = password; // In a real application, you should hash the password before storing it
        mRole = role;
        mCreationDate = creationDate;
        mIsActive = isActive;
    }

    // Getter for user ID
    public String getUserID() 
    {
        return mUserID;
    }

    // Setter for user ID
    public void setUserID(String userID) 
    {
        mUserID = userID;
    }

    // THIS SHOULD IMPLEMENT A HASHING ALGORITHM IN A REAL APPLICATION
    public void setPassword(String password) 
    {
        mPassword = hashPassword(password); // In a real application, you should hash the password before storing it
    }

    // simple loop to ask for a password contains one upper, one lower, one number, and a special char *!#$+-
    private String hashPassword(String password) 
    {
        // we could make a simple hash that follows this
        const String Sin = "841470984808";
        const String Cos = "540302305868";
        const String Tan = "5574077246549";
        
        // operation strings
        const String Op1 = "*, -, +, *, -, +, -, +, *";
        const String Op2 = "+, *, -, +, +, -, *, -, +";
        const String Op3 = "-, +, *, -, *, *, +, *, -";

        // we could get the hash choice by moduloing the user ID by 3, for example, to determine which hash to use
        // then choose an string of operations to perform on the password.

        // we could then ascii shift the chars depenedent on the userID so we don't lose our way back to the original password, but we would need to store the shift value in the database as well, so we can reverse it when the user tries to log in.
        
        return password; // Placeholder for hashing, in a real application you should return the hashed password       
    }

    // getter for email but this can change for security reasons, so we can make it protected or private and then have a method to return it if the user is active
    protected String getEmail() 
    {
        return mEmail;
    }

    // set active status to prevent any unauthorized access to the account
    public boolean setActive(boolean isActive) 
    {
        mIsActive = isActive;
        return mIsActive;
    }

    // Equivalent to operator ==
    @Override
    public boolean equals(Object obj)
    {
        if (this == obj) 
        {
            return true;
        }
        if (!(obj instanceof user)) 
        {
            return false;
        }

        user other = (user) obj;

        return this.mUserID.equals(other.mUserID);
    }

    // Equivalent to operator !=
    public boolean notEquals(user other) 
    {
        return !this.equals(other);
    }

    // Equivalent to C++ << operator
    @Override
    public String toString() 
    {
        return String.format("UserID: %s, Name: %s, Email: %s, Role: %s, CreationDate: %s, IsActive: %b", 
            mUserID, mName, mEmail, mRole, mCreationDate, mIsActive);
    }

    
}