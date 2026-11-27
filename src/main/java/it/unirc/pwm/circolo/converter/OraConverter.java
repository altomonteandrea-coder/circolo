package it.unirc.pwm.circolo.converter;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Map;

import org.apache.struts2.conversion.TypeConversionException;
import org.apache.struts2.util.StrutsTypeConverter;

// Convertitore di tipo: trasforma il testo "21:00" che arriva dal form in un LocalTime
// (e viceversa quando il valore va rimesso nel form).
// Si collega a un campo con il file NomeAction-conversion.properties.
@SuppressWarnings("rawtypes")
public class OraConverter extends StrutsTypeConverter {

	private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("HH:mm");

	// dal form all'action: "21:00" -> LocalTime
	@Override
	public Object convertFromString(Map context, String[] values, Class toClass) {
		if (values == null || values.length == 0 || values[0].isEmpty())
			return null;
		try {
			return LocalTime.parse(values[0], FORMATO);
		} catch (DateTimeParseException e) {
			// Struts la trasforma in un errore sul campo (messaggio in package.properties)
			throw new TypeConversionException("Ora non valida: " + values[0]);
		}
	}

	// dall'action al form: LocalTime -> "21:00"
	@Override
	public String convertToString(Map context, Object o) {
		if (o instanceof LocalTime)
			return ((LocalTime) o).format(FORMATO);
		return "";
	}
}