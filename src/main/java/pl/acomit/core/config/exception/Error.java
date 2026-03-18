package pl.acomit.core.config.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Error {
    private long timestamp;
    private String message;
    private String details;
    private String className;
    private String methodName;
    private int lineNumber;
}
