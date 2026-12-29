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
@Table(name = "VENDA_PRODUTO")
public class VendaProdutoModel implements java.io.Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "VEP_CODIGO")
    private int vep_codigo;
    
    @Column(name = "VDA_CODIGO")
    private int vda_codigo;
    
    @Column(name = "PRO_CODIGO")
    private int pro_codigo;
    
    @Column(name = "VEP_QTDE")
    private double vep_qtde;
    
    @Column(name = "VEP_PRECO")
    private double vep_preco;
    
    @Column(name = "VEP_DESCONTO")
    private double vep_desconto;
    
    @Column(name = "VEP_TOTAL")
    private double vep_total;
    
    @ManyToOne
    @JoinColumn(name = "VDA_CODIGO", insertable = false, updatable = false)
    private VendaModel venda;

    @ManyToOne
    @JoinColumn(name = "PRO_CODIGO", insertable = false, updatable = false)
    private ProdutoModel produto;

    public VendaProdutoModel() {
    }

    public VendaProdutoModel(int vep_codigo, int vda_codigo, int pro_codigo,
            double vep_qtde, double vep_preco, double vep_desconto,
            double vep_total) {
        this.vep_codigo = vep_codigo;
        this.vda_codigo = vda_codigo;
        this.pro_codigo = pro_codigo;
        this.vep_qtde = vep_qtde;
        this.vep_preco = vep_preco;
        this.vep_desconto = vep_desconto;
        this.vep_total = vep_total;
    }

    public int getVep_codigo() {
        return vep_codigo;
    }

    public void setVep_codigo(int vep_codigo) {
        this.vep_codigo = vep_codigo;
    }

    public int getVda_codigo() {
        return vda_codigo;
    }

    public void setVda_codigo(int vda_codigo) {
        this.vda_codigo = vda_codigo;
    }

    public int getPro_codigo() {
        return pro_codigo;
    }

    public void setPro_codigo(int pro_codigo) {
        this.pro_codigo = pro_codigo;
    }

    public double getVep_qtde() {
        return vep_qtde;
    }

    public void setVep_qtde(double vep_qtde) {
        this.vep_qtde = vep_qtde;
    }

    public double getVep_preco() {
        return vep_preco;
    }

    public void setVep_preco(double vep_preco) {
        this.vep_preco = vep_preco;
    }

    public double getVep_desconto() {
        return vep_desconto;
    }

    public void setVep_desconto(double vep_desconto) {
        this.vep_desconto = vep_desconto;
    }

    public double getVep_total() {
        this.vep_total = this.vep_qtde * this.vep_preco - this.vep_desconto;
        return vep_total;
    }

    public void setVep_total(double vep_total) {
        this.vep_total = vep_total;
    }

    public VendaModel getVenda() {
        return venda;
    }

    public void setVenda(VendaModel venda) {
        this.venda = venda;
    }

    public ProdutoModel getProduto() {
        return produto;
    }

    public void setProduto(ProdutoModel produto) {
        this.produto = produto;
    }
}
