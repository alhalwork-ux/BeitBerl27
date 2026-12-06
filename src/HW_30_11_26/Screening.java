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

    public boolean reserveSeat(int number) {
        if (number <= 0 || number > seats.length)
            return false;
        return seats[number-1].reserve();

    }

    public boolean cancelReservation(int number) {
        if (number < 1 || number > this.seats.length)
            return false;
        return seats[number-1].cancelReservation();
    }

    public int getAvailableSeats() {
       int freePlaces = 0;
       for(int i = 0; i < seats.length; i++)
           if (!seats[i].isReserved())
               freePlaces++;
       return freePlaces;
    }

    public boolean isFull() {
        return getAvailableSeats() == 0;
    }

    public void printSeats() {
        for (int i = 0; i < seats.length; i++) {
            System.out.println("Seat " + seats[i].getNumber() + ": "
                    + (seats[i].isReserved() ? "reserved" : "available"));
        }
    }

    @Override
    public String toString(){
        int avb_seats = getAvailableSeats();
        String str = "Screen ID: " + this.id + "\nMovie: " + this.getMovie() +
                "\nShow time: " + startTime + "\nAvailable seats: " + avb_seats;
        return str;
    }
}
