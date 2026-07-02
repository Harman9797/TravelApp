package ca.harmandhaliwal.travel.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST)
public class FlyerAlreadyExistsException extends RuntimeException {

    public FlyerAlreadyExistsException(String message){
        super(message);
    }
}
