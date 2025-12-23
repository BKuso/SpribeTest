package com.my.api.models;

import static java.lang.String.format;

public class ResponseMessageModel {

    private Object body;
    private String statusCode;
    private Integer statusCodeValue;

    public Object getBody() {
        return body;
    }

    public void setBody(Object body) {
        this.body = body;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public Integer getStatusCodeValue() {
        return statusCodeValue;
    }

    public void setStatusCodeValue(Integer statusCodeValue) {
        this.statusCodeValue = statusCodeValue;
    }

    @Override
    public String toString() {
        return format("ResponseMessage: {\n\"body\": %s,\n\"statusCod\": %s,\n\"statusCodeValue\": %s}",
                body, statusCode, statusCodeValue);
    }
}
