package model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "PESSOA")
public class PessoaModel implements java.io.Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PES_CODIGO")
    private int pes_codigo;
    @Column(name = "PES_NOME", length = 100)
    private String pes_nome;
    
    @Column(name = "PES_FANTASIA", length = 100)
    private String pes_fantasia;
    
    @Column(name = "PES_FISICA", length = 1)
    private String pes_fisica;
    
    @Column(name = "PES_CPFCNPJ", length = 20)
    private String pes_cpfCnpj;
    
    @Column(name = "PES_RGIE", length = 20)
    private String pes_rgie;
    
    @Column(name = "PES_DTCADASTRO")
    private LocalDate pes_cadastro;
    
    @Column(name = "PES_ENDERECO", length = 100)
    private String pes_endereco;
    
    @Column(name = "PES_NUMERO", length = 10)
    private String pes_numero;
    
    @Column(name = "PES_COMPLEMENTO", length = 50)
    private String pes_complemento;
    
    @Column(name = "PES_BAIRRO", length = 50)
    private String pes_bairro;
    
    @Column(name = "PES_CIDADE", length = 50)
    private String pes_cidade;
    
    @Column(name = "PES_UF", length = 2)
    private String pes_uf;
    
    @Column(name = "PES_CEP", length = 10)
    private String pes_cep;
    
    @Column(name = "PES_FONE1", length = 15)
    private String pes_fone1;
    
    @Column(name = "PES_FONE2", length = 15)
    private String pes_fone2;
    
    @Column(name = "PES_CELULAR", length = 15)
    private String pes_celular;
    
    @Column(name = "PES_SITE", length = 100)
    private String pes_site;
    
    @Column(name = "PES_EMAIL", length = 100)
    private String pes_email;
    
    @Column(name = "PES_ATIVO", length = 1)
    private String pes_ativo;

    public PessoaModel() {
    }

    public PessoaModel(int pes_codigo, String pes_nome, String pes_fantasia,
            String pes_fisica, String pes_cpfCnpj, String pes_rgie,
            LocalDate pes_cadastro, String pes_endereco, String pes_numero,
            String pes_complemento, String pes_bairro, String pes_cidade,
            String pes_uf, String pes_cep, String pes_fone1, String pes_fone2,
            String pes_celular, String pes_site, String pes_email,
            String pes_ativo) {
        this.pes_codigo = pes_codigo;
        this.pes_nome = pes_nome;
        this.pes_fantasia = pes_fantasia;
        this.pes_fisica = pes_fisica;
        this.pes_cpfCnpj = pes_cpfCnpj;
        this.pes_rgie = pes_rgie;
        this.pes_cadastro = pes_cadastro;
        this.pes_endereco = pes_endereco;
        this.pes_numero = pes_numero;
        this.pes_complemento = pes_complemento;
        this.pes_bairro = pes_bairro;
        this.pes_cidade = pes_cidade;
        this.pes_uf = pes_uf;
        this.pes_cep = pes_cep;
        this.pes_fone1 = pes_fone1;
        this.pes_fone2 = pes_fone2;
        this.pes_celular = pes_celular;
        this.pes_site = pes_site;
        this.pes_email = pes_email;
        this.pes_ativo = pes_ativo;
    }

    public int getPes_codigo() {
        return pes_codigo;
    }

    public void setPes_codigo(int pes_codigo) {
        this.pes_codigo = pes_codigo;
    }

    public String getPes_nome() {
        return pes_nome;
    }

    public void setPes_nome(String pes_nome) {
        this.pes_nome = pes_nome;
    }

    public String getPes_fantasia() {
        return pes_fantasia;
    }

    public void setPes_fantasia(String pes_fantasia) {
        this.pes_fantasia = pes_fantasia;
    }

    public String getPes_fisica() {
        return pes_fisica;
    }

    public void setPes_fisica(String pes_fisica) {
        this.pes_fisica = pes_fisica;
    }

    public String getPes_cpfCnpj() {
        return pes_cpfCnpj;
    }

    public void setPes_cpfCnpj(String pes_cpfCnpj) {
        this.pes_cpfCnpj = pes_cpfCnpj;
    }

    public String getPes_rgie() {
        return pes_rgie;
    }

    public void setPes_rgie(String pes_rgie) {
        this.pes_rgie = pes_rgie;
    }

    public LocalDate getPes_cadastro() {
        return pes_cadastro;
    }

    public void setPes_cadastro(LocalDate pes_cadastro) {
        this.pes_cadastro = pes_cadastro;
    }

    public String getPes_endereco() {
        return pes_endereco;
    }

    public void setPes_endereco(String pes_endereco) {
        this.pes_endereco = pes_endereco;
    }

    public String getPes_numero() {
        return pes_numero;
    }

    public void setPes_numero(String pes_numero) {
        this.pes_numero = pes_numero;
    }

    public String getPes_complemento() {
        return pes_complemento;
    }

    public void setPes_complemento(String pes_complemento) {
        this.pes_complemento = pes_complemento;
    }

    public String getPes_bairro() {
        return pes_bairro;
    }

    public void setPes_bairro(String pes_bairro) {
        this.pes_bairro = pes_bairro;
    }

    public String getPes_cidade() {
        return pes_cidade;
    }

    public void setPes_cidade(String pes_cidade) {
        this.pes_cidade = pes_cidade;
    }

    public String getPes_uf() {
        return pes_uf;
    }

    public void setPes_uf(String pes_uf) {
        this.pes_uf = pes_uf;
    }

    public String getPes_cep() {
        return pes_cep;
    }

    public void setPes_cep(String pes_cep) {
        this.pes_cep = pes_cep;
    }

    public String getPes_fone1() {
        return pes_fone1;
    }

    public void setPes_fone1(String pes_fone1) {
        this.pes_fone1 = pes_fone1;
    }

    public String getPes_fone2() {
        return pes_fone2;
    }

    public void setPes_fone2(String pes_fone2) {
        this.pes_fone2 = pes_fone2;
    }

    public String getPes_celular() {
        return pes_celular;
    }

    public void setPes_celular(String pes_celular) {
        this.pes_celular = pes_celular;
    }

    public String getPes_site() {
        return pes_site;
    }

    public void setPes_site(String pes_site) {
        this.pes_site = pes_site;
    }

    public String getPes_email() {
        return pes_email;
    }

    public void setPes_email(String pes_email) {
        this.pes_email = pes_email;
    }

    public String getPes_ativo() {
        return pes_ativo;
    }

    public void setPes_ativo(String pes_ativo) {
        this.pes_ativo = pes_ativo;
    }

}
