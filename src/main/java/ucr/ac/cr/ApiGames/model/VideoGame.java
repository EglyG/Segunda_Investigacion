package ucr.ac.cr.ApiGames.model;

public class VideoGame {
    private Integer id;
    private String title;
    private String genre;
    private Double price;


    public VideoGame() {
    }

    public VideoGame(Integer id, String title, String genre, Double price) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.price = price;

    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "VideoGame{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", genre='" + genre + '\'' +
                ", price=" + price +
                '}';
    }
}
