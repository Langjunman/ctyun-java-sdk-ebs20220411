package cn.ctyun.apis;

import static cn.ctyun.apis.Apis.ENDPOINT_NAME;

import cn.ctyun.sdk.*;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 您可以退订/删除一块包周期/按需的云硬盘，以释放存储空间资源。退订/删除云硬盘后，将停止对云硬盘收费。 包周期云硬盘退订时，按照原始订单实付价格折算退订金额并进行返还。
 * 当云硬盘被退订/删除后，云硬盘的数据将无法被访问。
 */
public class EbsRefundEbsApi {
    private final CtyunRequestTemplate template;
    private final CtyunClient client;

    public EbsRefundEbsApi(CtyunClient client) {
        this.client = client;
        this.template =
                new CtyunRequestTemplate(
                        ENDPOINT_NAME, "POST", "/v4/ebs/refund-ebs", "application/json");
    }

    /**
     * 发起请求
     *
     * @param credential 用户信息
     * @param request 请求
     * @return 响应
     * @throws CtyunRequestException 异常
     */
    public RefundEbsResponse send(Credential credential, RefundEbsRequest request)
            throws CtyunRequestException {
        CtyunRequestBuilder builder = new CtyunRequestBuilder(template);
        builder.withCredential(credential);
        CtyunRequest ctReq = builder.build();
        ctReq.writeJson(request, template.contentType);
        CtyunResponse response = this.client.requestToEndpoint(ctReq);
        return response.parse(RefundEbsResponse.class);
    }

    public static class RefundEbsRequest {
        /** 客户端存根，用于保证订单幂等性。要求单个云平台账户内唯一。 */
        @JsonProperty("clientToken")
        private String clientToken;

        /** 需要退订的云硬盘ID。 */
        @JsonProperty("diskID")
        private String diskID;

        /** 资源池ID。如本地语境支持保存regionID，那么建议传递。 */
        @JsonProperty("regionID")
        private String regionID;

        /** 设置快照是否随盘删除，只能设置为true。 */
        @JsonProperty("deleteSnapWithEbs")
        private Boolean deleteSnapWithEbs;

        public String getClientToken() {
            return this.clientToken;
        }

        public void setClientToken(String clientToken) {
            this.clientToken = clientToken;
        }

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

        public Boolean getDeleteSnapWithEbs() {
            return this.deleteSnapWithEbs;
        }

        public void setDeleteSnapWithEbs(Boolean deleteSnapWithEbs) {
            this.deleteSnapWithEbs = deleteSnapWithEbs;
        }
    }

    public static class RefundEbsResponse {
        /** 返回状态码(800为成功，900为处理中/失败)。 */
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
        private RefundEbsReturnObjResponse returnObj;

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
        private RefundEbsErrorDetailResponse errorDetail;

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

        public RefundEbsReturnObjResponse getReturnObj() {
            return this.returnObj;
        }

        public void setReturnObj(RefundEbsReturnObjResponse returnObj) {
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

        public RefundEbsErrorDetailResponse getErrorDetail() {
            return this.errorDetail;
        }

        public void setErrorDetail(RefundEbsErrorDetailResponse errorDetail) {
            this.errorDetail = errorDetail;
        }
    }

    public static class RefundEbsReturnObjResponse {
        /** 退订订单号，可以使用该订单号确认资源的最终退订状态。 */
        @JsonProperty("masterOrderID")
        private String masterOrderID;

        /** 退订订单号。 */
        @JsonProperty("masterOrderNO")
        private String masterOrderNO;

        /** 资源池ID。 */
        @JsonProperty("regionID")
        private String regionID;

        public String getMasterOrderID() {
            return this.masterOrderID;
        }

        public void setMasterOrderID(String masterOrderID) {
            this.masterOrderID = masterOrderID;
        }

        public String getMasterOrderNO() {
            return this.masterOrderNO;
        }

        public void setMasterOrderNO(String masterOrderNO) {
            this.masterOrderNO = masterOrderNO;
        }

        public String getRegionID() {
            return this.regionID;
        }

        public void setRegionID(String regionID) {
            this.regionID = regionID;
        }
    }

    public static class RefundEbsErrorDetailResponse {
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
