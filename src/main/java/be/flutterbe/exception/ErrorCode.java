package be.flutterbe.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ErrorCode {
    SUCCESS(1000, "Success"),
    INVALID_REQUEST(2000, "Invalid request"),
    INVALID_KEY(2001, "Invalid key"),
    INVALID_EMAIL(2002, "Invalid email format"),
    INVALID_PASSWORD(2003, "Invalid password format"),
    MISSING_REQUIRED_FIELD(2004, "Missing required field"),
    UNAUTHENTICATED(3000, "Unauthenticated"),
    UNAUTHORIZED(3001, "Unauthorized"),
    USER_EXISTED(4000, "User already exists"),
    USER_NOT_FOUND(4001, "User not found"),
    EMAIL_EXISTED(4002, "Email already exists"),
    ROLE_NOT_FOUND(4005, "Role not found"),
    RESOURCE_NOT_FOUND(5000, "Resource not found"),
    INTERNAL_SERVER_ERROR(9000, "Internal server error"),
    UNCATEGORIZED_EXCEPTION(9999, "Uncategorized exception"),
    INVALID_CREDENTIALS(1001, "Email or Password is incorrect"),
    FUTURE_DATE(2005, "Ngày ghi chép không được vượt quá ngày hiện tại");

    private final int code;
    private final String message;
}
