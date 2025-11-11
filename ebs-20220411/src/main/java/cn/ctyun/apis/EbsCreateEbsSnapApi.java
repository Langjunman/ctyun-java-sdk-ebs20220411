package cn.ctyun.apis;

import static cn.ctyun.apis.Apis.ENDPOINT_NAME;

import cn.ctyun.sdk.*;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 云硬盘快照是一种数据备份方式，可以备份或者恢复整个云硬盘的数据，常用于数据备份、制作镜像、应用容灾等场景。
 * 在回滚云硬盘、更换操作系统、数据迁移等重要操作之前，您可以提前创建快照，从而保存指定时刻的云硬盘数据，提高操作的容错率。 注意：
 * 单个租户下的单个云硬盘在首次创建快照时，会通过订单流程创建，之后的快照不再通过订单流程创建。如果租户主动退订快照订单后，再次创建时仍会通过订单流程创建。
 */
public class EbsCreateEbsSnapApi {
    private final CtyunRequestTemplate template;
    private final CtyunClient client;

    public EbsCreateEbsSnapApi(CtyunClient client) {
        this.client = client;
        this.template =
                new CtyunRequestTemplate(
                        ENDPOINT_NAME,
                        "POST",
                        "/v4/ebs_snapshot/create-ebs-snap",
                        "application/json");
    }

    /**
     * 发起请求
     *
     * @param credential 用户信息
     * @param request 请求
     * @return 响应
     * @throws CtyunRequestException 异常
     */
    public CreateEbsSnapResponse send(Credential credential, CreateEbsSnapRequest request)
            throws CtyunRequestException {
        CtyunRequestBuilder builder = new CtyunRequestBuilder(template);
        builder.withCredential(credential);
        CtyunRequest ctReq = builder.build();
        ctReq.writeJson(request, template.contentType);
        CtyunResponse response = this.client.requestToEndpoint(ctReq);
        return response.parse(CreateEbsSnapResponse.class);
    }

    public static class CreateEbsSnapRequest {
        /** 客户端存根，用于保证订单幂等性。要求单个云平台账户内唯一。只有通过订单流程创建快照时，clientToken才会保证幂等性。订单流程创建快照场景说明参考接口功能介绍。 */
        @JsonProperty("clientToken")
        private String clientToken;

        /** 资源池ID。 */
        @JsonProperty("regionID")
        private String regionID;

        /** 快照名称。仅允许英文字母、数字及_或者-，只能以英文字母开头，且长度为2-63字符。 */
        @JsonProperty("snapshotName")
        private String snapshotName;

        /** 云硬盘ID。 */
        @JsonProperty("diskID")
        private String diskID;

        /** 快照保留策略，取值范围： ●custom：自定义保留天数。 ●forever：永久保留。 */
        @JsonProperty("retentionPolicy")
        private String retentionPolicy;

        /** 自定义快照保留天数。取值范围：1-65535。当快照保留策略为custom时该参数为必填，当快照保留策略为forever时，自动设置为65535。 */
        @JsonProperty("retentionTime")
        private Integer retentionTime;

        public String getClientToken() {
            return this.clientToken;
        }

        public void setClientToken(String clientToken) {
            this.clientToken = clientToken;
        }

        public String getRegionID() {
            return this.regionID;
        }

        public void setRegionID(String regionID) {
            this.regionID = regionID;
        }

        public String getSnapshotName() {
            return this.snapshotName;
        }

        public void setSnapshotName(String snapshotName) {
            this.snapshotName = snapshotName;
        }

        public String getDiskID() {
            return this.diskID;
        }

        public void setDiskID(String diskID) {
            this.diskID = diskID;
        }

        public String getRetentionPolicy() {
            return this.retentionPolicy;
        }

        public void setRetentionPolicy(String retentionPolicy) {
            this.retentionPolicy = retentionPolicy;
        }

        public Integer getRetentionTime() {
            return this.retentionTime;
        }

        public void setRetentionTime(Integer retentionTime) {
            this.retentionTime = retentionTime;
        }
    }

    public static class CreateEbsSnapResponse {
        /** 返回状态码(800为成功，900为失败)。 */
        @JsonProperty("statusCode")
        private Integer statusCode;

        /** 成功或失败时的描述，一般为英文描述。 */
        @JsonProperty("message")
        private String message;

        /** 成功或失败时的描述，一般为中文描述。 */
        @JsonProperty("description")
        private String description;

        /** 返回数据结构体。 */
        @JsonProperty("returnObj")
        private CreateEbsSnapReturnObjResponse returnObj;

        /** 业务细分码，为product.module.code三段式码，请参考错误码。 */
        @JsonProperty("errorCode")
        private String errorCode;

        /** 业务细分码，为product.module.code三段式大驼峰码，请参考错误码。 */
        @JsonProperty("error")
        private String error;

        /**
         * 错误明细。一般情况下，会对订单侧(bss)的云硬盘订单业务相关的错误做明确的错误映射和提升，有唯一对应的errorCode。
         * 其他订单侧(bss)的错误，以ebs.order.procFailed的errorCode统一映射返回，并在errorDetail中返回订单侧的详细错误信息。
         */
        @JsonProperty("errorDetail")
        private CreateEbsSnapErrorDetailResponse errorDetail;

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

        public CreateEbsSnapReturnObjResponse getReturnObj() {
            return this.returnObj;
        }

        public void setReturnObj(CreateEbsSnapReturnObjResponse returnObj) {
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

        public CreateEbsSnapErrorDetailResponse getErrorDetail() {
            return this.errorDetail;
        }

        public void setErrorDetail(CreateEbsSnapErrorDetailResponse errorDetail) {
            this.errorDetail = errorDetail;
        }
    }

    public static class CreateEbsSnapReturnObjResponse {
        /** 是否为主订单。 */
        @JsonProperty("orderID")
        private String orderID;

        /** 云硬盘快照资源类型EBS（只有一种）。 */
        @JsonProperty("resourceType")
        private String resourceType;

        /** 快照名称。 */
        @JsonProperty("snapshotName")
        private String snapshotName;

        /** 快照ID。 */
        @JsonProperty("snapshotID")
        private String snapshotID;

        public String getOrderID() {
            return this.orderID;
        }

        public void setOrderID(String orderID) {
            this.orderID = orderID;
        }

        public String getResourceType() {
            return this.resourceType;
        }

        public void setResourceType(String resourceType) {
            this.resourceType = resourceType;
        }

        public String getSnapshotName() {
            return this.snapshotName;
        }

        public void setSnapshotName(String snapshotName) {
            this.snapshotName = snapshotName;
        }

        public String getSnapshotID() {
            return this.snapshotID;
        }

        public void setSnapshotID(String snapshotID) {
            this.snapshotID = snapshotID;
        }
    }

    public static class CreateEbsSnapErrorDetailResponse {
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
