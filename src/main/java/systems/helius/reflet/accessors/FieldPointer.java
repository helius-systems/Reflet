package systems.helius.reflet.accessors;

import java.lang.invoke.VarHandle;
import java.lang.reflect.Field;
import java.util.Objects;
import java.util.Optional;

/**
 * Represents a value, the object that holds it, and the field that holds it.
 * @param <T> the type of the value
 */
public class FieldPointer<T> implements Pointer<T> {
    private final T value;
    private final Object holder;
    private final Field holdingField;
    private final VarHandle varHandle;

    public FieldPointer(T value, Object holder, Field holdingField, VarHandle varHandle) {
        this.value = value;
        this.holder = holder;
        this.holdingField = holdingField;
        this.varHandle = varHandle;
    }

    @Override
    public T get() {
        return value;
    }

    @Override
    public Object getHolder() {
        return holder;
    }

    @Override
    public boolean isWritable() {
        return varHandle.isAccessModeSupported(VarHandle.AccessMode.SET);
    }

    @Override
    public void set(T value) {
        varHandle.set(holder, value);
    }

    @SuppressWarnings("unchecked")
    @Override
    public Class<? super T> type() {
        return (Class<? super T>) holdingField.getType();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) return false;

        FieldPointer<?> o = (FieldPointer<?>) obj;
        return this.value == o.value && this.holder == o.holder && this.holdingField.equals(o.holdingField);
    }

    @Override
    public int hashCode() {
        int result = System.identityHashCode(value);
        result = 31 * result + System.identityHashCode(holder);
        result = 31 * result + Objects.hashCode(holdingField);
        return result;
    }

    @Override
    public Desc describe() {
        return null; // TODO
    }
}
