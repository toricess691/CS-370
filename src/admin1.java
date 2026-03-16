public admin extends user1
{
    public admin()
    {
        super(); // Call the default constructor of the user class
    }

    public admin(String userID, String name, String email, String password, String role, String creationDate, boolean isActive)
    {
        super(userID, name, email, password, role, creationDate, isActive); // Call the parameterized constructor of the user class
    }

    // Admin-specific methods
    public void removeReview(String reviewID) 
    {
        
    }

    public void banUser(int userID) 
    {
        
    }

    // when a review is flagged, give us access to such 
    public boolean resolveFlag(boolean isIssue)
    {

    }

}