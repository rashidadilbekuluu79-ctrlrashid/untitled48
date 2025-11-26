package database;

import enum_Genre.Genre;
import model.Actor;
import model.Movie;
import model.Producer;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.LinkedList;

public class Database {

    public static LinkedList<Movie> moviesDatabase = new LinkedList<>();

    static {

        Producer producer1 = new Producer("James", "Cameron");
        Producer producer2 = new Producer("Christopher", "Nolan");
        Producer producer3 = new Producer("Peter", "Jackson");

        Actor actor1 = new Actor("Leonardo DiCaprio", "Main");
        Actor actor2 = new Actor("Kate Winslet", "Main");
        Actor actor3 = new Actor("Christian Bale", "Batman");
        Actor actor4 = new Actor("Elijah Wood", "Frodo");
        Actor actor5 = new Actor("Ian McKellen", "Gandalf");

        Movie movie1 = new Movie(
                "Titanic",
                LocalDate.of(1997, 1, 1),
                Genre.DRAMA,
                producer1,
                Arrays.asList(actor1, actor2)
        );

        Movie movie2 = new Movie(
                "The Dark Knight",
                LocalDate.of(2008, 1, 1),
                Genre.ACTION,
                producer2,
                Arrays.asList(actor3)
        );

        Movie movie3 = new Movie(
                "The Lord of the Rings",
                LocalDate.of(2001, 1, 1),
                Genre.FANTASY,
                producer3,
                Arrays.asList(actor4, actor5)
        );

        // Добавляем в базу
        moviesDatabase.add(movie1);
        moviesDatabase.add(movie2);
        moviesDatabase.add(movie3);
    }
}
