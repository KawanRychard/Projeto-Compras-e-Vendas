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
@Table(name = "VENDA_PAGTO")
public class VendaPagtoModel implements java.io.Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "VDP_CODIGO")
    private int vdp_codigo;
    
    @Column(name = "VDA_CODIGO")
    private int vda_codigo;
    
    @Column(name = "FPG_CODIGO")
    private int fpg_codigo;
    
    @Column(name = "VDP_VALOR")
    private double vdp_valor;
    
    @ManyToOne
    @JoinColumn(name = "VDA_CODIGO", insertable = false, updatable = false)
    private VendaModel venda;

    @ManyToOne
    @JoinColumn(name = "FPG_CODIGO", insertable = false, updatable = false)
    private FormaPagtoModel formaPagto;

    public VendaPagtoModel() {
    }

    public VendaPagtoModel(int vdp_codigo, int vda_codigo, int fpg_codigo,
            double vdp_valor) {
        this.vdp_codigo = vdp_codigo;
        this.vda_codigo = vda_codigo;
        this.fpg_codigo = fpg_codigo;
        this.vdp_valor = vdp_valor;
    }

    public int getVdp_codigo() {
        return vdp_codigo;
    }

    public void setVdp_codigo(int vdp_codigo) {
        this.vdp_codigo = vdp_codigo;
    }

    public int getVda_codigo() {
        return vda_codigo;
    }

    public void setVda_codigo(int vda_codigo) {
        this.vda_codigo = vda_codigo;
    }

    public int getFpg_codigo() {
        return fpg_codigo;
    }

    public void setFpg_codigo(int fpg_codigo) {
        this.fpg_codigo = fpg_codigo;
    }

    public double getVdp_valor() {
        return vdp_valor;
    }

    public void setVdp_valor(double vdp_valor) {
        this.vdp_valor = vdp_valor;
    }

    public VendaModel getVenda() {
        return venda;
    }

    public void setVenda(VendaModel venda) {
        this.venda = venda;
    }

    public FormaPagtoModel getFormaPagto() {
        return formaPagto;
    }

    public void setFormaPagto(FormaPagtoModel formaPagto) {
        this.formaPagto = formaPagto;
    }
}
