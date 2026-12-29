package model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "PRODUTO")
public class ProdutoModel implements java.io.Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PRO_CODIGO")
    private int pro_codigo;
    
    @Column(name = "PRO_ESTOQUE")
    private int pro_estoque;
    
    @Column(name = "PRO_ATIVO")
    private int pro_ativo;
    
    @Column(name = "PRO_PRECO")
    private double pro_preco;
    
    @Column(name = "PRO_CUSTO")
    private double pro_custo;
    
    @Column(name = "PRO_ATACADO")
    private double pro_atacado;
    
    @Column(name = "PRO_PESO")
    private double pro_peso;
    
    @Column(name = "PRO_EMBALAGEM")
    private double pro_embalagem;
    
    @Column(name = "PRO_MIN")
    private double pro_min;
    
    @Column(name = "PRO_MAX")
    private double pro_max;
    
    @Column(name = "PRO_NOME", length = 100)
    private String pro_nome;
    
    @Column(name = "PRO_UNIDADE", length = 10)
    private String pro_unidade;
    
    @Column(name = "PRO_DTCADASTRO")
    private java.time.LocalDate pro_cadastro;
    
    @Column(name = "PRO_OBS", length = 200)
    private String pro_obs;
    
    @Column(name = "PRO_TIPO", length = 20)
    private String pro_tipo;

    public ProdutoModel() {
    }

    public ProdutoModel(int pro_codigo, int pro_estoque, int pro_ativo,
            double pro_preco, double pro_custo, double pro_atacado,
            double pro_embalagem, double pro_peso, String pro_nome,
            String pro_unidade, java.time.LocalDate pro_cadastro, String pro_obs,
            double pro_min, double pro_max, String pro_tipo) {
        this.pro_codigo = pro_codigo;
        this.pro_estoque = pro_estoque;
        this.pro_ativo = pro_ativo;
        this.pro_preco = pro_preco;
        this.pro_custo = pro_custo;
        this.pro_atacado = pro_atacado;
        this.pro_embalagem = pro_embalagem;
        this.pro_peso = pro_peso;
        this.pro_nome = pro_nome;
        this.pro_unidade = pro_unidade;
        this.pro_cadastro = pro_cadastro;
        this.pro_obs = pro_obs;
        this.pro_min = pro_min;
        this.pro_max = pro_max;
        this.pro_tipo = pro_tipo;
    }

    public int getPro_codigo() {
        return pro_codigo;
    }

    public void setPro_codigo(int pro_codigo) {
        this.pro_codigo = pro_codigo;
    }

    public int getPro_estoque() {
        return pro_estoque;
    }

    public void setPro_estoque(int pro_estoque) {
        this.pro_estoque = pro_estoque;
    }

    public int getPro_ativo() {
        return pro_ativo;
    }

    public void setPro_ativo(int pro_ativo) {
        this.pro_ativo = pro_ativo;
    }

    public double getPro_preco() {
        return pro_preco;
    }

    public void setPro_preco(double pro_preco) {
        this.pro_preco = pro_preco;
    }

    public double getPro_custo() {
        return pro_custo;
    }

    public void setPro_custo(double pro_custo) {
        this.pro_custo = pro_custo;
    }

    public double getPro_atacado() {
        return pro_atacado;
    }

    public void setPro_atacado(double pro_atacado) {
        this.pro_atacado = pro_atacado;
    }

    public double getPro_embalagem() {
        return pro_embalagem;
    }

    public void setPro_embalagem(double pro_embalagem) {
        this.pro_embalagem = pro_embalagem;
    }

    public double getPro_peso() {
        return pro_peso;
    }

    public void setPro_peso(double pro_peso) {
        this.pro_peso = pro_peso;
    }

    public double getPro_min() {
        return pro_min;
    }

    public void setPro_min(double pro_min) {
        this.pro_min = pro_min;
    }

    public double getPro_max() {
        return pro_max;
    }

    public void setPro_max(double pro_max) {
        this.pro_max = pro_max;
    }

    public String getPro_nome() {
        return pro_nome;
    }

    public void setPro_nome(String pro_nome) {
        this.pro_nome = pro_nome;
    }

    public String getPro_unidade() {
        return pro_unidade;
    }

    public void setPro_unidade(String pro_unidade) {
        this.pro_unidade = pro_unidade;
    }

    public java.time.LocalDate getPro_cadastro() {
        return pro_cadastro;
    }

    public void setPro_cadastro(java.time.LocalDate pro_cadastro) {
        this.pro_cadastro = pro_cadastro;
    }

    public String getPro_obs() {
        return pro_obs;
    }

    public void setPro_obs(String pro_obs) {
        this.pro_obs = pro_obs;
    }

    public String getPro_tipo() {
        return pro_tipo;
    }

    public void setPro_tipo(String pro_tipo) {
        this.pro_tipo = pro_tipo;
    }

}
