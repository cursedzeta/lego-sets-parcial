package utnfc.isi.back.lego.domain;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AgeGroupTest {

    private AgeGroup ageGroup;

    @BeforeEach
    public void setUp() {
        ageGroup = new AgeGroup();
    }

    @Test
    public void testMatchesExactAge() {
        ageGroup.setCode("12");
        ageGroup.setMinAge(12);
        ageGroup.setMaxAge(12);
        assertTrue(ageGroup.matchesAge(12));
        assertFalse(ageGroup.matchesAge(11));
        assertFalse(ageGroup.matchesAge(13));
    }

    @Test
    public void testMatchesAgeRange() {
        ageGroup.setCode("6-12");
        ageGroup.setMinAge(6);
        ageGroup.setMaxAge(12);
        assertTrue(ageGroup.matchesAge(6));
        assertTrue(ageGroup.matchesAge(9));
        assertTrue(ageGroup.matchesAge(12));
        assertFalse(ageGroup.matchesAge(5));
        assertFalse(ageGroup.matchesAge(13));
    }

    @Test
    public void testMatchesOpenEndedAge() {
        ageGroup.setCode("13+");
        ageGroup.setMinAge(13);
        ageGroup.setMaxAge(null); // No upper limit
        assertTrue(ageGroup.matchesAge(13));
        assertTrue(ageGroup.matchesAge(20));
        assertFalse(ageGroup.matchesAge(12));
    }
}