package exercicio06;

public class Alimento extends ItemDeLoja {

    private int selo;

    public Alimento() {

    }

    public Alimento(int codigo, String nome, String descricao, Double valor, int selo) {
        super(codigo, nome, descricao, valor);
        this.selo = selo;
    }

    public int getSelo() {
        return selo;
    }

    
    public void setSelo(int selo) {
        this.selo = selo;
    }

    @Override
    public getIdentificador() {
        return selo;
    }

}
