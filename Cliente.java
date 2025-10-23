public class Cliente {
        private  String ID;
        private String nombre;
        private String telefono;
        private String correo;
        private double  saldo;

        public void asignarID (String d){
            this.ID = d;
        }

        public String obtenerID() {
            return this.ID ;
        }

    public void asignarNombre (String nom){
        this.nombre = nom;
    }

    public String obtenerNombre() {
        return this.nombre ;
    }

    public void asignarTelefono (String tel){
        this.telefono = tel;
    }

    public String obtenerTelefono() {
        return this.telefono ;
    }

    public void asignarCorreo (String corr){
        this.correo = corr;
    }

    public String obtenerCorreo() {
        return this.correo ;
    }

    public void asignarSaldo (double sal){
        this.saldo = sal;
        }

    public double obtenerSaldo() {
        return this.saldo;
    }
}
