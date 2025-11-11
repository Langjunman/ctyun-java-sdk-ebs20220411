package cn.ctyun.apis;

import static cn.ctyun.apis.Apis.ENDPOINT_NAME;

import cn.ctyun.sdk.*;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 当云硬盘空间不足时，您可以扩大云硬盘的容量，也就是云硬盘扩容。此接口也支持随云主机订购的系统盘及数据盘的扩容。
 * 当您扩容成功后，需要将扩容部分的容量划分至原有分区内，或者对扩容部分的云硬盘分配新的分区。详见： <a
 * href="https://www.ctyun.cn/document/10027696/10029076">云硬盘扩容概述</a>
 */
public class EbsResizeEbsApi {
    private final CtyunRequestTemplate template;
    private final CtyunClient client;

    public EbsResizeEbsApi(CtyunClient client) {
        this.client = client;
        this.template =
                new CtyunRequestTemplate(
                        ENDPOINT_NAME, "POST", "/v4/ebs/resize-ebs", "application/json");
    }

    /**
     * 发起请求
     *
     * @param credential 用户信息
     * @param request 请求
     * @return 响应
     * @throws CtyunRequestException 异常
     */
    public ResizeEbsResponse send(Credential credential, ResizeEbsRequest request)
            throws CtyunRequestException {
        CtyunRequestBuilder builder = new CtyunRequestBuilder(template);
        builder.withCredential(credential);
        CtyunRequest ctReq = builder.build();
        ctReq.writeJson(request, template.contentType);
        CtyunResponse response = this.client.requestToEndpoint(ctReq);
        return response.parse(ResizeEbsResponse.class);
    }

    public static class ResizeEbsRequest {
        /**
         * 变配后的云硬盘大小，数据盘的取值范围为： ●超高IO/高IO/极速型SSD/普通IO：10GB~32768GB ●XSSD-0：10GB-65536GB
         * ●XSSD-1：20GB-65536GB ●XSSD-2：512GB-65536GB 系统盘的取值范围为： ●超高IO/高IO/极速型SSD/普通IO：40GB~2048GB
         * ●XSSD-0：40GB-2048GB ●XSSD-1：40GB-2048GB ●XSSD-2：512GB-2048GB
         */
        @JsonProperty("diskSize")
        private Integer diskSize;

        /** 待扩容的云硬盘ID。 */
        @JsonProperty("diskID")
        private String diskID;

        /** 如本地语境支持保存regionID，那么建议传递。 */
        @JsonProperty("regionID")
        private String regionID;

        /**
         * 客户端存根，用于保证订单幂等性。<br>
         * 要求单个云平台账户内唯一。
         */
        @JsonProperty("clientToken")
        private String clientToken;

        public Integer getDiskSize() {
            return this.diskSize;
        }

        public void setDiskSize(Integer diskSize) {
            this.diskSize = diskSize;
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

        public String getClientToken() {
            return this.clientToken;
        }

        public void setClientToken(String clientToken) {
            this.clientToken = clientToken;
        }
    }

    public static class ResizeEbsResponse {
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
        private ResizeEbsReturnObjResponse returnObj;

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
        private ResizeEbsErrorDetailResponse errorDetail;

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

        public ResizeEbsReturnObjResponse getReturnObj() {
            return this.returnObj;
        }

        public void setReturnObj(ResizeEbsReturnObjResponse returnObj) {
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

        public ResizeEbsErrorDetailResponse getErrorDetail() {
            return this.errorDetail;
        }

        public void setErrorDetail(ResizeEbsErrorDetailResponse errorDetail) {
            this.errorDetail = errorDetail;
        }
    }

    public static class ResizeEbsReturnObjResponse {
        /**
         * 订单ID。调用方在拿到masterOrderID之后，<br>
         * 在若干错误情况下，可以使用masterOrderID进一步确认订单状态及资源状态。
         */
        @JsonProperty("masterOrderID")
        private String masterOrderID;

        /** 订单号。 */
        @JsonProperty("masterOrderNO")
        private String masterOrderNO;

        /** 主资源ID。 */
        @JsonProperty("masterResourceID")
        private String masterResourceID;

        /** 主资源状态。只有主订单资源会返回。 */
        @JsonProperty("masterResourceStatus")
        private String masterResourceStatus;

        /** 资源所属资源池ID。 */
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

        public String getMasterResourceID() {
            return this.masterResourceID;
        }

        public void setMasterResourceID(String masterResourceID) {
            this.masterResourceID = masterResourceID;
        }

        public String getMasterResourceStatus() {
            return this.masterResourceStatus;
        }

        public void setMasterResourceStatus(String masterResourceStatus) {
            this.masterResourceStatus = masterResourceStatus;
        }

        public String getRegionID() {
            return this.regionID;
        }

        public void setRegionID(String regionID) {
            this.regionID = regionID;
        }
    }

    public static class ResizeEbsErrorDetailResponse {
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
