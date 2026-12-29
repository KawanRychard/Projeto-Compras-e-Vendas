package controller;

import dao.VendaProdutoDao;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.VendaProdutoModel;
import relatorios.VendaProdutoRelatorio;

public class VendaProdutoController implements GenericController<VendaProdutoModel> {

    VendaProdutoDao vendaprodutodao;

    public VendaProdutoController() {
        vendaprodutodao = new VendaProdutoDao();
    }

    @Override
    public void incluir(VendaProdutoModel obj) throws Exception {
        vendaprodutodao.incluir(obj);
    }

    @Override
    public void alterar(VendaProdutoModel obj) throws Exception {
        vendaprodutodao.alterar(obj);
    }

    @Override
    public void excluir(VendaProdutoModel obj) throws Exception {
        vendaprodutodao.excluir(obj);
    }

    @Override
    public ArrayList<VendaProdutoModel> consultar(String filtro) {
        return vendaprodutodao.consultar(filtro);
    }

    @Override
    public void gravar(VendaProdutoModel obj, String operacao) throws Exception {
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
            VendaProdutoRelatorio relatorio = new VendaProdutoRelatorio();

            Map<String, Object> parametros = new HashMap<>();

            // Adicione parâmetros necessários se houver
            // parametros.put("PARAMETRO_EXEMPLO", "valor");
            List<VendaProdutoModel> dados = consultar("");

            relatorio.gerarRelatorio(dados);

        } catch (Exception ex) {
            retorno = ex;
            ex.printStackTrace(); // Para debug
        }

        return retorno;
    }

}
