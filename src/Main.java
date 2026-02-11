import Facade.Facade;
import Singleton.SingletonEager;
import Singleton.SingletonLazy;
import Singleton.SingletonLazyHolder;
import Strategy.*;

public class Main {
    public static void main(String[] args) {

        // Singleton
        SingletonLazy lazy = SingletonLazy.getInstancia();
        SingletonLazy lazy1 = SingletonLazy.getInstancia();
        System.out.println(lazy);
        System.out.println(lazy1);
        System.out.println("---");

        SingletonEager eager = SingletonEager.getInstancia();
        SingletonEager eager1 = SingletonEager.getInstancia();
        System.out.println(eager);
        System.out.println(eager1);
        System.out.println("---");

        SingletonLazyHolder lazyHolder = SingletonLazyHolder.getInstancia();
        SingletonLazyHolder lazyHolder1 = SingletonLazyHolder.getInstancia();
        System.out.println(lazyHolder);
        System.out.println(lazyHolder1);
        System.out.println("---");

        // Strategy
        Comportamento normal = new ComportamentoNormal();
        Comportamento agressivo = new ComportamentoAgressivo();
        Comportamento defensivo = new ComportamentoDefensivo();

        Robozin robozin = new Robozin();
        robozin.setComportamento(normal);
        robozin.mover();
        robozin.setComportamento(agressivo);
        robozin.mover();
        robozin.setComportamento(defensivo);
        robozin.mover();

        // Facade
        Facade facade = new Facade();
        facade.migrarCliente("Enthone", "1256904");
    }
}