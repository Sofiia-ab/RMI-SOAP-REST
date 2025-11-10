package REST.RESTexceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class ClientNotFoundExceptionAdvice {
	
	@ExceptionHandler(ClientNotFoundException.class)
	@ResponseBody
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public String ClientNotFoundExceptionHandler(ClientNotFoundException e) {
		return String.format("{\"%s\": \"%s\"}", "Erreur", e.getMessage());

}
}