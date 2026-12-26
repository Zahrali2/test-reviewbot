package exemples;

public class CheckstyleBad2
{
    public static final int max=10;
    private String user_name;

    public CheckstyleBad2(String user_name)
    {
        this.user_name = user_name;
    }

    public String get_user_name()
    {
        if(user_name==null){return "inconnu";}
        else
        {
            return user_name;
        }
    }
}
