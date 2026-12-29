package controller;

import dao.CompraDao;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.CompraModel;
import relatorios.CompraRelatorio;

public class CompraController implements GenericController<CompraModel> {

    CompraDao compradao;

    public CompraController() {
        compradao = new CompraDao();
    }

    @Override
    public void incluir(CompraModel obj) throws Exception {
        compradao.incluir(obj);
    }

    @Override
    public void alterar(CompraModel obj) throws Exception {
        compradao.alterar(obj);
    }

    @Override
    public void excluir(CompraModel obj) throws Exception {
        compradao.excluir(obj);
    }

    @Override
    public ArrayList<CompraModel> consultar(String filtro) {
        return compradao.consultar(filtro);
    }

    @Override
    public void gravar(CompraModel obj, String operacao) throws Exception {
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
            CompraRelatorio relatorio = new CompraRelatorio();

            Map<String, Object> parametros = new HashMap<>();

            // Adicione parâmetros necessários se houver
            // parametros.put("PARAMETRO_EXEMPLO", "valor");
            List<CompraModel> dados = consultar("");

            relatorio.gerarRelatorio(dados);

        } catch (Exception ex) {
            retorno = ex;
            ex.printStackTrace(); // Para debug
        }

        return retorno;
    }

}
