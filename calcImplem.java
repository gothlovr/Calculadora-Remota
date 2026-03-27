import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

//Esta clase implementa la parte logica de la calculadora y define como se ejecutara
//UnicastRemoteObject extiende para poder recibir llamadas remotas

public class calculadoraImpl extends UnicastRemoteObject implements calculadoraInterface {

    //Este es el constructor,es obligatorio ya que lanza el RemoteException
    public calculadoraImpl() throws RemoteException {
        super();
    }

    //Hace un return de a+b, es el metodo para sumar 2 numeros
    @Override
    public double suma(double a, double b) throws RemoteException {
        System.out.println("[Servidor] " + a + " + " + b);
        return a + b;
    }

    //Es el metodo para restar
    @Override
    public double resta(double a, double b) throws RemoteException {
        System.out.println("[Servidor] " + a + " - " + b);
        return a - b;
    }

    //Es el apartado de multiplicacion
    @Override
    public double multiplicacion(double a, double b) throws RemoteException {
        System.out.println("[Servidor] " + a + " * " + b);
        return a * b;
    }

    //Es el metodo para realizar una division
    @Override
    public double division(double a, double b) throws RemoteException {
        System.out.println("[Servidor] " + a + " / " + b);

        if (b == 0) {
            throw new RemoteException("No se puede dividir entre 0");
        }

        return a / b;
    }
}