package controller;

import dao.FormaPagtoDao;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.FormaPagtoModel;
import relatorios.FormaPagtoRelatorio;

public class FormaPagtoController implements GenericController<FormaPagtoModel> {

    FormaPagtoDao formapagtodao;

    public FormaPagtoController() {
        formapagtodao = new FormaPagtoDao();
    }

    @Override
    public void incluir(FormaPagtoModel obj) throws Exception {
        formapagtodao.incluir(obj);
    }

    @Override
    public void alterar(FormaPagtoModel obj) throws Exception {
        formapagtodao.alterar(obj);
    }

    @Override
    public void excluir(FormaPagtoModel obj) throws Exception {
        formapagtodao.excluir(obj);
    }

    @Override
    public ArrayList<FormaPagtoModel> consultar(String filtro) {
        return formapagtodao.consultar(filtro);
    }

    @Override
    public void gravar(FormaPagtoModel obj, String operacao) throws Exception {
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
            FormaPagtoRelatorio relatorio = new FormaPagtoRelatorio();

            Map<String, Object> parametros = new HashMap<>();

            // Adicione parâmetros necessários se houver
            // parametros.put("PARAMETRO_EXEMPLO", "valor");
            List<FormaPagtoModel> dados = consultar("");

            relatorio.gerarRelatorio(dados);

        } catch (Exception ex) {
            retorno = ex;
            ex.printStackTrace(); // Para debug
        }

        return retorno;
    }

}
