package utnfc.isi.back.lego.csv;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvCustomBindByName;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CsvLegoSetRow {

    @CsvBindByName(column = "prod_id")
    private String prodIdStr;

    @CsvBindByName(column = "set_name")
    private String setName;

    @CsvBindByName(column = "prod_desc")
    private String prodDesc;

    @CsvBindByName(column = "theme_name")
    private String themeName;

    @CsvBindByName(column = "age_group_code")
    private String ageGroupCode;

    @CsvBindByName(column = "country_code")
    private String countryCode;

    @CsvBindByName(column = "review_difficulty")
    private String reviewDifficulty;

    @CsvCustomBindByName(column = "piece_count", converter = IntegerConverter.class)
    private Integer pieceCount;

    @CsvCustomBindByName(column = "star_rating", converter = DoubleConverter.class)
    private Double starRating;

    @CsvCustomBindByName(column = "list_price", converter = DoubleConverter.class)
    private Double listPrice;

    // Método para obtener prodId como Integer
    public Integer getProdId() {
        if (prodIdStr == null || prodIdStr.trim().isEmpty()) {
            return null;
        }
        try {
            return Integer.parseInt(prodIdStr.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    // Métodos de compatibilidad para el nuevo formato
    public String getTheme() {
        return themeName;
    }

    public String getAgeGroup() {
        return ageGroupCode;
    }

    public String getCountry() {
        return countryCode;
    }
}