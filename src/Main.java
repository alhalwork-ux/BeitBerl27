import HW_30_11_26.Cinema;
import HW_30_11_26.Movie;
import HW_30_11_26.Screening;

public class Main {
    public static void main(String[] args) {
        Cinema cinema = new Cinema("Cinema City");

        Movie m1 = new Movie("Inception", 148, Movie.Genre.DRAMA);
        Movie m2 = new Movie("Superbad", 113, Movie.Genre.COMEDY);
        cinema.addMovie(m1);
        cinema.addMovie(m2);

        // 1. Three screenings: two of the same movie and one of another movie
        Screening s1 = new Screening(m1, "18:00");
        Screening s2 = new Screening(m1, "21:00", 5);
        Screening s3 = new Screening(m2, "20:00", 8);
        System.out.println("add s1: " + cinema.addScreening(s1));
        System.out.println("add s2: " + cinema.addScreening(s2));
        System.out.println("add s3: " + cinema.addScreening(s3));

        // 2. Reserve seat 1
        System.out.println("\ns1 reserve 1: " + s1.reserveSeat(1));        // true
        System.out.println("s1 reserve 1 again: " + s1.reserveSeat(1));    // false (already reserved)
        System.out.println("s2 reserve 1: " + s2.reserveSeat(1));          // true (different screening)

        // 3. Invalid seat numbers and cancellation
        System.out.println("\ns1 reserve 0: " + s1.reserveSeat(0));                      // false (invalid number)
        System.out.println("s2 reserve 6 (capacity 5): " + s2.reserveSeat(6));          // false (above capacity)
        System.out.println("s1 cancel 1: " + s1.cancelReservation(1));                  // true
        System.out.println("s1 cancel 1 again: " + s1.cancelReservation(1));            // false (already free)
        System.out.println("s1 available: " + s1.getAvailableSeats());                  // 10
        System.out.println("s2 available: " + s2.getAvailableSeats());                  // 4

        // 4. Find a screening by id and print its details and seats
        Screening found = cinema.findScreening(s2.getId());
        if (found != null) {
            System.out.println("\n" + found);
            found.printSeats();
        }

        // 5. Change the duration through one screening and check the others
        System.out.println("\nBefore: s1=" + s1.getMovie().getDuration()
                + ", s2=" + s2.getMovie().getDuration()
                + ", cinema=" + cinema.findMovie("Inception").getDuration());
        s1.getMovie().setDuration(200);
        System.out.println("After:  s1=" + s1.getMovie().getDuration()
                + ", s2=" + s2.getMovie().getDuration()
                + ", cinema=" + cinema.findMovie("Inception").getDuration());

        // 6. Remove the shared movie from the cinema
        System.out.println("\nremoveMovie: " + cinema.removeMovie(m1.getId()));        // true
        System.out.println("findMovie: " + cinema.findMovie("Inception"));             // null (removed from array)
        System.out.println("s1 movie: " + s1.getMovie());                              // still accessible
        System.out.println("s2 movie: " + s2.getMovie());                              // still accessible
    }
}