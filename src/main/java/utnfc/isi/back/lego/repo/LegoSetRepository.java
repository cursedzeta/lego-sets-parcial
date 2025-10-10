package utnfc.isi.back.lego.repo;

import utnfc.isi.back.lego.domain.LegoSet;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class LegoSetRepository implements CrudRepository<LegoSet, Integer> {

    private final EntityManager entityManager;

    public LegoSetRepository(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public LegoSet save(LegoSet legoSet) {
        entityManager.getTransaction().begin();
        entityManager.persist(legoSet);
        entityManager.getTransaction().commit();
        return legoSet;
    }

    @Override
    public LegoSet findById(Integer id) {
        return entityManager.find(LegoSet.class, id);
    }

    @Override
    public List<LegoSet> findAll() {
        TypedQuery<LegoSet> query = entityManager.createQuery("SELECT l FROM LegoSet l", LegoSet.class);
        return query.getResultList();
    }

    @Override
    public void delete(LegoSet legoSet) {
        entityManager.getTransaction().begin();
        entityManager.remove(entityManager.contains(legoSet) ? legoSet : entityManager.merge(legoSet));
        entityManager.getTransaction().commit();
    }
}