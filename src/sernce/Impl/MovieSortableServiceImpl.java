package sernce.Impl;

import comparator.ServiceComparatorMovieByYear;
import comparator.ServiceComparatorProducerSort;
import database.Database;
import model.Movie;
import sernce.MovieSortableService;

import java.util.Collections;
import java.util.List;

public class MovieSortableServiceImpl implements MovieSortableService {
    @Override
    public void sortMovieByName(String ascOrDesc) {
        List<Movie> movies = Database.moviesDatabase;
        Collections.sort(movies);
    }

    @Override
    public void sortByYear(String ascOrDesc) {
        List<Movie> movies = Database.moviesDatabase;
        Collections.sort(movies, new ServiceComparatorMovieByYear());
    }

    @Override
    public void sortByProducer(String nameOrlastName) {
        List<Movie> movies = Database.moviesDatabase;
        Collections.sort(movies,new ServiceComparatorProducerSort());
    }
}
