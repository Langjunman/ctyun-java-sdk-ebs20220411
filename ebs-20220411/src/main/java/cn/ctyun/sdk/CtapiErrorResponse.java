package cn.ctyun.sdk;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CtapiErrorResponse {
    @JsonProperty("statusCode")
    private String statusCode;

    @JsonProperty("requestId")
    private String requestId;

    @JsonProperty("returnObj")
    private Object returnObj;

    @JsonProperty("code")
    private String code;

    @JsonProperty("message")
    private String message;

    @JsonProperty("eopErrCode")
    private String eopErrCode;

    @JsonProperty("error")
    private String error;

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public Object getReturnObj() {
        return returnObj;
    }

    public void setReturnObj(Object returnObj) {
        this.returnObj = returnObj;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getEopErrCode() {
        return eopErrCode;
    }

    public void setEopErrCode(String eopErrCode) {
        this.eopErrCode = eopErrCode;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }
}
