package systems.helius.reflet.accessors;

import org.jspecify.annotations.Nullable;

/**
 * A pointer to a value, its holder, and what holds it.
 * @implSpec Implementations must implement equals and hashCode such that value and holders must be compared by identity.
 * @param <T> the type of the value
 */
public interface Pointer<T> {
    /**
     * Get the value that this pointer points to.
     * @return the value that this pointer points to. May be null if the pointer points to null.
     */
    @Nullable T get();

    /**
     * Get the object that holds the value that this pointer points to.
     * @return the object that holds the value that this pointer points to.
     */
    Object getHolder();

    /**
     * Check if the value that this pointer points to is writable.
     * @return true if the value is writable, false otherwise.
     */
    boolean isWritable();

    /**
     * Set the value that this pointer points to.
     * @param value the value to set. May be null.
     * @throws UnsupportedOperationException if the value is not writable.
     */
    void set(@Nullable T value);
}
