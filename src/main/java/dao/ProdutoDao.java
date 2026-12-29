package dao;

import java.util.ArrayList;
import java.util.List;
import model.ProdutoModel;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

public class ProdutoDao implements GenericDao<ProdutoModel> {

    @Override
    public void incluir(ProdutoModel objModel) throws Exception {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction t = session.beginTransaction();

            // Garante que o ID seja nulo para nova inserção
            objModel.setPro_codigo(0);

            session.persist(objModel);
            t.commit();
        }
    }

    @Override
    public void alterar(ProdutoModel objModel) throws Exception {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction t = session.beginTransaction();
            // Preserva data de cadastro se não informada
            ProdutoModel existente = session.get(ProdutoModel.class, objModel.getPro_codigo());
            if (existente != null && objModel.getPro_cadastro() == null) {
                objModel.setPro_cadastro(existente.getPro_cadastro());
            }
            session.merge(objModel);
            t.commit();
        }
    }

    @Override
    public ArrayList<ProdutoModel> consultar(String filtro) {
        String hql = "from " + ProdutoModel.class.getName();
        if (filtro != null && !filtro.trim().isEmpty()) {
            hql += " " + filtro;
        }
        hql += " order by pro_codigo";
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Removida transação desnecessária para operação de leitura
            List<ProdutoModel> resultList = session.createQuery(hql, ProdutoModel.class).getResultList();
            return new ArrayList<>(resultList);
        }
    }

    @Override
    public void excluir(ProdutoModel objModel) throws Exception {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
        Transaction t = session.beginTransaction();

        // Verificações de integridade referencial: não permitir exclusão se houver movimentações
        Long qtdCompraItens = session.createQuery(
                "select count(cp) from CompraProdutoModel cp where cp.pro_codigo = :id",
                Long.class)
            .setParameter("id", objModel.getPro_codigo())
            .uniqueResult();

        Long qtdVendaItens = session.createQuery(
                "select count(vp) from VendaProdutoModel vp where vp.pro_codigo = :id",
                Long.class)
            .setParameter("id", objModel.getPro_codigo())
            .uniqueResult();

        if ((qtdCompraItens != null && qtdCompraItens > 0) || (qtdVendaItens != null && qtdVendaItens > 0)) {
            t.rollback();
            throw new Exception("Produto não pode ser excluído: existem registros em compras ou vendas.");
        }

        // Para garantir que o objeto está no contexto de persistência
        ProdutoModel managedEntity = session.merge(objModel);
        session.remove(managedEntity);

        t.commit();
    }
    }

    @Override
    public ProdutoModel get(Integer id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        return (ProdutoModel) session.getReference(ProdutoModel.class, id);
    }
}
