package model;

import utils.MyFileHandler;

import java.util.ArrayList;

public class FilmboxModelManager
{


    // ATTRIBUTES

    private ArrayList<Movie> movies;
    private ArrayList<Genre> genres;
    private model.Collector collector;
    private MyFileHandler fileHandler;

    // CONSTRUCTOR

    public FilmboxModelManager(model.Collector collector) {
        this.collector = collector;
        movies = new ArrayList<Movie>();
        genres = new ArrayList<Genre>();
        fileHandler = new MyFileHandler();
    }

    // ADD MOVIE

    public void addMovie(Movie movie) {
        movies.add(movie);
    }

    // ADD GENRE

    public void addGenre(String genre) {
        Genre newGenre = new Genre(genre);

        if (!genres.contains(newGenre)) {
            genres.add(newGenre);
        }
    }

    // GET MOVIE

    public Movie getMovie(int index) {
        return movies.get(index);
    }

    // REMOVE MOVIE

    public void removeMovie(Movie movie) {
        movies.remove(movie);
    }

    // EDIT MOVIE

    public void editMovie(Movie oldMovie, Movie newMovie) {
        int index = movies.indexOf(oldMovie);

        if (index != -1) {
            movies.set(index, newMovie);
        }
    }

    // GET ALL MOVIES

    public ArrayList<Movie> getAllMovies() {
        return new ArrayList<>(movies);
    }

    // FILTER BY STATUS

    public ArrayList<Movie> filterByStatus(Status status) {
        ArrayList<Movie> result = new ArrayList<>();

        for (Movie movie : movies) {
            if (movie.getStatus().equals(status)) {
                result.add(movie);
            }
        }

        return result;
    }

    // FILTER BY GENRE

    public ArrayList<Movie> filterByGenre(Genre genre) {
        ArrayList<Movie> result = new ArrayList<>();

        for (Movie movie : movies) {
            if (movie.getGenres().contains(genre)) {
                result.add(movie);
            }
        }

        return result;
    }

    // SEARCH BY TITLE

    public ArrayList<Movie> searchByTitle(String title) {
        ArrayList<Movie> result = new ArrayList<>();

        for (Movie movie : movies) {
            if (movie.getTitle().toLowerCase()
                    .contains(title.toLowerCase())) {
                result.add(movie);
            }
        }

        return result;
    }

    // SEARCH BY DIRECTOR

    public ArrayList<Movie> searchByDirector(String director) {
        ArrayList<Movie> result = new ArrayList<>();

        for (Movie movie : movies) {
            if (movie.getDirector().getDirector().toLowerCase()
                    .contains(director.toLowerCase())) {
                result.add(movie);
            }
        }

        return result;
    }

    // GET COLLECTOR

    public model.Collector getCollector() {
        return collector;
    }

    // GET ALL GENRES

    public ArrayList<Genre> getAllGenres() {
        return new ArrayList<>(genres);
    }

    // SAVE MOVIES

    public void save()
    {
        fileHandler.saveMovies(movies);
    }

}
