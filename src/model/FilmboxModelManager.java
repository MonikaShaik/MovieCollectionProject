package model;

import utils.MyFileHandler;

import java.util.ArrayList;

/**
 * Model manager providing a single access point to the model of the Filmbox
 * application. The class keeps the collector's movies and the available genres,
 * and offers methods for adding, removing, editing, filtering and searching
 * movies, as well as for saving the movies to file.
 * @author Anna Matviienko
 * @version 1.0
 */
public class FilmboxModelManager
{
    private ArrayList<Movie> movies;
    private ArrayList<Genre> genres;
    private model.Collector collector;
    private MyFileHandler fileHandler;

    /**
     * 1-argument constructor initializing the model manager with the collector.
     * Creates empty lists of movies and genres
     * and a file handler used for saving.
     * @param collector the collector who owns the movie collection
     */
    public FilmboxModelManager(model.Collector collector) {
        this.collector = collector;
        movies = new ArrayList<Movie>();
        genres = new ArrayList<Genre>();
        fileHandler = new MyFileHandler();
    }

    /**
     * Adds a movie to the collection.
     * @param movie the movie to add to the collection
     */
    public void addMovie(Movie movie) {
        movies.add(movie);
    }

    /**
     * Adds a genre to the list of available genres. The genre is only added
     * if an equal genre is not already in the list.
     * @param genre the name of the genre to add
     */
    public void addGenre(String genre) {
        Genre newGenre = new Genre(genre);

        if (!genres.contains(newGenre)) {
            genres.add(newGenre);
        }
    }

    /**
     * Gets the movie at the given position in the collection.
     * @param index the position of the movie in the collection
     * @return the movie at the given index
     * @throws IndexOutOfBoundsException if the index is negative or not less
     *         than the number of movies in the collection
     */
    public Movie getMovie(int index) {
        if (index < 0 || index >= movies.size()) {
            throw new IndexOutOfBoundsException(
                "Movie index " + index + " is out of range. The collection contains "
                    + movies.size() + " movies.");
        }
        return movies.get(index);
    }

    /**
     * Removes a movie from the collection. If the movie is not in the
     * collection, nothing happens.
     * @param movie the movie to remove from the collection
     */
    public void removeMovie(Movie movie) {
        movies.remove(movie);
    }

    /**
     * Replaces an existing movie in the collection with an edited version,
     * keeping its position in the collection. If oldMovie is not in the
     * collection, nothing happens.
     * @param oldMovie the movie currently in the collection
     * @param newMovie the movie to replace oldMovie with
     */
    public void editMovie(Movie oldMovie, Movie newMovie) {
        int index = movies.indexOf(oldMovie);

        if (index != -1) {
            movies.set(index, newMovie);
        }
    }

    /**
     * Gets all movies in the collection. A copy of the list is returned, so
     * changes to the returned list do not affect the collection.
     * @return a new list containing all movies in the collection
     */
    public ArrayList<Movie> getAllMovies() {
        return new ArrayList<>(movies);
    }

    /**
     * Gets all movies with the given status, for example Watched or WantToWatch.
     * @param status the status the movies must have
     * @return a list of the movies with the given status, empty if there are none
     */
    public ArrayList<Movie> filterByStatus(Status status) {
        ArrayList<Movie> result = new ArrayList<>();

        for (Movie movie : movies) {
            if (movie.getStatus().equals(status)) {
                result.add(movie);
            }
        }

        return result;
    }

    /**
     * Gets all movies that have the given genre. A movie can have several
     * genres and is included if the given genre is one of them.
     * @param genre the genre the movies must have
     * @return a list of the movies with the given genre, empty if there are none
     */
    public ArrayList<Movie> filterByGenre(Genre genre) {
        ArrayList<Movie> result = new ArrayList<>();

        for (Movie movie : movies) {
            if (movie.getGenres().contains(genre)) {
                result.add(movie);
            }
        }

        return result;
    }

    /**
     * Finds all movies released in the given year.
     * @param year the release year to filter by
     * @return a new list of the movies with the given release year,
     * or an empty list if there are none
     */
    public ArrayList<Movie> filterByYear(int year)
    {
        ArrayList<Movie> result = new ArrayList<Movie>();

        for (int i = 0; i < movies.size(); i++)
        {
            if (movies.get(i).getReleaseYear() == year)
            {
                result.add(movies.get(i));
            }
        }

        return result;
    }

    /**
     * Searches the collection for movies whose title contains the given text.
     * The search is not case-sensitive and also matches parts of a title with
     * minimum 2 chars.
     * @param title the text to search for in the movie titles
     * @return a list of the movies with a matching title, empty if there are none
     */
    public ArrayList<Movie> searchByTitle(String title) {
        ArrayList<Movie> result = new ArrayList<>();
        if (title.length() >= 2)
        {
            for (Movie movie : movies)
            {
                if (movie.getTitle().toLowerCase()
                    .contains(title.toLowerCase()))
                {
                    result.add(movie);
                }
            }
        }
        return result;
    }

    /**
     * Searches the collection for movies whose director's name contains the
     * given text. The search is not case-sensitive and also matches parts of
     * a name with minimum 2 chars.
     * @param director the text to search for in the director's names
     * @return a list of the movies with a matching director, empty if there are none
     */
    public ArrayList<Movie> searchByDirector(String director) {
        ArrayList<Movie> result = new ArrayList<>();
        if (director.length() >= 2)
        {
            for (Movie movie : movies)
            {
                if (movie.getDirector().getDirector().toLowerCase()
                    .contains(director.toLowerCase()))
                {
                    result.add(movie);
                }
            }
        }
        return result;
    }

    /**
     * Gets the collector who owns the movie collection.
     * @return the collector
     */
    public model.Collector getCollector() {
        return collector;
    }

    /**
     * Gets all available genres. A copy of the list is returned, so changes
     * to the returned list do not affect the genres in the model.
     * @return a new list containing all available genres
     */
    public ArrayList<Genre> getAllGenres() {
        return new ArrayList<>(genres);
    }

    /**
     * Loads the movies from file using the file handler and rebuilds the list
     * of available genres from them. The current collection is replaced by the
     * loaded movies. If the file does not exist or cannot be read, the
     * collection is empty.
     */
    public void load()
    {
        ArrayList<Movie> loaded = fileHandler.loadMovies();

        if (loaded != null)
        {
            movies = loaded;
            genres.clear();

            for (int i = 0; i < movies.size(); i++)
            {
                ArrayList<Genre> movieGenres = movies.get(i).getGenres().getGenres();

                for (int j = 0; j < movieGenres.size(); j++)
                {
                    addGenre(movieGenres.get(j).getGenreName());
                }
            }
        }
    }


    /**
     * Saves all movies in the collection to file using the file handler.
     */
    public void save()
    {
        fileHandler.saveMovies(movies);
    }

}