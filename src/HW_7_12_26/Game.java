package HW_7_12_26;

public class Game extends Program {
    public enum Genre{
        ACTION, STRATEGY, SPORTS, PUZZLE, ADVENTURE
    }
    private Genre genre;

    public Game(String name, int size, Genre genre) {
        super(name, size);
        this.genre = genre;
    }

    public Genre getGenre() { return genre; }
    public void setGenre(Genre genre) { this.genre = genre; }


    public void play(){
        System.out.println("THe game starts!");
    }
    @Override
    public void run() {
        super.run();
        play();
    }
}