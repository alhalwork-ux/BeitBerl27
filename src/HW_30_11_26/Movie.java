package HW_30_11_26;



public class Movie {
    public enum Genre{
        UNKNOWN, COMEDY, DRAMA, TERROR
    }

    private static int counter = 0;
    private final int id;

    private int duration;       // mins
    private String title;
    private Genre genre;

    public Movie(){
        this("", 0, Genre.UNKNOWN);
    }

    public Movie(String title, int duration, Genre genre){
        this.id = counter++;
        this.title = title;
        if (duration <= 0)
            this.duration = 90;
        else
            this.duration = duration;
        this.genre = genre;
    }

    public Movie(int id, String title, int duration){
        this(title, duration, Genre.UNKNOWN);
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public int getDuration() { return duration; }
    public Genre getGenre() { return genre; }

    public void setDuration(int duration) {
        if (duration > 0)
            this.duration = duration;
    }

    @Override
    public String toString(){
        String str = "|          TITLE          |     Duration     |     Genre     |" +
                "\n" + title + " %-26s| " + duration + " %-16s| " + genre + "%-15|";
        return str;
    }
}