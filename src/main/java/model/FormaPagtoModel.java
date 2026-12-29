package model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "FORMAPAGTO")
public class FormaPagtoModel implements java.io.Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "FPG_CODIGO")
    private int fpg_codigo;
    
    @Column(name = "FPG_NOME", length = 50)
    private String fpg_nome;
    
    @Column(name = "FPG_ATIVO", length = 1)
    private String fpg_ativo;

    public FormaPagtoModel() {
    }

    public FormaPagtoModel(int fpg_codigo, String fpg_nome, String fpg_ativo) {
        this.fpg_codigo = fpg_codigo;
        this.fpg_nome = fpg_nome;
        this.fpg_ativo = fpg_ativo;
    }

    public int getFpg_codigo() {
        return fpg_codigo;
    }

    public void setFpg_codigo(int fpg_codigo) {
        this.fpg_codigo = fpg_codigo;
    }

    public String getFpg_nome() {
        return fpg_nome;
    }

    public void setFpg_nome(String fpg_nome) {
        this.fpg_nome = fpg_nome;
    }

    public String getFpg_ativo() {
        return fpg_ativo;
    }

    public void setFpg_ativo(String fpg_ativo) {
        this.fpg_ativo = fpg_ativo;
    }
}
