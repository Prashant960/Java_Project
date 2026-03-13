class GamesList {
    enum Glist{ Football, Baskitball, Cricket}
    Glist viewlist;
}

public class MyGames {
    public static void main(String args[]) {
        GamesList gl = new GamesList();
        gl.viewlist = GamesList.Glist.Cricket;
        System.out.println("\nThis most played games in India is : "+gl.viewlist);
        System.out.println();

    }
}