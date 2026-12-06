package HW_30_11_26;
import HW_30_11_26.Movie.Genre;

public class Cinema {
    private String name;
    private final int movie_counts = 10;
    private static int count_index = 0;
    private Movie[] movies = new Movie[movie_counts];

    public Cinema(){
        this("");
    }
    public Cinema(String name){
        this. name = name;
    }

    public boolean addMovie(Movie movie){
        if (count_index == movie_counts || movie == null)
            return false;

        movies[count_index++] = movie;
        return true;
    }

    public Movie findMovie(String title){
        int i = 0;
        Movie m = new Movie();
        boolean found = false;
        while(i < count_index){
            if (movies[i].getTitle().equalsIgnoreCase(title)){
                return movies[i];
            }
            i++;
        }
        return null;
    }

    public double getAverageDuration(){
        if (count_index == 0)
            return 0;

        double sum = 0;
        for(int i = 0; i < count_index; i++)
            sum += movies[i].getDuration();

        return sum / count_index ;
    }

    public void printMovies(){
        for(int i = 0; i < movies.length; i++)
            System.out.println(this.movies[i].getTitle());
    }

    public void printMovies(Genre genre){
        for(int i = 0; i < movies.length; i++)
            if(movies[i].getGenre() == genre)
                System.out.println(this.movies[i].getTitle());
    }
}