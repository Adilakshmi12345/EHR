package com.techpixe.ehr.exceptionhandle;


public class SizeLimitExceededException extends RuntimeException {
    private final long maxLimit;
    private final long currentCount;

    public SizeLimitExceededException(String message, long maxLimit, long currentCount) {
        super(message);
        this.maxLimit = maxLimit;
        this.currentCount = currentCount;
    }

    public long getMaxLimit() {
        return maxLimit;
    }

    public long getCurrentCount() {
        return currentCount;
    }
}
