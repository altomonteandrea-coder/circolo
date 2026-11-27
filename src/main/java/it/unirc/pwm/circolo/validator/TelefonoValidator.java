package it.unirc.pwm.circolo.validator;

import java.util.regex.Pattern;

import org.apache.struts2.validator.ValidationException;
import org.apache.struts2.validator.validators.FieldValidatorSupport;

// Validatore personalizzato (come PasswordStrenghtValidator dell'esempio 11):
// controlla con una espressione regolare che il telefono sia valido.
// Per usarlo nella validazione XML va dichiarato in validators.xml.
public class TelefonoValidator extends FieldValidatorSupport {

	// un + facoltativo all'inizio, poi da 9 a 15 tra cifre e spazi (es. "333
	// 1234567", "+39 333 1234567")
	private static final Pattern TELEFONO = Pattern.compile("^\\+?[0-9 ]{9,15}$");

	@Override
	public void validate(Object oggetto) throws ValidationException {
		String telefono = (String) getFieldValue(getFieldName(), oggetto);

		// campo vuoto: non è compito di questo validatore (se è obbligatorio lo dice
		// requiredstring)
		if (telefono == null || telefono.trim().isEmpty())
			return;

		if (!TELEFONO.matcher(telefono.trim()).matches())
			addFieldError(getFieldName(), oggetto); // il messaggio è quello scritto nell'XML
	}
}