package controller;

import dao.CompraProdutoDao;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.CompraProdutoModel;
import relatorios.CompraProdutoRelatorio;

public class CompraProdutoController implements GenericController<CompraProdutoModel> {

    CompraProdutoDao compraprodutodao;

    public CompraProdutoController() {
        compraprodutodao = new CompraProdutoDao();
    }

    @Override
    public void incluir(CompraProdutoModel obj) throws Exception {
        compraprodutodao.incluir(obj);
    }

    @Override
    public void alterar(CompraProdutoModel obj) throws Exception {
        compraprodutodao.alterar(obj);
    }

    @Override
    public void excluir(CompraProdutoModel obj) throws Exception {
        compraprodutodao.excluir(obj);
    }

    @Override
    public ArrayList<CompraProdutoModel> consultar(String filtro) {
        return compraprodutodao.consultar(filtro);
    }

    @Override
    public void gravar(CompraProdutoModel obj, String operacao) throws Exception {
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
            CompraProdutoRelatorio relatorio = new CompraProdutoRelatorio();

            Map<String, Object> parametros = new HashMap<>();

            // Adicione parâmetros necessários se houver
            // parametros.put("PARAMETRO_EXEMPLO", "valor");
            List<CompraProdutoModel> dados = consultar("");

            relatorio.gerarRelatorio(dados);

        } catch (Exception ex) {
            retorno = ex;
            ex.printStackTrace(); // Para debug
        }

        return retorno;
    }

}
