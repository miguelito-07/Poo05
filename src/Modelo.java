public class Modelo extends Item {

    private String marca;
    private Double motor;
    private integer serie;

    public Modelo() {

    }

    public Modelo(Integer codigo, String nome, String descricao, String marca, Double motor, Integer serie) {
        super(codigo, nome, descricao);
        this.marca = marca;
        this.motor = motor;
        this.serie = serie;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Double getMotor() {
        return motor;
    }

    public void setMotor(Double motor) {
        this.motor = motor;
    }

    public integer getSerie() {
        return serie;
    }

    public void setSerie(integer serie) {
        this.serie = serie;
    }

}
