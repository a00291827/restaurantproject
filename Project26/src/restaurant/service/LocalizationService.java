package restaurant.service;

import java.util.Locale;
import java.util.ResourceBundle;

public class LocalizationService {

    public ResourceBundle bundle(Locale locale) {
        return ResourceBundle.getBundle("messages", locale);
    }
}