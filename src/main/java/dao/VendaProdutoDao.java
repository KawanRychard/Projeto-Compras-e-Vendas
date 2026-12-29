package dao;

import java.util.ArrayList;
import java.util.List;
import model.VendaProdutoModel;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

public class VendaProdutoDao implements GenericDao<VendaProdutoModel> {

    @Override
    public void incluir(VendaProdutoModel objModel) throws Exception {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction t = session.beginTransaction();

            // Garante que o ID seja nulo para nova inserção
            objModel.setVep_codigo(0);

            session.persist(objModel);
            t.commit();
        }
    }

    @Override
    public void alterar(VendaProdutoModel objModel) throws Exception {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction t = session.beginTransaction();
            session.merge(objModel); // Mudar persist para merge para atualização
            t.commit();
        }
    }

    @Override
    public ArrayList<VendaProdutoModel> consultar(String filtro) {
        String hql = "from " + VendaProdutoModel.class.getName();
        if (filtro != null && !filtro.trim().isEmpty()) {
            hql += " " + filtro;
        }

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Removida transação desnecessária para operação de leitura
            List<VendaProdutoModel> resultList = session.createQuery(hql, VendaProdutoModel.class).getResultList();
            return new ArrayList<>(resultList);
        }
    }

    @Override
    public void excluir(VendaProdutoModel objModel) throws Exception {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
        Transaction t = session.beginTransaction();
        
        // Para garantir que o objeto está no contexto de persistência
        VendaProdutoModel managedEntity = session.merge(objModel);
        session.remove(managedEntity);
        
        t.commit();
    }
    }

    @Override
    public VendaProdutoModel get(Integer id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        return (VendaProdutoModel) session.getReference(VendaProdutoModel.class, id);
    }
}
