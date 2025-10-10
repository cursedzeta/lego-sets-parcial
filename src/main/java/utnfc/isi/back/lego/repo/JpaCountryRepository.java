package utnfc.isi.back.lego.repo;

import utnfc.isi.back.lego.domain.Country;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class JpaCountryRepository extends JpaRepositoryBase<Country, Integer> {

    public JpaCountryRepository() {
        super(Country.class);
    }

    public Country findByCode(String code) {
        var em = em();
        try {
            TypedQuery<Country> q = em.createQuery(
                    "select c from Country c where c.code = :code", Country.class);
            q.setParameter("code", code);
            var results = q.getResultList();
            return results.isEmpty() ? null : results.get(0);
        } finally {
            em.close();
        }
    }

    public List<Country> findByNameContaining(String namePart) {
        var em = em();
        try {
            TypedQuery<Country> q = em.createQuery(
                    "select c from Country c where lower(c.name) like lower(:namePart)", Country.class);
            q.setParameter("namePart", "%" + namePart + "%");
            return q.getResultList();
        } finally {
            em.close();
        }
    }
}