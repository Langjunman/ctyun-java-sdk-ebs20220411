package cn.ctyun.apis;

import static cn.ctyun.apis.Apis.ENDPOINT_NAME;

import cn.ctyun.sdk.*;

import com.fasterxml.jackson.annotation.JsonProperty;

/** 将云硬盘挂载至某一云主机，支持非共享云硬盘和共享云硬盘的挂载。 */
public class EbsAttachEbsApi {
    private final CtyunRequestTemplate template;
    private final CtyunClient client;

    public EbsAttachEbsApi(CtyunClient client) {
        this.client = client;
        this.template =
                new CtyunRequestTemplate(
                        ENDPOINT_NAME, "POST", "/v4/ebs/attach-ebs", "application/json");
    }

    /**
     * 发起请求
     *
     * @param credential 用户信息
     * @param request 请求
     * @return 响应
     * @throws CtyunRequestException 异常
     */
    public AttachEbsResponse send(Credential credential, AttachEbsRequest request)
            throws CtyunRequestException {
        CtyunRequestBuilder builder = new CtyunRequestBuilder(template);
        builder.withCredential(credential);
        CtyunRequest ctReq = builder.build();
        ctReq.writeJson(request, template.contentType);
        CtyunResponse response = this.client.requestToEndpoint(ctReq);
        return response.parse(AttachEbsResponse.class);
    }

    public static class AttachEbsRequest {
        /** 待挂载的云硬盘ID。 */
        @JsonProperty("diskID")
        private String diskID;

        /** 如本地语境支持保存regionID，那么建议传递。 */
        @JsonProperty("regionID")
        private String regionID;

        /** 待挂载云主机的ID。 */
        @JsonProperty("instanceID")
        private String instanceID;

        public String getDiskID() {
            return this.diskID;
        }

        public void setDiskID(String diskID) {
            this.diskID = diskID;
        }

        public String getRegionID() {
            return this.regionID;
        }

        public void setRegionID(String regionID) {
            this.regionID = regionID;
        }

        public String getInstanceID() {
            return this.instanceID;
        }

        public void setInstanceID(String instanceID) {
            this.instanceID = instanceID;
        }
    }

    public static class AttachEbsResponse {
        /** 返回状态码(800为成功，900为失败)。 */
        @JsonProperty("statusCode")
        private Integer statusCode;

        /** 成功或失败时的描述，一般为英文描述。 */
        @JsonProperty("message")
        private String message;

        /** 成功或失败时的描述，一般为中文描述。 */
        @JsonProperty("description")
        private String description;

        /** 返回结构体。 */
        @JsonProperty("returnObj")
        private AttachEbsReturnObjResponse returnObj;

        /** 业务细分码，为product.module.code三段式码，请参考错误码。 */
        @JsonProperty("errorCode")
        private String errorCode;

        /** 业务细分码，为product.module.code三段式大驼峰码，请参考错误码。 */
        @JsonProperty("error")
        private String error;

        /**
         * 错误明细。一般情况下，会对订单侧(bss)的云硬盘订单业务相关的错误做明确的错误映射和提升，有唯一对应的errorCode。<br>
         * 其他订单侧(bss)的错误，以Ebs.Order.ProcFailed的errorCode统一映射返回，并在errorDetail中返回订单侧的详细错误信息。
         */
        @JsonProperty("errorDetail")
        private AttachEbsErrorDetailResponse errorDetail;

        public Integer getStatusCode() {
            return this.statusCode;
        }

        public void setStatusCode(Integer statusCode) {
            this.statusCode = statusCode;
        }

        public String getMessage() {
            return this.message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public String getDescription() {
            return this.description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public AttachEbsReturnObjResponse getReturnObj() {
            return this.returnObj;
        }

        public void setReturnObj(AttachEbsReturnObjResponse returnObj) {
            this.returnObj = returnObj;
        }

        public String getErrorCode() {
            return this.errorCode;
        }

        public void setErrorCode(String errorCode) {
            this.errorCode = errorCode;
        }

        public String getError() {
            return this.error;
        }

        public void setError(String error) {
            this.error = error;
        }

        public AttachEbsErrorDetailResponse getErrorDetail() {
            return this.errorDetail;
        }

        public void setErrorDetail(AttachEbsErrorDetailResponse errorDetail) {
            this.errorDetail = errorDetail;
        }
    }

    public static class AttachEbsReturnObjResponse {
        /**
         * 异步任务ID，可通过公共接口/v4/job/info查询该jobID来查看异步任务最终执行结果（该参数即将被弃用，为提高兼容性，请尽量使用diskRequestID参数）。
         */
        @JsonProperty("diskJobID")
        private String diskJobID;

        /** 异步任务ID，可通过公共接口/v4/job/info查询该jobID来查看异步任务最终执行结果。 */
        @JsonProperty("diskRequestID")
        private String diskRequestID;

        public String getDiskJobID() {
            return this.diskJobID;
        }

        public void setDiskJobID(String diskJobID) {
            this.diskJobID = diskJobID;
        }

        public String getDiskRequestID() {
            return this.diskRequestID;
        }

        public void setDiskRequestID(String diskRequestID) {
            this.diskRequestID = diskRequestID;
        }
    }

    public static class AttachEbsErrorDetailResponse {
        /** bss错误明细码，包含于bss格式化JSON错误信息中。 */
        @JsonProperty("bssErrCode")
        private String bssErrCode;

        /** bss错误信息，包含于bss格式化JSON错误信息中。 */
        @JsonProperty("bssErrMsg")
        private String bssErrMsg;

        /** 无法明确解码bss错误信息时，原样透出的bss错误信息。 */
        @JsonProperty("bssOrigErr")
        private String bssOrigErr;

        /** bss格式化JSON错误信息的前置提示信息。 */
        @JsonProperty("bssErrPrefixHint")
        private String bssErrPrefixHint;

        public String getBssErrCode() {
            return this.bssErrCode;
        }

        public void setBssErrCode(String bssErrCode) {
            this.bssErrCode = bssErrCode;
        }

        public String getBssErrMsg() {
            return this.bssErrMsg;
        }

        public void setBssErrMsg(String bssErrMsg) {
            this.bssErrMsg = bssErrMsg;
        }

        public String getBssOrigErr() {
            return this.bssOrigErr;
        }

        public void setBssOrigErr(String bssOrigErr) {
            this.bssOrigErr = bssOrigErr;
        }

        public String getBssErrPrefixHint() {
            return this.bssErrPrefixHint;
        }

        public void setBssErrPrefixHint(String bssErrPrefixHint) {
            this.bssErrPrefixHint = bssErrPrefixHint;
        }
    }
}
