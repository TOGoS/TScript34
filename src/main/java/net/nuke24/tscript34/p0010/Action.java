package net.nuke24.tscript34.p0010;

/**
 * Something that can be executed within a context,
 * and may throw an E.
 * 
 * The context may be used to supply capabilities.
 * Implementing this interface does not guarantee
 * that all side-effects will be via the context,
 * though it is probably a good idea to try to follow that model,
 * and call out exceptions to it in an action's documentation.
 */
public interface Action<C,O,E extends Throwable> {
	public O execute(C context) throws E;
}
