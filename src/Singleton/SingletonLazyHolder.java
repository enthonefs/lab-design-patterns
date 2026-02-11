package Singleton;

// UTILIZA DE UMA OUTRA CLASSE PARA ENCAPSULAMENTO
public class SingletonLazyHolder {
    private static class Instanceholder{
        public static SingletonLazyHolder instancia = new SingletonLazyHolder();
    }

    private SingletonLazyHolder(){
        super();
    }

    public static SingletonLazyHolder getInstancia(){
        return Instanceholder.instancia;
    }
}
