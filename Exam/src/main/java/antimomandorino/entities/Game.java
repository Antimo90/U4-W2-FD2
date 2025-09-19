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


    public String getTitle() {
        return title;
    }

    public LocalDate getYearOfPublication() {
        return yearOfPublication;
    }

    public double getPrice() {
        return price;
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
