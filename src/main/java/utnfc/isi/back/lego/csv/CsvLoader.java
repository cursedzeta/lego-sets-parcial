package utnfc.isi.back.lego.csv;

import com.opencsv.bean.CsvToBeanBuilder;
import com.opencsv.enums.CSVReaderNullFieldIndicator;
import com.opencsv.CSVParser;

import java.io.FileReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

public final class CsvLoader {
    private CsvLoader() {
    }

    public static List<CsvLegoSetRow> readFromFile(String path) throws Exception {
        try (var fr = new FileReader(path, StandardCharsets.UTF_8)) {
            return new CsvToBeanBuilder<CsvLegoSetRow>(fr)
                    .withType(CsvLegoSetRow.class)
                    .withSeparator(';')
                    .withIgnoreQuotations(true)
                    .withQuoteChar(CSVParser.NULL_CHARACTER)
                    .withIgnoreLeadingWhiteSpace(true)
                    .withFieldAsNull(CSVReaderNullFieldIndicator.EMPTY_SEPARATORS)
                    .build()
                    .parse();
        }
    }

    public static List<CsvLegoSetRow> readFromClasspath(String resourcePath) throws Exception {
        InputStream is = CsvLoader.class.getResourceAsStream(resourcePath);
        if (is == null) {
            throw new IllegalArgumentException("Resource not found: " + resourcePath);
        }

        try (var isr = new InputStreamReader(is, StandardCharsets.UTF_8)) {
            return new CsvToBeanBuilder<CsvLegoSetRow>(isr)
                    .withType(CsvLegoSetRow.class)
                    .withSeparator(';')
                    .withIgnoreQuotations(true)
                    .withQuoteChar(CSVParser.NULL_CHARACTER)
                    .withIgnoreLeadingWhiteSpace(true)
                    .withFieldAsNull(CSVReaderNullFieldIndicator.EMPTY_SEPARATORS)
                    .build()
                    .parse();
        }
    }
}