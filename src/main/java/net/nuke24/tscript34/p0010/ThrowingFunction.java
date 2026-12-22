package net.nuke24.tscript34.p0010;

/**
 * Transforms an I to an O, possibly throwing an E.
 * Should generally be functionally 'pure'.
 */
public interface ThrowingFunction<I,O,E extends Throwable> {
	public O apply(I input) throws E;
}
