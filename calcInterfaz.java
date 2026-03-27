import java.rmi.Remote;
import java.RemoteException;

//RemoteExtension se encarga de decirle a JAva que la interfaz puede 
//utilizarse desde otra red
public interface calcinterfaz extends Remote{

    //cada metodo lanza RemoteExtension ya que la llamada puede fallar
    //esto ya que viaja a traves de la red

    double sumar(double a, double b) throws RemoteException;

    double restar(double a, double b) throws RemoteException;

    double multiplicar(double a, double b) throws RemoteException;

    double dividir(double a, double b) throws RemoteException;
}