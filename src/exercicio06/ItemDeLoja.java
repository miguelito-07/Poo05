package exercicio06;

public class ItemDeLoja {

    private int codigo;
    private String nome;
    private String descricao;
    private Double valor;

    public ItemDeLoja() {

    }

    public ItemDeLoja(int codigo, String nome, String descricao, Double valor) {
        this.codigo = codigo;
        this.nome = nome;
        this.descricao = descricao;
        this.valor = valor;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public int getIdentificador() {
        return codigo;
    }

}
