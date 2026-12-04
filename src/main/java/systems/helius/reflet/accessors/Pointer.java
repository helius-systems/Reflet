package systems.helius.reflet.accessors;

import org.jspecify.annotations.Nullable;

import java.lang.reflect.AnnotatedType;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Optional;

/**
 * A pointer to a value, the object that owns it, and the means to read and write it.
 * <p>
 * A pointer is produced either directly from a {@link Field} or by deriving a value out of a container.
 * It therefore does not always correspond one-to-one with a field, and a single field may produce multiple pointers,
 * for example when the field is a collection, an array or a map.
 * <p>
 * The owner and the origin field form a coherent pair: {@link #getHolder()} owns the field returned by {@link Desc#field()}
 * (and the Field's {@link Field#getDeclaringClass() declaring class} is the same as the holder's class).
 *
 * @param <T> the type of the value
 * @implSpec Implementations must implement equals and hashCode such that value and holders must be compared by identity.
 */
public interface Pointer<T> {
    /**
     * Get the value that this pointer points to.
     *
     * @return the value that this pointer points to. May be null if the pointer points to null.
     */
    @Nullable T get();

    /**
     * Get the object that holds the value that this pointer points to.
     * <p>
     * This is the semantic owner, not necessarily the physical container.
     * For a field-backed pointer, it is the object that declares the field.
     * For a derived pointer, it is the semantic owner of the value, which typically owns the container of the value.
     *
     * @return the object that holds the value that this pointer points to.
     */
    Object getHolder();

    /**
     * Check if the value that this pointer points to is writable.
     *
     * @return true if the value is writable, false otherwise.
     */
    boolean isWritable();

    /**
     * Set the value that this pointer points to.
     * <p>
     * The type of the new value is restricted to the declared type of the pointer to prevent heap pollution.
     *
     * @param value the value to set. May be null.
     * @throws UnsupportedOperationException if the value is not writable.
     */
    void set(@Nullable T value);

    /**
     * Gets the declared type of the value that this pointer should point to.
     * <p>
     * Since in Java, a variable can hold a subclass of its declared type,
     * this is not necessarily the same as the runtime type of the value.
     * It describes what the pointer is allowed to hold, not what it currently holds nor what its backing
     * field's type necessarily is.
     * <p>
     * This can be a totally different type than what the originating field's type is,
     * for exemple if the accessor that provided extracted it from a class that is not open for reflection
     * or if the class is not practical to explore via reflection.
     *
     * @return What this pointer is allowed to hold.
     * @implSpec Implementations must return a type that is assignable.
     */
    Class<? super T> type();

    /**
     * Gets the metadata of this pointer, describing its characteristics and origin.
     */
    Desc describe();

    /**
     * Metadata describing the characteristics and origin of a pointer.
     * <p>
     * This interface mirrors most of the {@link Field} API, but reinterprets every one of the m in the context of this pointer.
     * These characteristics may differ from those of the Field that originated this pointer.
     * They must be true for this pointer, but not necessarily for the field.
     * The Field's properties are only relevant if {@link #isFieldBacked()} is true (the pointer is directly backed by a field
     * and not derived from it).
     */
    interface Desc {
        /**
         * Declares whether the Field returned by {@link #field()} is the backing field of the pointer or not.
         * <p>
         * Is only true for pointers that are directly backed by a field. In such cases, the field's own descriptors
         * can be used to determine the pointer's characteristics, such as its type, accessibility, origin, annotations, etc.
         * <p>
         * Is false for pointers that are not directly backed by a field. In such case, none of the field's characteristics
         * should be assumed to apply to this pointer.
         *
         * @return true if the field is the backing field of the pointer, false otherwise.
         */
        default boolean isFieldBacked() {
            return false;
        }

        /**
         * Gets the field this pointer is derived from.
         *
         * @return an Optional containing the field that holds the value, or an empty Optional if there is no such field.
         */
        default Optional<Field> field() {
            return Optional.empty();
        }

        /**
         * Gets the class that declares the member this pointer addresses.
         * @implSpec Implementations must return the same class as {@link #field()}.map(Field::getDeclaringClass) if the pointer is field-backed,
         * or an empty Optional if it is not field-backed.
         * @return the true class that declares the member this pointer addresses, or an empty Optional if there there is no
         * such class, or if it is unknown.
         * @see Field#getDeclaringClass()
         */
        default Optional<Class<?>> declaringClass() {
            return isFieldBacked() ? field().map(Field::getDeclaringClass) : Optional.empty();
        }

        /**
         * Gets the generic type of the value this pointer addresses, carrying the parameterization that the erased {@link #type()} does not.
         * <p>
         * It describes the pointed value, never the container it might have been taken from.
         * @implSpec For a field-backed pointer, {@link Field#getGenericType()}. Otherwise, as accurate as possible,
         * or empty if it cannot be determined.
         * @return an Optional containing the generic type of the pointed location, or an empty Optional if unknown.
         * @see Field#getGenericType()
         */
        default Optional<Type> genericType() {
            return isFieldBacked() ? field().map(Field::getGenericType) : Optional.empty();
        }

        /**
         * Gets the annotated type of the value this pointer addresses. Similar to {@link #genericType()},
         * but also includes annotations on the type.
         * @return an Optional containing the annotated type of the pointed location, or an empty Optional if unknown.
         */
        default Optional<AnnotatedType> annotatedType() {
            return isFieldBacked() ? field().map(Field::getAnnotatedType) : Optional.empty();
        }
    }
}
