package net.nuke24.tscript34.p0010;

/**
 * Accepts items without providing a response except that it may throw an E
 */
public interface ThrowingConsumer<I,E extends Throwable> {
	public void accept(I item) throws E;
}
