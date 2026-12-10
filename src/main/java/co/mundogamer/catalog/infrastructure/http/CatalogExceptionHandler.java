package co.mundogamer.catalog.infrastructure.http;

import co.mundogamer.catalog.domain.Game.InvalidSlugException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(assignableTypes = GameController.class)
class CatalogExceptionHandler {

    @ExceptionHandler(InvalidSlugException.class)
    ProblemDetail invalidSlug(InvalidSlugException exception) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, exception.getMessage());
    }
}
