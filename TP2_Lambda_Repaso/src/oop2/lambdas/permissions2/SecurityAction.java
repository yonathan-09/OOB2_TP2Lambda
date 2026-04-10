package oop2.lambdas.permissions2;

@FunctionalInterface
public interface SecurityAction<T> {
	T ejecutar();
}
