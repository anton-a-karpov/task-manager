package com.karpov.taskmanager.common.exception;

import java.util.Map;

public record ErrorResponse(ErrorCode code, String message, Map<String, String> details) {
}
