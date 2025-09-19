package antimomandorino.entities;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Collection {
    private List<Game> games;

    public Collection() {
        this.games = new ArrayList<>();

    }


    //Aggiungi gioco
    public void addGame(Game newGame) throws IllegalArgumentException {
        boolean idExists = games.stream()
                .anyMatch(game -> game.getIdGame() == newGame.getIdGame());

        if (idExists) {
            throw new IllegalArgumentException("Errore: un gioco con lo stesso ID esiste già");
        }
        games.add(newGame);
    }

    //Trova un gioco con id
    public Game findGameById(int id) {
        return games.stream()
                .filter(game -> game.getIdGame() == id).findFirst().orElse(null);
    }


    //Cerca un gioco tramite prezzo
    public List<Game> findGamesByPrice(double maxPrice) {
        return games.stream().filter(game -> game.getPrice() < maxPrice)
                .collect(Collectors.toList());
    }


    //Cerca un gioco tramite giocatori
    public List<BoardGame> findBoardGamesByPlayers(int minPlayers, int maxPlayers) {
        return games.stream().filter(game -> game instanceof BoardGame)
                .map(game -> (BoardGame) game)
                .filter(boardGame -> boardGame.getNumberPlayers() >= minPlayers && boardGame.getNumberPlayers() <= maxPlayers)
                .collect(Collectors.toList());
    }

    //Rimozione di un elemento
    public boolean removeGameById(int id) {
        return games.removeIf(game -> game.getIdGame() == id);

    }

    //Aggiornamento di un elemento esistente
    public void updateGame(int id, Game updatedGame) throws IllegalArgumentException {
        Game existingGame = findGameById(id);
        if (existingGame != null) {

            existingGame.setTitle(updatedGame.getTitle());
            existingGame.setYearOfPublication(updatedGame.getYearOfPublication());
            existingGame.setPrice(updatedGame.getPrice());

            
            if (existingGame instanceof Videogame && updatedGame instanceof Videogame) {
                Videogame existingAsVideogame = (Videogame) existingGame;
                Videogame updatedAsVideogame = (Videogame) updatedGame;

                existingAsVideogame.setPlatform(updatedAsVideogame.getPlatform());
                existingAsVideogame.setDurationGame(updatedAsVideogame.getDurationGame());
                existingAsVideogame.setType(updatedAsVideogame.getType());

            } else if (existingGame instanceof BoardGame && updatedGame instanceof BoardGame) {
                BoardGame existingAsBoardGame = (BoardGame) existingGame;
                BoardGame updatedAsBoardGame = (BoardGame) updatedGame;

                existingAsBoardGame.setNumberPlayers(updatedAsBoardGame.getNumberPlayers());
                existingAsBoardGame.setDurationAverageMatch(updatedAsBoardGame.getDurationAverageMatch());
            }
        } else {
            throw new IllegalArgumentException("Errore: nessun gioco trovato con l'ID specificato.");
        }
    }

    //Statistiche della collezione di giochi
    public void printStatistics() {
        long totalGames = games.size();
        long totalVideogames = games.stream().filter(game -> game instanceof Videogame).count();
        long totalBoardGames = games.stream().filter(game -> game instanceof BoardGame).count();

        double averagePrice = games.stream()
                .mapToDouble(game -> game.getPrice()).average().orElse(0.0);

        Game mostExpensiveGame = games.stream()
                .max((g1, g2) -> Double.compare(g1.getPrice(), g2.getPrice()))
                .orElse(null);


        System.out.println("Numero totale di giochi: " + totalGames);
        System.out.println("Numero di videogiochi: " + totalVideogames);
        System.out.println("Numero di giochi da tavolo: " + totalBoardGames);
        System.out.println("Prezzo medio di tutti i giochi: " + String.format("%.2f", averagePrice) + "€");
        System.out.println("Gioco più costoso: " + (mostExpensiveGame != null ? mostExpensiveGame.getTitle() : "Nullo"));

    }
}
