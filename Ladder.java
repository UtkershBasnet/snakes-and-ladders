public class Ladder implements BoardEntity {
    private final int bottom;
    private final int top;
    
    public Ladder(int bottom, int top) {
        if (bottom >= top) {
            throw new IllegalArgumentException("Ladder bottom must be at a lower position than top!");
        }
        this.bottom = bottom;
        this.top = top;
    }
    
    @Override
    public int getStartPosition() {
        return bottom;
    }
    
    @Override
    public int getEndPosition() {
        return top;
    }
    
    @Override
    public String getActionMessage() {
        return "🪜 Wow! A ladder helps you climb from " + bottom + " to " + top + "!";
    }
    
    // toString, equals, and hashCode methods can remain the same
    @Override
    public String toString() {
        return "Ladder(" + bottom + "→" + top + ")";
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Ladder ladder = (Ladder) obj;
        return bottom == ladder.bottom && top == ladder.top;
    }
    
    @Override
    public int hashCode() {
        return bottom * 31 + top;
    }
}
