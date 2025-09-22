public class Snake implements BoardEntity {
    private final int head;
    private final int tail;
    
    public Snake(int head, int tail) {
        if (head <= tail) {
            throw new IllegalArgumentException("Snake head must be at a higher position than tail!");
        }
        this.head = head;
        this.tail = tail;
    }
    
    @Override
    public int getStartPosition() {
        return head;
    }
    
    @Override
    public int getEndPosition() {
        return tail;
    }
    
    @Override
    public String getActionMessage() {
        return "🐍 Oh no! A snake slides you down from " + head + " to " + tail + "!";
    }
    
    // toString, equals, and hashCode methods can remain the same
    @Override
    public String toString() {
        return "Snake(" + head + "→" + tail + ")";
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Snake snake = (Snake) obj;
        return head == snake.head && tail == snake.tail;
    }
    
    @Override
    public int hashCode() {
        return head * 31 + tail;
    }
}