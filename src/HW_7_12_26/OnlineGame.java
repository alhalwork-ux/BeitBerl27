package HW_7_12_26;

public class OnlineGame extends Game{
    private int players;

    public OnlineGame(String name, int size, Genre genre, int players){
        super(name, size, genre);
        this.players = players;
    }

    public int getPlayers() { return players; }
    public void setPlayers(int players) { this.players = players; }

    public void connect(){
        System.out.println("Connecting to the server " + getName());
    }

    @Override
    public void play(){
        connect();
        super.play();
    }
}