package systems.helius.reflet.accessors;

import java.lang.reflect.Field;
import java.util.Objects;

/**
 * Represents a value, the object that holds it, and the field that holds it.
 * @param <T> the type of the value
 */
public class Pointer<T> {
    private final T value;
    private final Object holder;
    private final Field holdingField;

    public Pointer(T value, Object holder, Field holdingField) {
        this.value = value;
        this.holder = holder;
        this.holdingField = holdingField;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) return false;

        Pointer<?> o = (Pointer<?>) obj;
        return this.value == o.value && this.holder == o.holder && this.holdingField.equals(o.holdingField);
    }

    @Override
    public int hashCode() {
        int result = System.identityHashCode(value);
        result = 31 * result + System.identityHashCode(holder);
        result = 31 * result + Objects.hashCode(holdingField);
        return result;
    }

    public T getValue() {
        return value;
    }

    public Object getHolder() {
        return holder;
    }

    public Field getHoldingField() {
        return holdingField;
    }
}
