package systems.helius.reflet.exceptions;

/**
 * An exception thrown when an inspection has a fatal failure.
 */
public class InspectionException extends Exception {
    public InspectionException(TracedAccessException cause) {
        super(cause.buildPath());
        setStackTrace(cause.getStackTrace());
    }
}
