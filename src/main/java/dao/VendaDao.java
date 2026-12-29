package dao;

import java.util.ArrayList;
import java.util.List;
import model.VendaModel;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

public class VendaDao implements GenericDao<VendaModel> {

    @Override
    public void incluir(VendaModel objModel) throws Exception {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction t = session.beginTransaction();

            // Garante que o ID seja nulo para nova inserção
            objModel.setVda_codigo(0);

            session.persist(objModel);
            t.commit();
        }
    }

    @Override
    public void alterar(VendaModel objModel) throws Exception {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction t = session.beginTransaction();
            session.merge(objModel); // Mudar persist para merge para atualização
            t.commit();
        }
    }

    @Override
    public ArrayList<VendaModel> consultar(String filtro) {
        String hql = "from " + VendaModel.class.getName();
        if (filtro != null && !filtro.trim().isEmpty()) {
            hql += " " + filtro;
        }
        // Always keep results ordered by primary key to maintain stable table position
        hql += " order by vda_codigo";

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Removida transação desnecessária para operação de leitura
            List<VendaModel> resultList = session.createQuery(hql, VendaModel.class).getResultList();
            return new ArrayList<>(resultList);
        }
    }

    @Override
    public void excluir(VendaModel objModel) throws Exception {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
        Transaction t = session.beginTransaction();
        
        // Para garantir que o objeto está no contexto de persistência
        VendaModel managedEntity = session.merge(objModel);
        session.remove(managedEntity);
        
        t.commit();
    }
    }

    @Override
    public VendaModel get(Integer id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        return (VendaModel) session.getReference(VendaModel.class, id);
    }
}
