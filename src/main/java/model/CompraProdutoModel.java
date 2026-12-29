package model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "COMPRA_PRODUTO")
public class CompraProdutoModel implements java.io.Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CPP_CODIGO")
    private int cpp_codigo;
    
    @Column(name = "CPR_CODIGO")
    private int cpr_codigo;
    
    @Column(name = "PRO_CODIGO")
    private int pro_codigo;
    
    @Column(name = "CPR_QTDE")
    private double cpr_qtde;
    
    @Column(name = "CPR_PRECO")
    private double cpr_preco;
    
    @Column(name = "CPR_DESCONTO")
    private double cpr_desconto;
    
    @Column(name = "CPR_TOTAL")
    private double cpr_total;

    @ManyToOne
    @JoinColumn(name = "CPR_CODIGO", insertable = false, updatable = false)
    private CompraModel compra;

    @ManyToOne
    @JoinColumn(name = "PRO_CODIGO", insertable = false, updatable = false)
    private ProdutoModel produto;

    public CompraProdutoModel() {
    }

    public CompraProdutoModel(int cpp_codigo, int cpr_codigo, int pro_codigo,
            double cpr_qtde, double cpr_preco, double cpr_desconto,
            double cpr_total) {
        this.cpp_codigo = cpp_codigo;
        this.cpr_codigo = cpr_codigo;
        this.pro_codigo = pro_codigo;
        this.cpr_qtde = cpr_qtde;
        this.cpr_preco = cpr_preco;
        this.cpr_desconto = cpr_desconto;
        this.cpr_total = cpr_total;
    }

    public int getCpp_codigo() {
        return cpp_codigo;
    }

    public void setCpp_codigo(int cpp_codigo) {
        this.cpp_codigo = cpp_codigo;
    }

    public int getCpr_codigo() {
        return cpr_codigo;
    }

    public void setCpr_codigo(int cpr_codigo) {
        this.cpr_codigo = cpr_codigo;
    }

    public int getPro_codigo() {
        return pro_codigo;
    }

    public void setPro_codigo(int pro_codigo) {
        this.pro_codigo = pro_codigo;
    }

    public double getCpr_qtde() {
        return cpr_qtde;
    }

    public void setCpr_qtde(double cpr_qtde) {
        this.cpr_qtde = cpr_qtde;
    }

    public double getCpr_preco() {
        return cpr_preco;
    }

    public void setCpr_preco(double cpr_preco) {
        this.cpr_preco = cpr_preco;
    }

    public double getCpr_desconto() {
        return cpr_desconto;
    }

    public void setCpr_desconto(double cpr_desconto) {
        this.cpr_desconto = cpr_desconto;
    }

    public double getCpr_total() {
        return cpr_total;
    }

    public void setCpr_total(double cpr_total) {
        this.cpr_total = cpr_total;
    }

    public CompraModel getCompra() {
        return compra;
    }

    public void setCompra(CompraModel compra) {
        this.compra = compra;
    }

    public ProdutoModel getProduto() {
        return produto;
    }

    public void setProduto(ProdutoModel produto) {
        this.produto = produto;
    }

}
