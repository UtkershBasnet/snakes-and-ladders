public interface BoardEntity {
    /**
     * The position where this entity starts and has an effect.
     * For a snake, this is the head. For a ladder, this is the bottom.
     * @return The starting position of the entity.
     */
    int getStartPosition();
    
    /**
     * The position where this entity ends, moving the player to it.
     * For a snake, this is the tail. For a ladder, this is the top.
     * @return The ending position of the entity.
     */
    int getEndPosition();
    
    /**
     * A message describing the action of this entity.
     * e.g., "Oh no! A snake!" or "Wow! A ladder!"
     * @return The action message.
     */
    String getActionMessage();
}