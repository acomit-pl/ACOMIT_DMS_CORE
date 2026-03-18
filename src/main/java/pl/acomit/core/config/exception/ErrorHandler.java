package pl.acomit.core.config.exception;

import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.Arrays;
import java.util.Map;

@ControllerAdvice
@Log4j2
public class ErrorHandler {
    /*@ExceptionHandler(InsufficientAccessRightsException.class)
    public ResponseEntity<?> handleInsufficientAccessRightsException(InsufficientAccessRightsException ex, WebRequest wr) {
        InsufficientAccessRightsError errorDetails = new InsufficientAccessRightsError(
                System.currentTimeMillis(),
                ex.getMessage(),
                wr.getDescription(false) + buildParametersString(wr.getParameterMap()),
                ex.getStackTrace()[0].getClassName(),
                ex.getStackTrace()[0].getMethodName(),
                ex.getStackTrace()[0].getLineNumber(),
                ex.getUserName(),
                ex.getTableName(),
                ex.getDocumentId(),
                ex.getActivityButtonId(),
                ex.getActivityButtonLabel(),
                ex.getActivity()
        );
        log.error("InsufficientAccessRightsException ", ex);
        return new ResponseEntity<>(errorDetails, HttpStatus.FORBIDDEN);
    }*/

    /*@ExceptionHandler(FieldValidationException.class)
    public ResponseEntity<?> handleFieldValidationException(FieldValidationException ex, WebRequest wr) {
        ValidationResultError errorDetails = new ValidationResultError(System.currentTimeMillis(),
                ex.getMessage(),
                wr.getDescription(false) + buildParametersString(wr.getParameterMap()),
                ex.getStackTrace()[0].getClassName(),
                ex.getStackTrace()[0].getMethodName(),
                ex.getStackTrace()[0].getLineNumber(),
                ex.getValidationResult().isValid(),
                ex.getValidationResult().getInvalidFields());
        log.error("FieldValidationException ", ex);
        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }*/

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleGlobalException(Exception ex, WebRequest wr) {

        Error errorDetails = new Error(
                System.currentTimeMillis(),
                ex.getMessage(),
                wr.getDescription(false) + buildParametersString(wr.getParameterMap()),
                ex.getStackTrace()[0].getClassName(),
                ex.getStackTrace()[0].getMethodName(),
                ex.getStackTrace()[0].getLineNumber()
        );
        log.error("Exception ", ex);
        return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    private String buildParametersString(Map<String, String[]> parameters) {
        StringBuilder builder = new StringBuilder();
        for (String key : parameters.keySet()) {
            builder.append(System.lineSeparator())
                    .append(key)
                    .append(":")
                    .append(Arrays.toString(parameters.get(key)));
        }
        return builder.toString();
    }
}
