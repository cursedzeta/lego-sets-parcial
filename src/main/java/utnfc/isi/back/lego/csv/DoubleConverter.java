package utnfc.isi.back.lego.csv;

import com.opencsv.bean.AbstractBeanField;

public class DoubleConverter extends AbstractBeanField<Double, String> {
    @Override
    protected Double convert(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        try {
            return Double.parseDouble(value.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}