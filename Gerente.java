public class Gerente {
    private  String cedula;
    private String nombre;
    private String telefono;
    private String direccion;
    private String  correo;

    public void asignarCedula (String cc){
        this.cedula = cc;
    }

    public String obtenerCedula() {
        return this.cedula ;
    }

    public void asignarNombre (String nomb){
        this.nombre = nomb;
    }

    public String obtenerNombre() {
        return this.nombre ;
    }

    public void asignarTelefono (String tele){
        this.telefono = tele;
    }

    public String obtenerTelefono() {
        return this.telefono ;
    }

    public void asignarDireccion (String dirrec){
        this.direccion = dirrec;
    }

    public String obtenerDireccion() {
        return this.direccion ;
    }
    public void asignarCorreo (String cor){
        this.correo = cor;
    }

    public String obtenerCorreo() {
        return this.correo ;
    }
}
