import java.util.*;

public class GameConsole {
    private static final Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("🎲 Welcome to Snake and Ladders! 🎲");
        System.out.println("========================================");
        
        try {
            List<Player> players = createPlayers();
            Board board = createBoard();
            Dice dice = new Dice(); // Can be customized too
            
            Game game = new Game(players, board, dice);
            runGameLoop(game);
            
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
    
    private static void runGameLoop(Game game) {
        while (!game.isGameEnded()) {
            Player currentPlayer = game.getCurrentPlayer();
            System.out.println("\n" + "=".repeat(50));
            System.out.println(currentPlayer.getName() + "'s turn! (Position: " + currentPlayer.getPosition() + ")");
            System.out.print("Press Enter to roll dice...");
            scanner.nextLine();
            
            TurnResult result = game.playTurn();
            
            System.out.println(result.player.getName() + " rolled a " + result.diceRoll + " and " + result.message);
            
            displayBoard(game.getBoard(), game.getPlayers());
        }
        
        System.out.println("\n🎉 GAME OVER! 🎉");
        game.getWinner().ifPresent(winner -> System.out.println(winner.getName() + " has won the game!"));
    }
    
    private static List<Player> createPlayers() {
        System.out.print("Enter number of players (2-4): ");
        int numPlayers = Integer.parseInt(scanner.nextLine());
        List<Player> players = new ArrayList<>();
        char[] symbols = {'A', 'B', 'C', 'D'};
        
        for (int i = 0; i < numPlayers; i++) {
            System.out.print("Enter name for Player " + (i + 1) + ": ");
            String name = scanner.nextLine();
            players.add(new Player(name, symbols[i]));
        }
        return players;
    }
    
    private static Board createBoard() {
        // For simplicity, we use the standard 100-cell board.
        // Custom board creation logic could be added here.
        return new Board(100);
    }
    
    private static void displayBoard(Board board, List<Player> players) {
        if (board.getSize() != 100) return; // Only display for standard board
        
        System.out.println("\n--- Board Status ---");
        Map<Integer, List<Character>> playerPositions = new HashMap<>();
        for (Player p : players) {
            playerPositions.computeIfAbsent(p.getPosition(), k -> new ArrayList<>()).add(p.getSymbol());
        }
        
        for (int i = 100; i >= 1; i--) {
            if (i % 10 == 0) System.out.println();
            
            String cell = String.format("%4d", i);
            BoardEntity entity = board.findEntityAt(i);
            
            if (entity instanceof Snake) cell = " 🐍 S";
            if (entity instanceof Ladder) cell = " 🪜 L";
            if (playerPositions.containsKey(i)) {
                cell = " " + playerPositions.get(i).toString();
            }
            
            System.out.print(cell);
        }
        System.out.println("\n--------------------");
    }
}