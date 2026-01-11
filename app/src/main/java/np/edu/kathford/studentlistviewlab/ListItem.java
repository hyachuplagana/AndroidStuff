package np.edu.kathford.studentlistviewlab;

public class ListItem {
    private String Name, Alias;
    private int Roll;
    public ListItem(String Name, String Alias, int Roll){
        this.Name = Name;
        this.Alias = Alias;
        this.Roll = Roll;
    }

    public String getName() {
        return Name;
    }

    public String getAlias() {
        return Alias;
    }

    public int getRoll() {
        return Roll;
    }
}
