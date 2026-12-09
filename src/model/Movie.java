package model;

import java.io.Serializable;
/**
 * A class representing a movie with a title, release year, genres,
 * director, and watch status.
 * @author Diya Gnanasambandam
 * @version 1.0
 */
public class Movie implements Serializable
{
  private String title;
  private Year releaseYear;
  private GenreList genres;
  private Director director;
  private Status status = new Status();

  /**
   * Two-argument constructor setting the release year and title.
   * The movie starts with a watch status of NotWatched.
   * @param releaseYear the movie's release year
   * @param title the movie's title
   */
  public Movie(Year releaseYear, String title)
  {
    this.title = title;
    this.releaseYear = releaseYear;
    this.genres = new GenreList(); // ask allen
    this.director = new Director();
  }

  /**
   * Gets the movie's title.
   * @return the movie's title
   */
  public String getTitle()
  {
    return title;
  }

  /**
   * Sets the movie's title.
   * @param title the movie's new title
   */
  public void setTitle(String title)
  {
    this.title = title;
  }

  /**
   * Gets the movie's release year.
   * @return the movie's release year as an integer
   */
  public int getReleaseYear()
  {
    return releaseYear.getYear();
  }

  /**
   * Sets the movie's release year.
   * @param year the movie's new release year
   */
  public void setReleaseYear(int year)
  {
    releaseYear.setYear(year);
  }

  /**
   * Adds a genre to the movie's genre list.
   * @param genre the genre to add
   */
  public void addGenre(Genre genre)
  {
    genres.addGenre(genre);
  }

  /**
   * Gets the movie's genre list.
   * @return the movie's genre list
   */
  public GenreList getGenres()
  {
    return genres;
  }

  /**
   * Gets the movie's director.
   * @return the movie's director
   */
  public Director getDirector()
  {
    return director;
  }


  /**
   * Sets the movie's director.
   * @param director the movie's new director
   */
  public void setDirector(Director director)
  {
    this.director = director;
  }


  /**
   * Gets the movie's watch status.
   * @return the movie's current Status object
   */
  public Status getStatus()
  {
    return status;
  }

  /**
   * Sets the movie's watch status.
   * @param status the movie's new Status object
   */
  public void setStatus(Status status)
  {
    this.status = status;
  }

  /**
   * Creates a new movie with the same title and a shared release year object.
   * The new movie gets a new genre list, a new director, and a status of NotWatched.
   * @return the new Movie object
   */
  public Movie copy()
  {
    return new Movie(releaseYear, title);
  }

  /**
   * Compares the release year, title, genres, director, and status of two movies.
   * @param obj the object to compare with
   * @return true if the given object is equal to this movie, otherwise false
   */
  public boolean equals(Object obj)
  {
    if (this == obj)
    {
      return true;
    }
    if (obj == null || getClass() != obj.getClass())
    {
      return false;
    }

    Movie other = (Movie) obj;
    return getReleaseYear() == other.getReleaseYear()
        && title.equals(other.title)
        && genres.equals(other.genres)
        && director.equals(other.director)
        && status.equals(other.status);
  }

  /**
   * Returns a string representation of the movie.
   * @return a string containing the title, release year, genres, director, and status
   */
  public String toString()
  {
    return "Movie{title='" + title + '\''
        + ", releaseYear=" + releaseYear.copy()
        + ", genres=" + genres
        + ", director=" + director
        + ", status=" + status
        + '}';
  }
}