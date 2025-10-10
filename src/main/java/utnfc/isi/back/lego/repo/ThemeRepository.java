package utnfc.isi.back.lego.repo;

import utnfc.isi.back.lego.domain.Theme;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class ThemeRepository implements CrudRepository<Theme, Integer> {

    private final EntityManager entityManager;

    public ThemeRepository(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Theme> findAll() {
        TypedQuery<Theme> query = entityManager.createQuery("SELECT t FROM Theme t", Theme.class);
        return query.getResultList();
    }

    @Override
    public Theme findById(Integer id) {
        return entityManager.find(Theme.class, id);
    }

    @Override
    public Theme save(Theme theme) {
        entityManager.getTransaction().begin();
        entityManager.persist(theme);
        entityManager.getTransaction().commit();
        return theme;
    }

    @Override
    public void delete(Theme theme) {
        entityManager.getTransaction().begin();
        entityManager.remove(entityManager.contains(theme) ? theme : entityManager.merge(theme));
        entityManager.getTransaction().commit();
    }
}