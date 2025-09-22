import java.util.*;

public class Game {
    private final List<Player> players;
    private final Board board;
    private final Dice dice;
    private int currentPlayerIndex;
    private boolean isGameEnded;
    private Player winner;
    
    public Game(List<Player> players, Board board, Dice dice) {
        this.players = players;
        this.board = board;
        this.dice = dice;
        this.currentPlayerIndex = 0;
        this.isGameEnded = false;
    }
    
    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }
    
    public TurnResult playTurn() {
        if (isGameEnded) {
            return new TurnResult(getCurrentPlayer(), 0, "Game has already ended.");
        }
        
        Player currentPlayer = getCurrentPlayer();
        int diceRoll = dice.roll();
        int startPosition = currentPlayer.getPosition();
        int newPosition = startPosition + diceRoll;
        
        if (newPosition > board.getWinningPosition()) {
            // Overshoot rule
            switchToNextPlayer();
            return new TurnResult(currentPlayer, diceRoll, "overshot the board and couldn't move.");
        }
        
        currentPlayer.setPosition(newPosition);
        
        BoardEntity entity = board.findEntityAt(newPosition);
        if (entity != null) {
            currentPlayer.setPosition(entity.getEndPosition());
            String message = entity.getActionMessage();
            checkWinCondition(currentPlayer);
            switchToNextPlayer();
            return new TurnResult(currentPlayer, diceRoll, message);
        }
        
        checkWinCondition(currentPlayer);
        switchToNextPlayer();
        return new TurnResult(currentPlayer, diceRoll, "moved from " + startPosition + " to " + newPosition);
    }
    
    private void checkWinCondition(Player player) {
        if (player.getPosition() == board.getWinningPosition()) {
            this.winner = player;
            this.isGameEnded = true;
            player.setWinner(true);
        }
    }
    
    private void switchToNextPlayer() {
        if (!isGameEnded) {
            currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
        }
    }
    
    // Getters for state
    public List<Player> getPlayers() { return Collections.unmodifiableList(players); }
    public Board getBoard() { return board; }
    public boolean isGameEnded() { return isGameEnded; }
    public Optional<Player> getWinner() { return Optional.ofNullable(winner); }
}

// A simple data class to hold the result of a turn
class TurnResult {
    public final Player player;
    public final int diceRoll;
    public final String message;
    
    public TurnResult(Player player, int diceRoll, String message) {
        this.player = player;
        this.diceRoll = diceRoll;
        this.message = message;
    }
}