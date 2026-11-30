import before_30_11_26.Product;
import before_30_11_26.Store;
import HW_30_11_26.Cinema;
import HW_30_11_26.Movie;

public class Main {
    public static void main(String[] args) {
        Cinema cinema = new Cinema("Cinema City");

        Movie m1 = new Movie("Shrek", 90, Movie.Genre.COMEDY);
        Movie m2 = new Movie("Titanic", 195, Movie.Genre.DRAMA);
        Movie m3 = new Movie(1, "Mystery Film", 110);
        Movie m4 = new Movie(2, "Old Movie", -5);

        cinema.addMovie(m1);
        cinema.addMovie(m2);
        cinema.addMovie(m3);
        cinema.addMovie(m4);

        System.out.println("=== All movies ===");
        cinema.toString();

        System.out.println("\nAverage duration: " + cinema.getAverageDuration());

        System.out.println("\n=== Search ===");
        Movie found = cinema.findMovie("titanic");
        if (found != null) {
            found.setDuration(200);
            System.out.println(found.getTitle());
            System.out.println(found);
        } else {
            System.out.println("Movie not found");
        }

        System.out.println("\n=== Negative duration ===");
        m2.setDuration(-30);
        System.out.println("Titanic duration: " + m2.getDuration());

        System.out.println("\n=== Reference check ===");
        m1.setDuration(100);
        Movie fromCinema = cinema.findMovie("Shrek");
        System.out.println("Original variable: " + m1.getDuration());
        System.out.println("Stored in cinema:  " + fromCinema.getDuration());
    }
}