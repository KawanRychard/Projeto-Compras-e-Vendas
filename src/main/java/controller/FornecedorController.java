package controller;

import dao.FornecedorDao;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.FornecedorModel;
import relatorios.FornecedorRelatorio;

public class FornecedorController implements GenericController<FornecedorModel> {

    FornecedorDao fornecedordao;

    public FornecedorController() {
        fornecedordao = new FornecedorDao();
    }

    @Override
    public void incluir(FornecedorModel obj) throws Exception {
        fornecedordao.incluir(obj);
    }

    @Override
    public void alterar(FornecedorModel obj) throws Exception {
        fornecedordao.alterar(obj);
    }

    @Override
    public void excluir(FornecedorModel obj) throws Exception {
        fornecedordao.excluir(obj);
    }

    @Override
    public ArrayList<FornecedorModel> consultar(String filtro) {
        return fornecedordao.consultar(filtro);
    }

    @Override
    public void gravar(FornecedorModel obj, String operacao) throws Exception {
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
            FornecedorRelatorio relatorio = new FornecedorRelatorio();

            Map<String, Object> parametros = new HashMap<>();

            // Adicione parâmetros necessários se houver
            // parametros.put("PARAMETRO_EXEMPLO", "valor");
            List<FornecedorModel> dados = consultar("");

            relatorio.gerarRelatorio(dados);

        } catch (Exception ex) {
            retorno = ex;
            ex.printStackTrace(); // Para debug
        }

        return retorno;
    }

}
