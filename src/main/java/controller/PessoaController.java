package controller;

import dao.PessoaDao;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.PessoaModel;
import relatorios.PessoaRelatorio;

public class PessoaController implements GenericController<PessoaModel> {

    PessoaDao pessoadao;

    public PessoaController() {
        pessoadao = new PessoaDao();
    }

    @Override
    public void incluir(PessoaModel obj) throws Exception {
        pessoadao.incluir(obj);
    }

    @Override
    public void alterar(PessoaModel obj) throws Exception {
        pessoadao.alterar(obj);
    }

    @Override
    public void excluir(PessoaModel obj) throws Exception {
        pessoadao.excluir(obj);
    }

    @Override
    public ArrayList<PessoaModel> consultar(String filtro) {
        return pessoadao.consultar(filtro);
    }

    @Override
    public void gravar(PessoaModel obj, String operacao) throws Exception {
        if (operacao.equals("incluir")) {
            incluir(obj);
        } else {
            alterar(obj);
        }
    }

    @Override
    public Exception imprimir() {
        Exception retorno = null;
        try {
            PessoaRelatorio relatorio = new PessoaRelatorio();

            Map<String, Object> parametros = new HashMap<>();

            // Adicione parâmetros necessários se houver
            // parametros.put("PARAMETRO_EXEMPLO", "valor");
            List<PessoaModel> dados = consultar("");

            relatorio.gerarRelatorio(dados);

        } catch (Exception ex) {
            retorno = ex;
            ex.printStackTrace(); // Para debug
        }

        return retorno;
    }

}
