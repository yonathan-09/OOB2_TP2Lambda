package oop2.lambdas.permissions1;

@FunctionalInterface
public interface SecurityAction<T> {
	T ejecutar();
}
