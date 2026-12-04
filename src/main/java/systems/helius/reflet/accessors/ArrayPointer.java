package systems.helius.reflet.accessors;

import org.jspecify.annotations.Nullable;

import java.lang.reflect.Array;

@SuppressWarnings("unchecked")
public class ArrayPointer<T> implements Pointer<T> {
    private final int index;
    private final Object holder;

    public ArrayPointer(int index, Object holder) {
        this.index = index;
        this.holder = holder;
    }


    @Override
    public @Nullable T get() {
        return (T) Array.get(holder, index);
    }

    @Override
    public Object getHolder() {
        return holder;
    }

    @Override
    public boolean isWritable() {
        return true;
    }

    @Override
    public void set(@Nullable T value) {
        Array.set(holder, index, value);
    }

    @Override
    public Class<? super T> type() {
        return null; // TODO
    }

    @Override
    public Desc describe() {
        return null; // TODO
    }
}
