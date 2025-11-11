package cn.ctyun.apis;

import static cn.ctyun.apis.Apis.ENDPOINT_NAME;

import cn.ctyun.sdk.*;

import com.fasterxml.jackson.annotation.JsonProperty;

/** 云硬盘的快照默认不随云硬盘自动释放，如果您不再需要某些云硬盘快照，可以将其手动释放。您还可以通过设置云硬盘释放策略，选择在释放云硬盘的同时释放该盘的全部快照。 */
public class EbsSetDeletePolicyEbsApi {
    private final CtyunRequestTemplate template;
    private final CtyunClient client;

    public EbsSetDeletePolicyEbsApi(CtyunClient client) {
        this.client = client;
        this.template =
                new CtyunRequestTemplate(
                        ENDPOINT_NAME, "POST", "/v4/ebs/set-delete-policy-ebs", "application/json");
    }

    /**
     * 发起请求
     *
     * @param credential 用户信息
     * @param request 请求
     * @return 响应
     * @throws CtyunRequestException 异常
     */
    public SetDeletePolicyEbsResponse send(Credential credential, SetDeletePolicyEbsRequest request)
            throws CtyunRequestException {
        CtyunRequestBuilder builder = new CtyunRequestBuilder(template);
        builder.withCredential(credential);
        CtyunRequest ctReq = builder.build();
        ctReq.writeJson(request, template.contentType);
        CtyunResponse response = this.client.requestToEndpoint(ctReq);
        return response.parse(SetDeletePolicyEbsResponse.class);
    }

    public static class SetDeletePolicyEbsRequest {
        /** 资源池ID。 */
        @JsonProperty("regionID")
        private String regionID;

        /** 云硬盘ID。 */
        @JsonProperty("diskID")
        private String diskID;

        /** 设置快照是否随盘删除。 */
        @JsonProperty("deleteSnapWithEbs")
        private Boolean deleteSnapWithEbs;

        public String getRegionID() {
            return this.regionID;
        }

        public void setRegionID(String regionID) {
            this.regionID = regionID;
        }

        public String getDiskID() {
            return this.diskID;
        }

        public void setDiskID(String diskID) {
            this.diskID = diskID;
        }

        public Boolean getDeleteSnapWithEbs() {
            return this.deleteSnapWithEbs;
        }

        public void setDeleteSnapWithEbs(Boolean deleteSnapWithEbs) {
            this.deleteSnapWithEbs = deleteSnapWithEbs;
        }
    }

    public static class SetDeletePolicyEbsResponse {
        /** 返回状态码（800为成功，900为处理中/失败，详见errorCode）。 */
        @JsonProperty("statusCode")
        private Integer statusCode;

        /** 成功或失败时的描述，一般为英文描述。 */
        @JsonProperty("message")
        private String message;

        /** 成功或失败时的描述，一般为中文描述。 */
        @JsonProperty("description")
        private String description;

        /** 返回数据信息。 */
        @JsonProperty("returnObj")
        private SetDeletePolicyEbsReturnObjResponse returnObj;

        /** 业务细分码，为product.module.code三段式码。请参考错误码。 */
        @JsonProperty("errorCode")
        private String errorCode;

        /** 业务细分码，为product.module.code三段式大驼峰码。请参考错误码。 */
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

        public SetDeletePolicyEbsReturnObjResponse getReturnObj() {
            return this.returnObj;
        }

        public void setReturnObj(SetDeletePolicyEbsReturnObjResponse returnObj) {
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
    }

    public static class SetDeletePolicyEbsReturnObjResponse {
        /** 任务执行状态。 */
        @JsonProperty("setDeletePolicyJobResult")
        private String setDeletePolicyJobResult;

        public String getSetDeletePolicyJobResult() {
            return this.setDeletePolicyJobResult;
        }

        public void setSetDeletePolicyJobResult(String setDeletePolicyJobResult) {
            this.setDeletePolicyJobResult = setDeletePolicyJobResult;
        }
    }
}
