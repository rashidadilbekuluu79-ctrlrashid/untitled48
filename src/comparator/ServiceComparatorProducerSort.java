package comparator;

import model.Movie;
import model.Producer;

import java.util.Comparator;

public class ServiceComparatorProducerSort implements Comparator<Movie> {
    @Override
    public int compare(Movie o1, Movie o2) {

        String name =(o1.getProducer() != null &&
                o1.getProducer().getFirstName() != null) ? o1.getProducer().getFirstName() : " Ошыпка продюсера не найден";
        String name2 =(o2.getProducer() != null &&
                o2.getProducer().getFirstName() != null) ? o2.getProducer().getFirstName() : " Ошыпка продюсера не найден";
        return name.compareTo(name2);
    }
}
