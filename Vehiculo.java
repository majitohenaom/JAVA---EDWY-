public class Vehiculo {
    private  String placa;
    private String modelo;
    private String propietario;
    private String marca;
    private double valor;

    public void asignarPlaca (String pla){
        this.placa = pla;
    }
    public String obtenerPlaca() {
        return this.placa ;
    }

    ///

    public void asignarModelo (String mod){
        this.modelo = mod;
    }

    public String obtenerModelo (){
        return this.modelo;
    }

    ///

    public void asignarPropietario (String prop){
        this.propietario = prop;
    }

    public String obtenerPropietario (){
        return this.propietario;
    }

    public void asignarMarca (String marc){
        this.marca = marc;
    }

    public String obtenerMarca (){
        return this.marca;
    }

    //

    public void asignarValor (double val){
        this.valor = val;
    }

    public double obtenerValor (){
        return this.valor;
    }
}

