package systems.helius.reflet.accessors;

import org.junit.jupiter.api.Test;
import systems.helius.reflet.fixtures.Foo;

import java.lang.reflect.Field;
import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.*;

class FieldPointerTest {

    /**
     * Tests that if two instances of Pointer have two values that are equal but not the same,
     * when they are put in a Set, they are not considered equal and both are kept in the Set.
     * Same holders, same holding fields.
     * <p>
     *     Validates the identity contract of Pointer.
     * </p>
     */
    /*@Test
    void GivenTwoPointersWithEqualValuesButNotSame_WhenInSet_ThenTheyAreNotEqual() {
        var fooA = new Foo(1, "Hello");
        var fooB = new Foo(1, "Hello");
        assertEquals(fooA, fooB);
        assertNotSame(fooA, fooB);
        var holder = new Foo(2, "Holder");
        Field holdingField = Foo.class.getDeclaredFields()[0];

        var pointerA = new FieldPointer<>(fooA, holder, holdingField);
        var pointerB = new FieldPointer<>(fooB, holder, holdingField);
        assertNotEquals(pointerA, pointerB);

        var set = new HashSet<FieldPointer<Foo>>();
        set.add(pointerA);
        set.add(pointerB);
        assertEquals(2, set.size());
    }


    @Test
    void GivenPointer_WhenComparedWithNull_ThenItIsNotEqual() throws NoSuchFieldException {
        // Given
        var pointer = new FieldPointer<>(new Foo(1, "value"), new Foo(2, "holder"), holdingField("a"));

        // When & Then
        assertNotEquals(pointer, null);
    }

    @Test
    void GivenPointer_WhenComparedWithDifferentClass_ThenItIsNotEqual() throws NoSuchFieldException {
        // Given
        var pointer = new FieldPointer<>(new Foo(1, "value"), new Foo(2, "holder"), holdingField("a"));

        // When & Then
        assertNotEquals(pointer, new Object());
    }


    @Test
    void GivenPointersWithDifferentValueIdentity_WhenCompared_ThenTheyAreNotEqual() throws NoSuchFieldException {
        // Given
        var valueA = new Foo(1, "value");
        var valueB = new Foo(1, "value");
        var holder = new Foo(2, "holder");
        var field = holdingField("a");
        var pointerA = new FieldPointer<>(valueA, holder, field);
        var pointerB = new FieldPointer<>(valueB, holder, field);

        // When & Then
        assertNotEquals(pointerA, pointerB);
    }

    @Test
    void GivenPointersWithDifferentHolderIdentity_WhenCompared_ThenTheyAreNotEqual() throws NoSuchFieldException {
        // Given
        var value = new Foo(1, "value");
        var holderA = new Foo(2, "holder");
        var holderB = new Foo(2, "holder");
        var field = holdingField("a");
        var pointerA = new FieldPointer<>(value, holderA, field);
        var pointerB = new FieldPointer<>(value, holderB, field);

        // When & Then
        assertNotEquals(pointerA, pointerB);
    }

    @Test
    void GivenPointersWithDifferentHoldingField_WhenCompared_ThenTheyAreNotEqual() throws NoSuchFieldException {
        // Given
        var value = new Foo(1, "value");
        var holder = new Foo(2, "holder");
        var pointerA = new FieldPointer<>(value, holder, holdingField("a"));
        var pointerB = new FieldPointer<>(value, holder, holdingField("b"));

        // When & Then
        assertNotEquals(pointerA, pointerB);
    }

    @Test
    void GivenEquivalentPointers_WhenCompared_ThenEqualityContractIsRespected() throws NoSuchFieldException {
        // Given
        var value = new Foo(1, "value");
        var holder = new Foo(2, "holder");
        var field = holdingField("a");
        var pointerA = new FieldPointer<>(value, holder, field);
        var pointerB = new FieldPointer<>(value, holder, field);
        var pointerC = new FieldPointer<>(value, holder, field);

        // When & Then
        assertEquals(pointerA, pointerA);
        assertEquals(pointerA, pointerB);
        assertEquals(pointerB, pointerA);
        assertEquals(pointerA, pointerB);
        assertEquals(pointerB, pointerC);
        assertEquals(pointerA, pointerC);
        assertEquals(pointerA.hashCode(), pointerB.hashCode());
    }*/

    /**
     * Gets a declared field from {@link Foo} by name.
     *
     * @param fieldName the field name
     * @return the declared field from {@link Foo}
     * @throws NoSuchFieldException when the field is missing
     */
    private static Field holdingField(String fieldName) throws NoSuchFieldException {
        return Foo.class.getDeclaredField(fieldName);
    }
}