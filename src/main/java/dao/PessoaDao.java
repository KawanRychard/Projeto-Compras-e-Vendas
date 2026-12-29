package dao;

import java.util.ArrayList;
import java.util.List;
import model.PessoaModel;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

public class PessoaDao implements GenericDao<PessoaModel> {

    @Override
    public void incluir(PessoaModel objModel) throws Exception {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction t = session.beginTransaction();

            // Garante que o ID seja nulo para nova inserção
            objModel.setPes_codigo(0);

            session.persist(objModel);
            t.commit();
        }
    }

    @Override
    public void alterar(PessoaModel objModel) throws Exception {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction t = session.beginTransaction();
            session.merge(objModel); // Mudar persist para merge para atualização
            t.commit();
        }
    }

    @Override
    public ArrayList<PessoaModel> consultar(String filtro) {
        String hql = "from " + PessoaModel.class.getName();
        if (filtro != null && !filtro.trim().isEmpty()) {
            hql += " " + filtro;
        }

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Removida transação desnecessária para operação de leitura
            List<PessoaModel> resultList = session.createQuery(hql, PessoaModel.class).getResultList();
            return new ArrayList<>(resultList);
        }
    }

    @Override
    public void excluir(PessoaModel objModel) throws Exception {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
        Transaction t = session.beginTransaction();
        
        // Para garantir que o objeto está no contexto de persistência
        PessoaModel managedEntity = session.merge(objModel);
        session.remove(managedEntity);
        
        t.commit();
    }
    }

    @Override
    public PessoaModel get(Integer id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        return (PessoaModel) session.getReference(PessoaModel.class, id);
    }
}
