package sernce.Impl;

import database.Database;
import enum_Genre.Genre;
import model.Actor;
import model.Movie;
import model.Producer;
import sernce.MovieFindableService;

import javax.management.relation.Role;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

public class MovieFindableServiceImpl implements MovieFindableService {
    @Override
    public List<Movie> getAllMovies() {
        return Database.moviesDatabase;
    }

    @Override
    public Movie findMovieByFullNameOrPartName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return null;
        }
        String searchName = name.toLowerCase();
        List<Movie> allMovies = Database.moviesDatabase;
        for (Movie movie : allMovies) {
            String movieTitle = movie.getName();
            if (movieTitle != null) {
                if (movieTitle.toLowerCase().contains(searchName)) {
                    return movie;
                }
            }
        }
        return null;
    }

    @Override
    public Movie findMovieByActorName(String actorName) {
        if (actorName == null || actorName.trim().isEmpty()) {
            return null;
        }
        String searchName = actorName.toLowerCase();
        List<Movie> allMovies = Database.moviesDatabase;
        for (Movie movie : allMovies) {
            List<Actor> actors = movie.getActors();
            if (actors == null) {
                continue;
            }
            for (Actor actor : actors) {
                if (actor != null && actor.getActorFullName() != null) {
                    if (actor.getActorFullName().toLowerCase().contains(searchName)) {
                        return movie;
                    }
                }
            }
        }
        return null;
    }

    @Override
    public Movie findMovieByYear(LocalDate year) {
        if (year == null) {
            return null;
        }
        List<Movie> allMovies = Database.moviesDatabase;
        for (Movie movie : allMovies) {
            LocalDate movieYear = movie.getYear();
            if (movieYear != null) {
                if (movieYear.equals(year)) {
                    return movie;
                }
            }
        }
        return null;
    }

    @Override
    public Movie findMovieByProducer(String producerFullName) {
        if (producerFullName == null || producerFullName.trim().isEmpty()) {
            return null;
        }
        String searchName = producerFullName.toLowerCase();
        List<Movie> allMovies = Database.moviesDatabase;
        for (Movie movie : allMovies) {
            Producer producer = movie.getProducer();
            if (producer == null) {
                continue;
            }
            String movieProducerName = producer.getFirstName();
            if (movieProducerName.toLowerCase().equals(searchName)) {
                return movie;
            }
        }
        return null;
    }

    @Override
    public Movie findMovieByGenre(Genre genre) {
        if (genre == null) {
            return null;
        }
        List<Movie> allMovie = Database.moviesDatabase;
        for (Movie movie : allMovie) {
            if (movie != null) {
                Genre movieGenre = movie.getGenre();
                if (movieGenre != null && movieGenre.equals(genre)) {
                    return movie;
                }
            }
        }
        return null;
    }

    @Override
    public Movie findMovieByRole(String role) {
        if (role == null ||role.trim().isEmpty()){
            return null;
        }
        String searchName = role.toLowerCase();
        List<Movie> allMovies = Database.moviesDatabase;
        for (Movie movie : allMovies){
            List<Actor> actors = movie.getActors();
            if (actors==null){
                continue;
            }
            for (Actor actor: actors){
                if (actor != null && actor.getRole() != null){
                    String actorRole = actor.getRole();
                    if (actorRole.toLowerCase().equals(searchName)) {
                        return movie;
                    }
                }
            }
        }
            return null;
    }
}
