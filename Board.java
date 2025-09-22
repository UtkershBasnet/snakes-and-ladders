import java.util.*;

public class Board {
    private final int size;
    private final Map<Integer, BoardEntity> entities; // For O(1) lookup
    
    public Board(int size) {
        this.size = size;
        this.entities = new HashMap<>();
        
        if (size == 100) {
            initializeDefaultEntities();
        }
    }
    
    private void initializeDefaultEntities() {
        // Default snakes
        addEntity(new Snake(99, 54));
        addEntity(new Snake(95, 67));
        addEntity(new Snake(88, 24));
        addEntity(new Snake(62, 19));
        addEntity(new Snake(17, 7));
        
        // Default ladders
        addEntity(new Ladder(4, 56));
        addEntity(new Ladder(12, 50));
        addEntity(new Ladder(22, 58));
        addEntity(new Ladder(41, 79));
    }
    
    public void addEntity(BoardEntity entity) {
        if (entity.getStartPosition() > size || entity.getStartPosition() < 1) {
            throw new IllegalArgumentException("Entity positions must be within board bounds!");
        }
        entities.put(entity.getStartPosition(), entity);
    }
    
    public BoardEntity findEntityAt(int position) {
        return entities.get(position);
    }
    
    public int getSize() {
        return size;
    }
    
    public int getWinningPosition() {
        return size;
    }

    public Map<Integer, BoardEntity> getEntities() {
        return Collections.unmodifiableMap(entities);
    }
}
