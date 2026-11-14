package com.stewie.post.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@Getter
public enum ErrorCode {
    UNCATEGORIZED_EXCEPTION(9999, "Uncategorized error", HttpStatus.INTERNAL_SERVER_ERROR),
    INVALID_KEY(1001, "Uncategorized error", HttpStatus.BAD_REQUEST),
    INVALID_USERNAME(1003, "Username must be at least {min} characters", HttpStatus.BAD_REQUEST),
    INVALID_PASSWORD(1004, "Password must be at least {min} characters", HttpStatus.BAD_REQUEST),
    UNAUTHENTICATED(1006, "Unauthenticated", HttpStatus.UNAUTHORIZED),
    UNAUTHORIZED(1007, "You do not have permission", HttpStatus.FORBIDDEN),
    EMAIL_EXISTED(1008, "Email existed, please choose another one", HttpStatus.BAD_REQUEST),
    USER_EXISTED(1009, "Username existed, please choose another one", HttpStatus.BAD_REQUEST),
    USERNAME_IS_MISSING(1010, "Please enter username", HttpStatus.BAD_REQUEST),
    USERNAME_INVALID_CHARACTER(
            1011, "username contains invalid character, please choose another one", HttpStatus.BAD_REQUEST),
    USER_NOT_EXISTED(1012, "user not found", HttpStatus.BAD_REQUEST),
    POST_NOT_EXISTED(1013, "post not found", HttpStatus.BAD_REQUEST),
    COMMENT_NOT_EXISTED(1014, "comment not found", HttpStatus.BAD_REQUEST),
    POST_CONTENT_REJECTED(
            1015, "Nội dung bài viết chưa phù hợp. Vui lòng chỉnh sửa và thử lại.", HttpStatus.UNPROCESSABLE_ENTITY),
    MODERATION_UNAVAILABLE(
            1016, "Chưa thể kiểm duyệt bài viết. Vui lòng thử lại sau.", HttpStatus.SERVICE_UNAVAILABLE),
    POST_CONTENT_REQUIRED(1017, "Vui lòng nhập nội dung bài viết.", HttpStatus.BAD_REQUEST),
    POST_CONTENT_TOO_LONG(
            1018, "Nội dung bài viết không được vượt quá 500 ký tự.", HttpStatus.BAD_REQUEST),
    INVALID_POST_CONTENT(1019, "Post must have content or at least one file", HttpStatus.BAD_REQUEST),
    FILE_ATTACHMENT_FAILED(1020, "Failed to attach files to post", HttpStatus.BAD_REQUEST),
    TOO_MANY_FILES(1021, "Cannot attach more than 10 files per post", HttpStatus.BAD_REQUEST),
    REQUEST_CONFLICT(1022, "Request conflict with existing clientRequestId", HttpStatus.CONFLICT),
    INVALID_COMMENT_CONTENT(1023, "Comment must be between 1 and 2000 characters", HttpStatus.BAD_REQUEST),
    INVALID_PARENT_COMMENT(1024, "Parent comment is invalid", HttpStatus.BAD_REQUEST);

    ErrorCode(int code, String message, HttpStatusCode statusCode) {
        this.code = code;
        this.message = message;
        this.statusCode = statusCode;
    }

    private final int code;
    private final HttpStatusCode statusCode;
    private final String message;
}
