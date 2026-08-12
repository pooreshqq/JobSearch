package kg.attractor.springhw.service;

import kg.attractor.springhw.exception.ErrorResponseBody;
import org.springframework.validation.BindingResult;

public interface ErrorService {
    ErrorResponseBody makeResponse(BindingResult result);
}
