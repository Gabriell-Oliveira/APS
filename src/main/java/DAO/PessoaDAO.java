package DAO;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import br.com.gabriel.model.Pessoa;
import br.com.gabriel.util.JPAUtil;

public class PessoaDAO {

    public void salvar(Pessoa pessoa) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            if (pessoa.getId() == null) {
                em.persist(pessoa);
            } else {
                em.merge(pessoa);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public List<Pessoa> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        TypedQuery<Pessoa> query = em.createNamedQuery("Pessoa.listarTodos", Pessoa.class);
        List<Pessoa> lista = query.getResultList();
        em.close();
        return lista;
    }

    public List<Pessoa> filtrarPorIdade(int idade) {
        EntityManager em = JPAUtil.getEntityManager();
        TypedQuery<Pessoa> query = em.createNamedQuery("Pessoa.filtrarPorIdade", Pessoa.class);
        query.setParameter("idade", idade);
        List<Pessoa> lista = query.getResultList();
        em.close();
        return lista;
    }
}