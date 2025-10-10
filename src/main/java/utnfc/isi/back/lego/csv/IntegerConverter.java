package utnfc.isi.back.lego.csv;

import com.opencsv.bean.AbstractBeanField;

public class IntegerConverter extends AbstractBeanField<Integer, String> {
    @Override
    protected Integer convert(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}