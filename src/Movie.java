/**
 * Movie class to represent each watchlist entry
 */
public class Movie {
    private int id;
    private String title;
    private String genre;
    private String status;
    private String dateAdded;

    // Constructor for new movies (without ID)
    public Movie(String title, String genre, String status) {
        this.title = title;
        this.genre = genre;
        this.status = status;
    }

    // Constructor for existing movies (with ID from database)
    public Movie(int id, String title, String genre, String status, String dateAdded) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.status = status;
        this.dateAdded = dateAdded;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public String getStatus() {
        return status;
    }

    public String getDateAdded() {
        return dateAdded;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setDateAdded(String dateAdded) {
        this.dateAdded = dateAdded;
    }

    @Override
    public String toString() {
        return String.format("Movie{id=%d, title='%s', genre='%s', status='%s', dateAdded='%s'}",
                id, title, genre, status, dateAdded);
    }
}
