package antimomandorino.entities;

import java.time.LocalDate;

public class Videogame extends Game {

    //Attributi aggiuntivi per videogiochi
    private Platform platform;
    private int durationGame;
    private TypeOfVideogame type;

    //Costruttore
    public Videogame(int idGame, String title, LocalDate yearOfPublication, double price, Platform platform, int durationGame, TypeOfVideogame type) {
        super(idGame, title, yearOfPublication, price);
        this.platform = platform;
        this.durationGame = durationGame;
        this.type = type;

    }

    public Platform getPlatform() {
        return platform;
    }

    public void setPlatform(Platform platform) {
        this.platform = platform;
    }

    public int getDurationGame() {
        return durationGame;
    }

    public void setDurationGame(int durationGame) {
        this.durationGame = durationGame;
    }

    public TypeOfVideogame getType() {
        return type;
    }

    public void setType(TypeOfVideogame type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return super.toString() + " - Videogame{" +
                "platform=" + platform +
                ", durationGame=" + durationGame +
                ", type=" + type +
                '}';
    }
}
