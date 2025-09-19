package antimomandorino;

import antimomandorino.entities.*;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;


public class Application {

    public static void main(String[] args) {

        Collection collection = new Collection();
        Scanner scanner = new Scanner(System.in);

        // Creazione di 10 videogiochi
        collection.addGame(new Videogame(1, "The Witcher 3", LocalDate.parse("2015-05-19"), 29.99, Platform.PC, 150, TypeOfVideogame.RPG));
        collection.addGame(new Videogame(2, "God of War Ragnarok", LocalDate.parse("2022-11-09"), 59.99, Platform.PS5, 40, TypeOfVideogame.AVVENTURA));
        collection.addGame(new Videogame(3, "Cyberpunk 2077", LocalDate.parse("2020-12-10"), 49.99, Platform.XBOX, 80, TypeOfVideogame.RPG));
        collection.addGame(new Videogame(4, "The Legend of Zelda", LocalDate.parse("2017-03-03"), 59.99, Platform.NINTENDO, 100, TypeOfVideogame.AVVENTURA));
        collection.addGame(new Videogame(5, "Minecraft", LocalDate.parse("2011-11-18"), 19.99, Platform.PC, 500, TypeOfVideogame.AVVENTURA));
        collection.addGame(new Videogame(6, "Elden Ring", LocalDate.parse("2022-02-25"), 69.99, Platform.PS5, 120, TypeOfVideogame.RPG));
        collection.addGame(new Videogame(7, "Red Dead Redemption 2", LocalDate.parse("2018-10-26"), 39.99, Platform.XBOX, 60, TypeOfVideogame.AZIONE));
        collection.addGame(new Videogame(8, "Stardew Valley", LocalDate.parse("2016-02-26"), 13.99, Platform.NINTENDO, 200, TypeOfVideogame.STRATEGIA));
        collection.addGame(new Videogame(9, "Civilization VI", LocalDate.parse("2016-10-21"), 29.99, Platform.PC, 300, TypeOfVideogame.STRATEGIA));
        collection.addGame(new Videogame(10, "Horizon Forbidden West", LocalDate.parse("2022-02-18"), 59.99, Platform.PS5, 50, TypeOfVideogame.AVVENTURA));

        // Creazione di 10 giochi da tavolo
        collection.addGame(new BoardGame(11, "Scacchi", LocalDate.parse("1800-01-01"), 15.00, 2, 60));
        collection.addGame(new BoardGame(12, "Risiko", LocalDate.parse("1959-01-01"), 30.50, 6, 120));
        collection.addGame(new BoardGame(13, "Monopoli", LocalDate.parse("1935-03-19"), 25.00, 8, 90));
        collection.addGame(new BoardGame(14, "Catan", LocalDate.parse("1995-01-01"), 35.00, 4, 75));
        collection.addGame(new BoardGame(15, "Ticket to Ride", LocalDate.parse("2004-01-01"), 45.00, 5, 60));
        collection.addGame(new BoardGame(16, "Dixit", LocalDate.parse("2008-01-01"), 28.00, 6, 30));
        collection.addGame(new BoardGame(17, "Carcassonne", LocalDate.parse("2000-01-01"), 22.50, 5, 45));
        collection.addGame(new BoardGame(18, "Nome in codice", LocalDate.parse("2015-01-01"), 18.99, 8, 15));
        collection.addGame(new BoardGame(19, "7 Wonders", LocalDate.parse("2010-01-01"), 42.00, 7, 30));
        collection.addGame(new BoardGame(20, "Bang!", LocalDate.parse("2002-01-01"), 20.00, 7, 40));

        System.out.println("20 giochi sono stati aggiunti alla collezione. Puoi ora usare le opzioni del menu per testare il programma.");

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Aggiungi un gioco");
            System.out.println("2. Cerca per ID");
            System.out.println("3. Cerca per Prezzo");
            System.out.println("4. Cerca per Giocatori");
            System.out.println("5. Elimina un gioco");
            System.out.println("6. Modifica dati gioco");
            System.out.println("7. Statistiche dei giochi");
            System.out.println("0. Esci");
            System.out.print("Scegli un'opzione: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        try {
                            int gameTypeChoice;
                            do {
                                System.out.println("Cosa vuoi aggiungere?");
                                System.out.println("1. Videogame");
                                System.out.println("2. Gioco da tavolo");
                                System.out.print("Scegli un'opzione: ");

                                if (scanner.hasNextInt()) {
                                    gameTypeChoice = scanner.nextInt();
                                } else {
                                    gameTypeChoice = 0;
                                    scanner.next();
                                }
                                scanner.nextLine();

                                if (gameTypeChoice != 1 && gameTypeChoice != 2) {
                                    System.out.println("Scelta non valida. Inserisci 1 o 2.");
                                }
                            } while (gameTypeChoice != 1 && gameTypeChoice != 2);

                            System.out.print("ID Gioco: ");
                            int idGame = scanner.nextInt();
                            scanner.nextLine();
                            System.out.print("Titolo: ");
                            String title = scanner.nextLine();

                            System.out.print("Anno di pubblicazione es:(YYYY-MM-DD): ");
                            String yearString = scanner.nextLine();
                            LocalDate yearOfPublication = LocalDate.parse(yearString);

                            System.out.print("Prezzo: ");
                            double price = scanner.nextDouble();
                            scanner.nextLine();

                            Game newGame = null;

                            if (gameTypeChoice == 1) {
                                System.out.print("Piattaforma (PC, PS5, XBOX, NINTENDO): ");
                                String platformString = scanner.nextLine().toUpperCase();
                                Platform platform = Platform.valueOf(platformString);
                                System.out.print("Durata del gioco (in ore): ");
                                int duration = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Tipo (AVVENTURA, RPG, STRATEGIA, AZIONE): ");
                                String typeString = scanner.nextLine().toUpperCase();
                                TypeOfVideogame type = TypeOfVideogame.valueOf(typeString);

                                newGame = new Videogame(idGame, title, yearOfPublication, price, platform, duration, type);

                            } else if (gameTypeChoice == 2) {
                                System.out.print("Numero di giocatori (2-10): ");
                                int numPlayers = scanner.nextInt();
                                scanner.nextLine();
                                if (numPlayers < 2 || numPlayers > 10) {
                                    throw new IllegalArgumentException("Errore: il numero di giocatori deve essere tra 2 e 10.");
                                }
                                System.out.print("Durata media partita (in minuti): ");
                                int avgDuration = scanner.nextInt();
                                scanner.nextLine();

                                newGame = new BoardGame(idGame, title, yearOfPublication, price, numPlayers, avgDuration);
                            }

                            if (newGame != null) {
                                collection.addGame(newGame);
                                System.out.println("Gioco aggiunto con successo!");
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Errore: input non valido. Assicurati di inserire il tipo di dato corretto.");
                            scanner.nextLine();
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        } catch (DateTimeParseException e) {
                            System.out.println("Errore: formato della data non valido. Usa il formato YYYY-MM-DD.");
                        }
                        break;
                    case 2:
                        try {
                            System.out.print("Inserisci l'ID del gioco da cercare: ");
                            int idToFind = scanner.nextInt();
                            scanner.nextLine();

                            Game foundGame = collection.findGameById(idToFind);

                            if (foundGame != null) {
                                System.out.println("--- Gioco trovato! ---");
                                System.out.println(foundGame);
                            } else {
                                System.out.println("Nessun gioco trovato con l'ID " + idToFind + ".");
                            }

                        } catch (InputMismatchException e) {
                            System.out.println("Errore: input non valido. Inserisci un numero intero per l'ID.");
                            scanner.nextLine();
                        }
                        break;


                    case 3:
                        try {
                            System.out.print("Inserisci il prezzo massimo: ");
                            double maxPrice = scanner.nextDouble();
                            scanner.nextLine();

                            List<Game> foundGames = collection.findGamesByPrice(maxPrice);

                            if (foundGames.isEmpty()) {
                                System.out.println("Nessun gioco trovato con un prezzo inferiore a " + maxPrice + "€.");
                            } else {
                                System.out.println("--- Giochi trovati con prezzo inferiore a " + maxPrice + "€ ---");
                                for (Game game : foundGames) {
                                    System.out.println(game);
                                }
                            }

                        } catch (InputMismatchException e) {
                            System.out.println("Errore: input non valido. Inserisci un numero per il prezzo.");
                            scanner.nextLine();
                        }
                        break;


                    case 4:
                        try {
                            System.out.print("Inserisci il numero minimo di giocatori: ");
                            int minPlayers = scanner.nextInt();
                            scanner.nextLine();

                            if (minPlayers < 2) {
                                System.out.println("Errore: Il numero minimo di giocatori deve essere almeno 2.");
                                break;
                            }

                            System.out.print("Inserisci il numero massimo di giocatori: ");
                            int maxPlayers = scanner.nextInt();
                            scanner.nextLine();

                            if (maxPlayers > 10) {
                                System.out.println("Errore: Il numero massimo di giocatori non può superare 10.");
                                break;
                            }

                            if (minPlayers > maxPlayers) {
                                System.out.println("Errore: Il numero minimo di giocatori non può essere superiore a quello massimo.");
                                break;
                            }

                            List<BoardGame> foundBoardGames = collection.findBoardGamesByPlayers(minPlayers, maxPlayers);

                            if (foundBoardGames.isEmpty()) {
                                System.out.println("Nessun gioco da tavolo trovato per un numero di giocatori tra " + minPlayers + " e " + maxPlayers + ".");
                            } else {
                                System.out.println("--- Giochi da tavolo trovati ---");
                                for (BoardGame boardGame : foundBoardGames) {
                                    System.out.println(boardGame);
                                }
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Errore: input non valido. Inserisci numeri interi.");
                            scanner.nextLine();
                        }
                        break;

                    case 5:
                        try {
                            System.out.print("Inserisci l'ID del gioco da eliminare: ");
                            int idToRemove = scanner.nextInt();
                            scanner.nextLine();

                            boolean removed = collection.removeGameById(idToRemove);

                            if (removed) {
                                System.out.println("Gioco con ID " + idToRemove + " eliminato con successo.");
                            } else {
                                System.out.println("Nessun gioco trovato con l'ID " + idToRemove + ".");
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Errore: input non valido. Inserisci un numero intero per l'ID.");
                            scanner.nextLine();
                        }
                        break;


                    case 6:
                        try {
                            System.out.print("Inserisci l'ID del gioco da modificare: ");
                            int idToUpdate = scanner.nextInt();
                            scanner.nextLine();

                            Game gameToUpdate = collection.findGameById(idToUpdate);

                            if (gameToUpdate == null) {
                                System.out.println("Nessun gioco trovato con l'ID " + idToUpdate + ". Impossibile modificare.");
                            } else {
                                System.out.println("--- Modifica dati per il gioco: " + gameToUpdate.getTitle() + " ---");

                                System.out.print("Nuovo titolo (" + gameToUpdate.getTitle() + "): ");
                                String newTitle = scanner.nextLine();
                                gameToUpdate.setTitle(newTitle);

                                System.out.print("Nuovo anno di pubblicazione (YYYY-MM-DD) (" + gameToUpdate.getYearOfPublication() + "): ");
                                String newYearString = scanner.nextLine();
                                try {
                                    gameToUpdate.setYearOfPublication(LocalDate.parse(newYearString));
                                } catch (DateTimeParseException e) {
                                    System.out.println("Formato data non valido, modifica annullata. Riprova.");
                                    break;
                                }

                                System.out.print("Nuovo prezzo (" + gameToUpdate.getPrice() + "): ");
                                double newPrice = scanner.nextDouble();
                                scanner.nextLine();
                                gameToUpdate.setPrice(newPrice);

                                if (gameToUpdate instanceof Videogame) {
                                    Videogame vgToUpdate = (Videogame) gameToUpdate;

                                    System.out.print("Nuova piattaforma (PC, PS5, XBOX, NINTENDO) (" + vgToUpdate.getPlatform() + "): ");
                                    String newPlatformString = scanner.nextLine().toUpperCase();
                                    vgToUpdate.setPlatform(Platform.valueOf(newPlatformString));

                                    System.out.print("Nuova durata del gioco (in ore) (" + vgToUpdate.getDurationGame() + "): ");
                                    int newDuration = scanner.nextInt();
                                    scanner.nextLine();
                                    vgToUpdate.setDurationGame(newDuration);

                                    System.out.print("Nuovo tipo di gioco (AVVENTURA, RPG, STRATEGIA, AZIONE) (" + vgToUpdate.getType() + "): ");
                                    String newTypeString = scanner.nextLine().toUpperCase();
                                    vgToUpdate.setType(TypeOfVideogame.valueOf(newTypeString));

                                } else if (gameToUpdate instanceof BoardGame) {
                                    BoardGame bgToUpdate = (BoardGame) gameToUpdate;

                                    System.out.print("Nuovo numero di giocatori (" + bgToUpdate.getNumberPlayers() + "): ");
                                    int newNumPlayers = scanner.nextInt();
                                    scanner.nextLine();
                                    bgToUpdate.setNumberPlayers(newNumPlayers);

                                    System.out.print("Nuova durata media partita (in minuti) (" + bgToUpdate.getDurationAverageMatch() + "): ");
                                    int newAvgDuration = scanner.nextInt();
                                    scanner.nextLine();
                                    bgToUpdate.setDurationAverageMatch(newAvgDuration);
                                }

                                System.out.println("Gioco con ID " + idToUpdate + " aggiornato con successo!");
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Errore: input non valido. Assicurati di inserire il tipo di dato corretto.");
                            scanner.nextLine();
                        } catch (IllegalArgumentException e) {
                            System.out.println("Errore nella modifica: " + e.getMessage());
                        }
                        break;


                    case 7:
                        System.out.println("--- Statistiche della collezione ---");
                        collection.printStatistics();
                        break;


                    case 0:
                        System.out.println("Programma terminato.");
                        scanner.close();
                        return;


                    default:
                        System.out.println("Opzione non valida. Riprova.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Input non valido. Inserisci un numero.");
                scanner.nextLine();
            }
        }
    }
}