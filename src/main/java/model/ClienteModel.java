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
@Table(name = "CLIENTE")
public class ClienteModel implements java.io.Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CLI_CODIGO")
    private int cli_codigo;
    
    @Column(name = "PES_CODIGO")
    private int pes_codigo;
    
    @Column(name = "CLI_LIMITECRED")
    private int cli_limitecred;
    @ManyToOne
    @JoinColumn(name = "PES_CODIGO", insertable = false, updatable = false)
    private PessoaModel pessoa;

    public ClienteModel() {
    }

    public ClienteModel(int cli_codigo, int pes_codigo, int cli_limitecred, PessoaModel pessoa) {
        this.cli_codigo = cli_codigo;
        this.pes_codigo = pes_codigo;
        this.cli_limitecred = cli_limitecred;
        this.pessoa = pessoa;
    }

    public int getCli_codigo() {
        return cli_codigo;
    }

    public void setCli_codigo(int cli_codigo) {
        this.cli_codigo = cli_codigo;
    }

    public int getPes_codigo() {
        return pes_codigo;
    }

    public void setPes_codigo(int pes_codigo) {
        this.pes_codigo = pes_codigo;
    }

    public int getCli_limitecred() {
        return cli_limitecred;
    }

    public void setCli_limitecred(int cli_limitecred) {
        this.cli_limitecred = cli_limitecred;
    }

    public PessoaModel getPessoa() {
        return pessoa;
    }

    public void setPessoa(PessoaModel pessoa) {
        this.pessoa = pessoa;
    }
}
