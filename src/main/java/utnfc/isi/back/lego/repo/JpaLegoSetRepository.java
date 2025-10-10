package utnfc.isi.back.lego.repo;

import utnfc.isi.back.lego.domain.LegoSet;
import utnfc.isi.back.lego.domain.Theme;
import utnfc.isi.back.lego.domain.AgeGroup;
import utnfc.isi.back.lego.domain.Country;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class JpaLegoSetRepository extends JpaRepositoryBase<LegoSet, Integer> {

    public JpaLegoSetRepository() {
        super(LegoSet.class);
    }

    public List<LegoSet> findByTheme(Theme theme) {
        var em = em();
        try {
            TypedQuery<LegoSet> q = em.createQuery(
                    "select ls from LegoSet ls where ls.theme = :theme", LegoSet.class);
            q.setParameter("theme", theme);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public List<LegoSet> findByAgeGroup(AgeGroup ageGroup) {
        var em = em();
        try {
            TypedQuery<LegoSet> q = em.createQuery(
                    "select ls from LegoSet ls where ls.ageGroup = :ageGroup", LegoSet.class);
            q.setParameter("ageGroup", ageGroup);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public List<LegoSet> findByCountry(Country country) {
        var em = em();
        try {
            TypedQuery<LegoSet> q = em.createQuery(
                    "select ls from LegoSet ls where ls.country = :country", LegoSet.class);
            q.setParameter("country", country);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public List<LegoSet> findByNameContaining(String namePart) {
        var em = em();
        try {
            TypedQuery<LegoSet> q = em.createQuery(
                    "select ls from LegoSet ls where lower(ls.name) like lower(:namePart)", LegoSet.class);
            q.setParameter("namePart", "%" + namePart + "%");
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public List<LegoSet> findByPiecesRange(Integer minPieces, Integer maxPieces) {
        var em = em();
        try {
            TypedQuery<LegoSet> q = em.createQuery(
                    "select ls from LegoSet ls where ls.pieces >= :minPieces and ls.pieces <= :maxPieces",
                    LegoSet.class);
            q.setParameter("minPieces", minPieces);
            q.setParameter("maxPieces", maxPieces);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public List<LegoSet> findByYear(Integer year) {
        var em = em();
        try {
            TypedQuery<LegoSet> q = em.createQuery(
                    "select ls from LegoSet ls where ls.year = :year", LegoSet.class);
            q.setParameter("year", year);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public List<LegoSet> findTop5ByStarRating() {
        var em = em();
        try {
            TypedQuery<LegoSet> q = em.createQuery(
                    "select ls from LegoSet ls order by ls.starRating desc", LegoSet.class);
            q.setMaxResults(5);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public List<LegoSet> findByPriceRange(Double minPrice, Double maxPrice) {
        var em = em();
        try {
            TypedQuery<LegoSet> q = em.createQuery(
                    "select ls from LegoSet ls where ls.listPrice >= :minPrice and ls.listPrice <= :maxPrice",
                    LegoSet.class);
            q.setParameter("minPrice", minPrice);
            q.setParameter("maxPrice", maxPrice);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    // === NUEVOS MÉTODOS PARA ESTADÍSTICAS ===

    public List<LegoSet> findTop5MostExpensive() {
        var em = em();
        try {
            TypedQuery<LegoSet> q = em.createQuery(
                    "select ls from LegoSet ls order by ls.listPrice desc", LegoSet.class);
            q.setMaxResults(5);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public List<LegoSet> findByPriceRangeOrderByRating(Double minPrice, Double maxPrice) {
        var em = em();
        try {
            TypedQuery<LegoSet> q = em.createQuery(
                    "select ls from LegoSet ls where ls.listPrice >= :minPrice and ls.listPrice <= :maxPrice order by ls.starRating desc",
                    LegoSet.class);
            q.setParameter("minPrice", minPrice);
            q.setParameter("maxPrice", maxPrice);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public Double getAveragePriceByAgeGroup(AgeGroup ageGroup) {
        var em = em();
        try {
            TypedQuery<Double> q = em.createQuery(
                    "select avg(ls.listPrice) from LegoSet ls where ls.ageGroup = :ageGroup", Double.class);
            q.setParameter("ageGroup", ageGroup);
            return q.getSingleResult();
        } finally {
            em.close();
        }
    }

    public Double getAverageRatingByTheme(Theme theme) {
        var em = em();
        try {
            TypedQuery<Double> q = em.createQuery(
                    "select avg(ls.starRating) from LegoSet ls where ls.theme = :theme", Double.class);
            q.setParameter("theme", theme);
            return q.getSingleResult();
        } finally {
            em.close();
        }
    }
}