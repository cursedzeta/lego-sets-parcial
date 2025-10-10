package utnfc.isi.back.lego.repo;

import utnfc.isi.back.lego.domain.Theme;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class JpaThemeRepository extends JpaRepositoryBase<Theme, Integer> {

    public JpaThemeRepository() {
        super(Theme.class);
    }

    public Theme findByName(String name) {
        var em = em();
        try {
            TypedQuery<Theme> q = em.createQuery(
                    "select t from Theme t where t.name = :name", Theme.class);
            q.setParameter("name", name);
            var results = q.getResultList();
            return results.isEmpty() ? null : results.get(0);
        } finally {
            em.close();
        }
    }

    public List<Theme> findByNameContaining(String namePart) {
        var em = em();
        try {
            TypedQuery<Theme> q = em.createQuery(
                    "select t from Theme t where lower(t.name) like lower(:namePart)", Theme.class);
            q.setParameter("namePart", "%" + namePart + "%");
            return q.getResultList();
        } finally {
            em.close();
        }
    }
}