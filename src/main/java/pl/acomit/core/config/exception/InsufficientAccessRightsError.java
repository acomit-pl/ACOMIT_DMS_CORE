package pl.acomit.core.config.exception;

import lombok.Getter;

@Getter
public class InsufficientAccessRightsError extends Error {
    private final String userName;
    private final String tableName;
    private final Long documentId;
    private final Long activityButtonId;
    private final String activityButtonLabel;
    private final String activity;

    public InsufficientAccessRightsError(long timestamp, String message, String details, String className, String methodName, int lineNumber,
                                         String userName, String tableName, Long documentId, Long activityButtonId, String activityButtonLabel, String activity) {
        super(timestamp, message, details, className, methodName, lineNumber);
        this.userName = userName;
        this.tableName = tableName;
        this.documentId = documentId;
        this.activityButtonId = activityButtonId;
        this.activityButtonLabel = activityButtonLabel;
        this.activity = activity;
    }
}
