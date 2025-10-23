import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        Vehiculo v = new Vehiculo();
        String placa = JOptionPane.showInputDialog("Ingrese la placa");
        String propietario = JOptionPane.showInputDialog("Ingrese el nombre del propietario");
        String modelo = JOptionPane.showInputDialog("Ingrese el modelo del vehiculo ");
        String marca = JOptionPane.showInputDialog("Ingrese la marca del vehiculo");
        double valor = Double.parseDouble(JOptionPane.showInputDialog ("Ingrese el precio del vehiculo"));


        v.asignarPlaca(placa);
        v.asignarPropietario(propietario);
        v.asignarModelo(modelo);
        v.asignarMarca(marca);
        v.asignarValor(valor);

        JOptionPane.showConfirmDialog(
                null,
                "Placa: "+v.obtenerPlaca()+"\n"+
                        "Propietario: "+v.obtenerPropietario()+"\n"+
                        "Modelo: "+v.obtenerModelo()+"\n"+
                        "Marca: "+v.obtenerMarca()+"\n"+
                        "Valor: "+v.obtenerValor()+"\n" );

        System.out.println(v.obtenerPlaca());
    }
}
