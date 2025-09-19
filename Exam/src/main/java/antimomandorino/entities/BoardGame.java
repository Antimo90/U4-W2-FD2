package antimomandorino.entities;

import java.time.LocalDate;

public class BoardGame extends Game {

    //Attributi aggiuntivi per giochida tavolo
    private int numberPlayers;
    private int durationAverageMatch;

    public BoardGame(int idGame, String title, LocalDate yearOfPublication, double price, int numberPlayers, int durationAverageMatch) {
        super(idGame, title, yearOfPublication, price);
        this.numberPlayers = numberPlayers;
        this.durationAverageMatch = durationAverageMatch;

    }

    public int getNumberPlayers() {
        return numberPlayers;
    }

    public void setNumberPlayers(int numberPlayers) {
        this.numberPlayers = numberPlayers;
    }

    public int getDurationAverageMatch() {
        return durationAverageMatch;
    }

    public void setDurationAverageMatch(int durationAverageMatch) {
        this.durationAverageMatch = durationAverageMatch;
    }

    @Override
    public String toString() {
        return super.toString() + "BoardGame{" +
                "numberPlayers=" + numberPlayers +
                ", durationAverageMatch=" + durationAverageMatch +
                '}';
    }
}
