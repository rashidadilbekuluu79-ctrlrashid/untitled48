import comparator.ServiceComparatorProducerSort;
import model.Movie;
import model.Producer;
import sernce.Impl.MovieFindableServiceImpl;
import sernce.MovieFindableService;

import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        MovieFindableService movieService = new MovieFindableServiceImpl();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("""
                    Выберите действие:
                    1. Найти фильм по названию
                    2. Найти фильм по актеру
                    3. Сортировать фильмы по продюсеру
                    4. Показать все фильмы
                    0. Выход
                    """);

            int choice = scanner.nextInt();
            scanner.nextLine(); // удаляем лишний Enter

            switch (choice) {

                case 1 -> {
                    System.out.println("Введите название фильма:");
                    String name = scanner.nextLine();
                    Movie movie = movieService.findMovieByFullNameOrPartName(name);
                    System.out.println(movie != null ? movie : "Фильм не найден!");
                }

                case 2 -> {
                    System.out.println("Введите имя актера:");
                    String actor = scanner.nextLine();
                    Movie movie = movieService.findMovieByActorName(actor);
                    System.out.println(movie != null ? movie : "Актер не найден!");
                }

                case 3 -> {
                    System.out.println("Сортировка по продюсеру...");
                    List<Movie> movies = movieService.getAllMovies();
                    Collections.sort(movies, new ServiceComparatorProducerSort());
                    for (Movie movie : movies) {
                        System.out.println(movie);
                    }
                }

                case 4 -> {
                    System.out.println("Все фильмы:");
                    for (Movie movie : movieService.getAllMovies()) {
                        System.out.println(movie);
                    }
                }

                case 0 -> {
                    running = false;
                    System.out.println("Выход...");
                }

                default -> System.out.println("Неверный выбор!");
            }
        }
    }
}

