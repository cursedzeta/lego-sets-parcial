package utnfc.isi.back.lego.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "LEGO_SETS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LegoSet {

    @Id
    @SequenceGenerator(name = "seq_lego_set", sequenceName = "SEQ_LEGO_SET_ID", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_lego_set")
    @Column(name = "ID_SET")
    private Integer idSet;

    @Column(name = "PROD_ID", nullable = false)
    private Integer prodId;

    @Column(name = "SET_NAME", nullable = false, length = 200)
    private String setName;

    @Column(name = "PROD_DESC", length = 1000)
    private String prodDesc;

    @Column(name = "REVIEW_DIFFICULTY", length = 50)
    private String reviewDifficulty;

    @Column(name = "PIECE_COUNT")
    private Integer pieceCount;

    @Column(name = "STAR_RATING")
    private Double starRating;

    @Column(name = "LIST_PRICE")
    private Double listPrice;

    @ManyToOne(optional = false)
    @JoinColumn(name = "THEME_ID", referencedColumnName = "ID_THEME")
    private Theme theme;

    @ManyToOne(optional = false)
    @JoinColumn(name = "AGE_GROUP_ID", referencedColumnName = "ID_AGE_GROUP")
    private AgeGroup ageGroup;

    @ManyToOne(optional = false)
    @JoinColumn(name = "COUNTRY_ID", referencedColumnName = "ID_COUNTRY")
    private Country country;
}