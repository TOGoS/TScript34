package net.nuke24.tscript34.p0010;

public interface ThrowingSupplier<O,E extends Throwable> {
	public O get() throws E;
}
