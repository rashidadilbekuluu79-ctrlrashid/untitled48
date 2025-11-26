package comparator;

import model.Movie;

import java.time.LocalDate;
import java.util.Comparator;

public class ServiceComparatorMovieByYear implements Comparator<Movie> {
    @Override
    public int compare(Movie o1, Movie o2) {
        LocalDate year1 = o1.getYear();
        LocalDate year2 = o2.getYear();
        return year1.compareTo(year2);
    }
}
