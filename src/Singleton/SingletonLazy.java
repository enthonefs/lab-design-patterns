package Singleton;

// OCORRE UMA VERIFICAÇÃO ANTES DE INSTANCIAR A VARIÁVEL
public class SingletonLazy {

    private static SingletonLazy instancia;

    private SingletonLazy(){
        super();
    }

    public static SingletonLazy getInstancia(){
        if (instancia == null){
            instancia = new SingletonLazy();
        }
        return instancia;
    }
}
