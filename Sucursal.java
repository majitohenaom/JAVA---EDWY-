public class Sucursal {
        private  String ID;
        private String Direccion;
        private String Gerente;

        public void asignarID (String id){
            this.ID = id;
        }

        public String obtenerID() {
            return this.ID ;
        }

        ///

        public void asignarDireccion (String dirc){
            this.Direccion = dirc;
        }
    public String obtenerDireccion() {
        return this.Direccion ;
    }

    public void asignarGerente (String gere){
        this.Gerente = gere;
    }

    public String obtenerGerente() {
        return this.Gerente ;
    }
}
