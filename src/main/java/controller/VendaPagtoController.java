package controller;

import dao.VendaPagtoDao;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.VendaPagtoModel;
import relatorios.VendaPagtoRelatorio;

public class VendaPagtoController implements GenericController<VendaPagtoModel> {

    VendaPagtoDao vendapagtodao;

    public VendaPagtoController() {
        vendapagtodao = new VendaPagtoDao();
    }

    @Override
    public void incluir(VendaPagtoModel obj) throws Exception {
        vendapagtodao.incluir(obj);
    }

    @Override
    public void alterar(VendaPagtoModel obj) throws Exception {
        vendapagtodao.alterar(obj);
    }

    @Override
    public void excluir(VendaPagtoModel obj) throws Exception {
        vendapagtodao.excluir(obj);
    }

    @Override
    public ArrayList<VendaPagtoModel> consultar(String filtro) {
        return vendapagtodao.consultar(filtro);
    }

    @Override
    public void gravar(VendaPagtoModel obj, String operacao) throws Exception {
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
            VendaPagtoRelatorio relatorio = new VendaPagtoRelatorio();

            Map<String, Object> parametros = new HashMap<>();

            // Adicione parâmetros necessários se houver
            // parametros.put("PARAMETRO_EXEMPLO", "valor");
            List<VendaPagtoModel> dados = consultar("");

            relatorio.gerarRelatorio(dados);

        } catch (Exception ex) {
            retorno = ex;
            ex.printStackTrace(); // Para debug
        }

        return retorno;
    }

}
