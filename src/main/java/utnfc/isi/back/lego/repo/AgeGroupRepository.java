package utnfc.isi.back.lego.repo;

import utnfc.isi.back.lego.domain.AgeGroup;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class AgeGroupRepository implements CrudRepository<AgeGroup, Integer> {

    private final EntityManager entityManager;

    public AgeGroupRepository(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public AgeGroup findById(Integer id) {
        return entityManager.find(AgeGroup.class, id);
    }

    @Override
    public List<AgeGroup> findAll() {
        TypedQuery<AgeGroup> query = entityManager.createQuery("SELECT a FROM AgeGroup a", AgeGroup.class);
        return query.getResultList();
    }

    @Override
    public AgeGroup save(AgeGroup ageGroup) {
        entityManager.getTransaction().begin();
        entityManager.persist(ageGroup);
        entityManager.getTransaction().commit();
        return ageGroup;
    }

    @Override
    public void delete(AgeGroup ageGroup) {
        entityManager.getTransaction().begin();
        entityManager.remove(entityManager.contains(ageGroup) ? ageGroup : entityManager.merge(ageGroup));
        entityManager.getTransaction().commit();
    }
}