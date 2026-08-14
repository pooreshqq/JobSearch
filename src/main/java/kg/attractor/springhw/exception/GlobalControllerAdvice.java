package kg.attractor.springhw.exception;

import kg.attractor.springhw.service.impl.ErrorServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalControllerAdvice {
    private final ErrorServiceImpl errorService;

    @ExceptionHandler(UserNotFoundException.class)
    private ErrorResponse noSuchUserHandler(UserNotFoundException e){
        return ErrorResponse.builder(e, HttpStatus.NOT_FOUND, e.getMessage()).build();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    private ResponseEntity<ErrorResponseBody> validationHandler(MethodArgumentNotValidException e){
        return new ResponseEntity<>(errorService.makeResponse(e.getBindingResult()), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(CategoryNotFoundException.class)
    private ErrorResponse noSuchCategoryHandler(CategoryNotFoundException e){
        return ErrorResponse.builder(e, HttpStatus.NO_CONTENT, e.getMessage()).build();
    }

    @ExceptionHandler(ResumeNotFoundException.class)
    private ErrorResponse noSuchResumeHandler(ResumeNotFoundException e){
        return ErrorResponse.builder(e, HttpStatus.NO_CONTENT, e.getMessage()).build();
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    private ErrorResponse userAlreadyExistsHandler(UserAlreadyExistsException e){
        return ErrorResponse.builder(e, HttpStatus.CONFLICT, e.getMessage()).build();
    }

    @ExceptionHandler(VacancyNotFoundException.class)
    private ErrorResponse noSuchVacancyHandler(VacancyNotFoundException e){
        return ErrorResponse.builder(e, HttpStatus.NO_CONTENT, e.getMessage()).build();
    }
}
