package antimomandorino.entities;

import java.time.LocalDate;

public abstract class Game {

    //Attributi
    private int idGame;
    private String title;
    private LocalDate yearOfPublication;
    private double price;

    //Costruttore
    public Game(int idGame, String title, LocalDate yearOfPublication, double price) {
        this.idGame = idGame;
        this.title = title;
        this.yearOfPublication = yearOfPublication;
        this.price = price;

    }

    public int getIdGame() {
        return idGame;
    }

    public void setIdGame(int idGame) {
        this.idGame = idGame;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getYearOfPublication() {
        return yearOfPublication;
    }

    public void setYearOfPublication(LocalDate yearOfPublication) {
        this.yearOfPublication = yearOfPublication;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Game{" +
                "idGame=" + idGame +
                ", title='" + title + '\'' +
                ", yearOfPublication=" + yearOfPublication +
                ", price=" + price +
                '}';
    }
}
