package HW_30_11_26;

public class Screening {
    private static int counter = 1;
    private static final int DEFAULT_CAPACITY = 10;
    private final int id;
    private Movie movie;
    private String startTime;
    private Seat[] seats;

    public Screening(Movie movie, String startTime){
        this(movie, startTime, DEFAULT_CAPACITY);
    }
    public Screening(Movie movie, String startTime, int capacity){
        this.id = counter++;
        this.movie = movie;
        this.startTime = startTime;
        if(capacity <= 0)
            capacity = DEFAULT_CAPACITY;
        this.seats = new Seat[capacity];
        for (int i = 0; i < capacity; i++)
            this.seats[i] = new Seat(i + 1);
    }

    public int getId() { return id; }
    public Movie getMovie() { return movie; }
    public String getStartTime() {
        return startTime;
    }
}
