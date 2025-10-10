package utnfc.isi.back.lego.repo;

import utnfc.isi.back.lego.domain.AgeGroup;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class JpaAgeGroupRepository extends JpaRepositoryBase<AgeGroup, Integer> {

    public JpaAgeGroupRepository() {
        super(AgeGroup.class);
    }

    public AgeGroup findByName(String name) {
        var em = em();
        try {
            TypedQuery<AgeGroup> q = em.createQuery(
                    "select ag from AgeGroup ag where ag.name = :name", AgeGroup.class);
            q.setParameter("name", name);
            var results = q.getResultList();
            return results.isEmpty() ? null : results.get(0);
        } finally {
            em.close();
        }
    }

    public List<AgeGroup> findSuitableForAge(Integer age) {
        var em = em();
        try {
            TypedQuery<AgeGroup> q = em.createQuery(
                    "select ag from AgeGroup ag", AgeGroup.class);
            List<AgeGroup> allGroups = q.getResultList();

            // Filter in Java using the matchesAge method
            return allGroups.stream()
                    .filter(ag -> ag.matchesAge(age))
                    .toList();
        } finally {
            em.close();
        }
    }

    public List<AgeGroup> findForAge(Integer age) {
        return findSuitableForAge(age);
    }
}