package utnfc.isi.back.lego.repo;

import utnfc.isi.back.lego.domain.Country;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class CountryRepository implements CrudRepository<Country, Integer> {

    private final EntityManager entityManager;

    public CountryRepository(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public Country save(Country country) {
        entityManager.getTransaction().begin();
        entityManager.persist(country);
        entityManager.getTransaction().commit();
        return country;
    }

    @Override
    public Country findById(Integer id) {
        return entityManager.find(Country.class, id);
    }

    @Override
    public List<Country> findAll() {
        TypedQuery<Country> query = entityManager.createQuery("SELECT c FROM Country c", Country.class);
        return query.getResultList();
    }

    @Override
    public void delete(Country country) {
        entityManager.getTransaction().begin();
        entityManager.remove(entityManager.contains(country) ? country : entityManager.merge(country));
        entityManager.getTransaction().commit();
    }

    public Country update(Country country) {
        entityManager.getTransaction().begin();
        Country updated = entityManager.merge(country);
        entityManager.getTransaction().commit();
        return updated;
    }
}