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
@Table(name = "FORNECEDOR")
public class FornecedorModel implements java.io.Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "FOR_CODIGO")
    private int for_codigo;
    
    @Column(name = "PES_CODIGO")
    private int pes_codigo;
    
    @Column(name = "FOR_CONTATO", length = 50)
    private String for_contato;
    @ManyToOne
    @JoinColumn(name = "PES_CODIGO", insertable = false, updatable = false)
    private PessoaModel pessoa;

    public FornecedorModel() {
    }

    public FornecedorModel(int for_codigo, int pes_codigo, String for_contato) {
        this.for_codigo = for_codigo;
        this.pes_codigo = pes_codigo;
        this.for_contato = for_contato;
        this.pessoa = new PessoaModel();
    }

    public int getFor_codigo() {
        return for_codigo;
    }

    public void setFor_codigo(int for_codigo) {
        this.for_codigo = for_codigo;
    }

    public int getPes_codigo() {
        return pes_codigo;
    }

    public void setPes_codigo(int pes_codigo) {
        this.pes_codigo = pes_codigo;
    }

    public String getFor_contato() {
        return for_contato;
    }

    public void setFor_contato(String for_contato) {
        this.for_contato = for_contato;
    }

    public PessoaModel getPessoa() {
        return pessoa;
    }

    public void setPessoa(PessoaModel pessoa) {
        this.pessoa = pessoa;
    }
}
