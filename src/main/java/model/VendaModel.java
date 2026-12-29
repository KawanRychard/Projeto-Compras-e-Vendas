package model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "VENDA")
public class VendaModel implements java.io.Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "VDA_CODIGO")
    private int vda_codigo;
    
    @Column(name = "USU_CODIGO")
    private int usu_codigo;
    
    @Column(name = "CLI_CODIGO")
    private int cli_codigo;
    
    @Column(name = "VDA_VALOR")
    private double vda_valor;
    
    @Column(name = "VDA_DESCONTO")
    private double vda_desconto;
    
    @Column(name = "VDA_TOTAL")
    private double vda_total;
    
    @Column(name = "VDA_DATA")
    private LocalDate vda_data;
    
    @Column(name = "VDA_OBS", length = 200)
    private String vda_obs;
    @ManyToOne
    @JoinColumn(name = "CLI_CODIGO", insertable = false, updatable = false)
    private ClienteModel cliente;
    
    @ManyToOne
    @JoinColumn(name = "USU_CODIGO", insertable = false, updatable = false)
    private UsuarioModel usuario;

    public VendaModel() {
    }

    public VendaModel(int vda_codigo, int usu_codigo, int cli_codigo, 
            double vda_valor, double vda_desconto, double vda_total, 
            LocalDate vda_data, String vda_obs, ClienteModel cliente, UsuarioModel usuario) {
        this.vda_codigo = vda_codigo;
        this.usu_codigo = usu_codigo;
        this.cli_codigo = cli_codigo;
        this.vda_valor = vda_valor;
        this.vda_desconto = vda_desconto;
        this.vda_total = vda_total;
        this.vda_data = vda_data;
        this.vda_obs = vda_obs;
        this.cliente = cliente;
        this.usuario = usuario;
    }

    public int getVda_codigo() {
        return vda_codigo;
    }

    public void setVda_codigo(int vda_codigo) {
        this.vda_codigo = vda_codigo;
    }

    public int getUsu_codigo() {
        return usu_codigo;
    }

    public void setUsu_codigo(int usu_codigo) {
        this.usu_codigo = usu_codigo;
    }

    public int getCli_codigo() {
        return cli_codigo;
    }

    public void setCli_codigo(int cli_codigo) {
        this.cli_codigo = cli_codigo;
    }

    public double getVda_valor() {
        return vda_valor;
    }

    public void setVda_valor(double vda_valor) {
        this.vda_valor = vda_valor;
    }

    public double getVda_desconto() {
        return vda_desconto;
    }

    public void setVda_desconto(double vda_desconto) {
        this.vda_desconto = vda_desconto;
    }

    public double getVda_total() {
        this.vda_total = this.vda_valor - this.vda_desconto;
        return vda_total;
    }

    public void setVda_total(double vda_total) {
        this.vda_total = vda_total;
    }

    public LocalDate getVda_data() {
        return vda_data;
    }

    public void setVda_data(LocalDate vda_data) {
        this.vda_data = vda_data;
    }

    public String getVda_obs() {
        return vda_obs;
    }

    public void setVda_obs(String vda_obs) {
        this.vda_obs = vda_obs;
    }

    public ClienteModel getCliente() {
        return cliente;
    }

    public void setCliente(ClienteModel cliente) {
        this.cliente = cliente;
    }

    public UsuarioModel getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioModel usuario) {
        this.usuario = usuario;
    }
}
