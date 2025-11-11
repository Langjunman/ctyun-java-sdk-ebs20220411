package cn.ctyun.apis;

import static cn.ctyun.apis.Apis.ENDPOINT_NAME;

import cn.ctyun.sdk.*;

import com.fasterxml.jackson.annotation.JsonProperty;

/** 支持修改XSSD类型云硬盘的预配置IOPS。 */
public class EbsUpdateIopsEbsApi {
    private final CtyunRequestTemplate template;
    private final CtyunClient client;

    public EbsUpdateIopsEbsApi(CtyunClient client) {
        this.client = client;
        this.template =
                new CtyunRequestTemplate(
                        ENDPOINT_NAME, "POST", "/v4/ebs/update-iops-ebs", "application/json");
    }

    /**
     * 发起请求
     *
     * @param credential 用户信息
     * @param request 请求
     * @return 响应
     * @throws CtyunRequestException 异常
     */
    public UpdateIopsEbsResponse send(Credential credential, UpdateIopsEbsRequest request)
            throws CtyunRequestException {
        CtyunRequestBuilder builder = new CtyunRequestBuilder(template);
        builder.withCredential(credential);
        CtyunRequest ctReq = builder.build();
        ctReq.writeJson(request, template.contentType);
        CtyunResponse response = this.client.requestToEndpoint(ctReq);
        return response.parse(UpdateIopsEbsResponse.class);
    }

    public static class UpdateIopsEbsRequest {
        /**
         * XSSD类型云硬盘的预配置IOPS值，最小值为1，其他类型的盘不支持设置。具体取值范围如下： ●XSSD-0：（基础IOPS（min{1800+12×容量， 10000}） +
         * 预配置IOPS） ≤ min{500×容量，100000} ●XSSD-1：（基础IOPS（min{1800+50×容量， 50000}） + 预配置IOPS） ≤
         * min{500×容量，100000} ●XSSD-2：（基础IOPS（min{3000+50×容量， 100000}） + 预配置IOPS） ≤
         * min{500×容量，1000000}
         */
        @JsonProperty("provisionedIops")
        private Integer provisionedIops;

        /** 云硬盘ID。 */
        @JsonProperty("diskID")
        private String diskID;

        /** 如本地语境支持保存regionID，那么建议传递。 */
        @JsonProperty("regionID")
        private String regionID;

        public Integer getProvisionedIops() {
            return this.provisionedIops;
        }

        public void setProvisionedIops(Integer provisionedIops) {
            this.provisionedIops = provisionedIops;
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
    }

    public static class UpdateIopsEbsResponse {
        /** 返回状态码(800为成功，900为失败)。 */
        @JsonProperty("statusCode")
        private Integer statusCode;

        /** 成功或失败时的描述，一般为英文描述。 */
        @JsonProperty("message")
        private String message;

        /** 成功或失败时的描述，一般为中文描述。 */
        @JsonProperty("description")
        private String description;

        /**
         * 业务细分码，为product.module.code三段式码.<br>
         * 参考结果码(#通用结果码)。
         */
        @JsonProperty("errorCode")
        private String errorCode;

        /** 业务细分码，为product.module.code三段式大驼峰码. 请参考结果码(#通用结果码（大驼峰格式）)。 */
        @JsonProperty("error")
        private String error;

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
    }
}
