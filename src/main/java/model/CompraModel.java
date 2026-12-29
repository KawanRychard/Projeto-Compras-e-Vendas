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
@Table(name = "COMPRA")
public class CompraModel implements java.io.Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CPR_CODIGO")
    private int cpr_codigo;
    
    @Column(name = "USU_CODIGO")
    private int usu_codigo;
    
    @Column(name = "FOR_CODIGO")
    private int for_codigo;
    
    @Column(name = "CPR_VALOR")
    private double cpr_valor;
    
    @Column(name = "CPR_DESCONTO")
    private double cpr_desconto;
    
    @Column(name = "CPR_TOTAL")
    private double cpr_total;
    
    @Column(name = "CPR_OBS", length = 200)
    private String cpr_obs;
    
    @ManyToOne
    @JoinColumn(name = "USU_CODIGO", insertable = false, updatable = false)
    private UsuarioModel usuario;
    
    @ManyToOne
    @JoinColumn(name = "FOR_CODIGO", insertable = false, updatable = false)
    private FornecedorModel fornecedor;

    public CompraModel() {
    }

    public CompraModel(int cpr_codigo, int usu_codigo, int for_codigo, double cpr_valor, double cpr_desconto, double cpr_total, String cpr_obs, UsuarioModel usuario, FornecedorModel fornecedor) {
        this.cpr_codigo = cpr_codigo;
        this.usu_codigo = usu_codigo;
        this.for_codigo = for_codigo;
        this.cpr_valor = cpr_valor;
        this.cpr_desconto = cpr_desconto;
        this.cpr_total = cpr_total;
        this.cpr_obs = cpr_obs;
        this.usuario = usuario;
        this.fornecedor = fornecedor;
    }

    public int getCpr_codigo() {
        return cpr_codigo;
    }

    public void setCpr_codigo(int cpr_codigo) {
        this.cpr_codigo = cpr_codigo;
    }

    public int getUsu_codigo() {
        return usu_codigo;
    }

    public void setUsu_codigo(int usu_codigo) {
        this.usu_codigo = usu_codigo;
    }

    public int getFor_codigo() {
        return for_codigo;
    }

    public void setFor_codigo(int for_codigo) {
        this.for_codigo = for_codigo;
    }

    public double getCpr_valor() {
        return cpr_valor;
    }

    public void setCpr_valor(double cpr_valor) {
        this.cpr_valor = cpr_valor;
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

    public String getCpr_obs() {
        return cpr_obs;
    }

    public void setCpr_obs(String cpr_obs) {
        this.cpr_obs = cpr_obs;
    }

    public UsuarioModel getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioModel usuario) {
        this.usuario = usuario;
    }

    public FornecedorModel getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(FornecedorModel fornecedor) {
        this.fornecedor = fornecedor;
    }
    
    
}
