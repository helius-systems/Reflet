package systems.helius.reflet;

import java.lang.reflect.Field;

/**
 * Condition to accept a value and its holders during an inspection.
 * @param <T>
 */
@FunctionalInterface
public interface PointerPredicate<T> {
    /**
     * Determine whether a value and its holder should be accepted during an inspection.
     * @param value the value to check
     * @param holder the object that holds the value
     * @param holdingField the field that holds the value
     * @return true if the value and its holder should be accepted, false otherwise
     */
    boolean accept(T value, Object holder, Field holdingField);
}
