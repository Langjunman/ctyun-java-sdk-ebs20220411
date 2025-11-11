package cn.ctyun.apis;

import static cn.ctyun.apis.Apis.ENDPOINT_NAME;

import cn.ctyun.sdk.*;

import com.fasterxml.jackson.annotation.JsonProperty;

/** 您可以调用此接口为一块或者多块云硬盘关联自动快照策略。关联策略后该云盘会按照策略自动创建自动快照。若云硬盘已经绑定策略，将替换为新的策略。 */
public class EbsApplyPolicyEbsSnapApi {
    private final CtyunRequestTemplate template;
    private final CtyunClient client;

    public EbsApplyPolicyEbsSnapApi(CtyunClient client) {
        this.client = client;
        this.template =
                new CtyunRequestTemplate(
                        ENDPOINT_NAME,
                        "POST",
                        "/v4/ebs_snapshot/apply-policy-ebs-snap",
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
    public ApplyPolicyEbsSnapResponse send(Credential credential, ApplyPolicyEbsSnapRequest request)
            throws CtyunRequestException {
        CtyunRequestBuilder builder = new CtyunRequestBuilder(template);
        builder.withCredential(credential);
        CtyunRequest ctReq = builder.build();
        ctReq.writeJson(request, template.contentType);
        CtyunResponse response = this.client.requestToEndpoint(ctReq);
        return response.parse(ApplyPolicyEbsSnapResponse.class);
    }

    public static class ApplyPolicyEbsSnapRequest {
        /** 资源池ID。 */
        @JsonProperty("regionID")
        private String regionID;

        /** 要关联的快照策略ID。 */
        @JsonProperty("snapshotPolicyID")
        private String snapshotPolicyID;

        /** 要关联的云硬盘ID，多个云硬盘用英文逗号隔开。 */
        @JsonProperty("targetDiskIDs")
        private String targetDiskIDs;

        public String getRegionID() {
            return this.regionID;
        }

        public void setRegionID(String regionID) {
            this.regionID = regionID;
        }

        public String getSnapshotPolicyID() {
            return this.snapshotPolicyID;
        }

        public void setSnapshotPolicyID(String snapshotPolicyID) {
            this.snapshotPolicyID = snapshotPolicyID;
        }

        public String getTargetDiskIDs() {
            return this.targetDiskIDs;
        }

        public void setTargetDiskIDs(String targetDiskIDs) {
            this.targetDiskIDs = targetDiskIDs;
        }
    }

    public static class ApplyPolicyEbsSnapResponse {
        /** 返回状态码（800为成功，900为处理中/失败，详见errorCode）。 */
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
        private ApplyPolicyEbsSnapReturnObjResponse returnObj;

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

        public ApplyPolicyEbsSnapReturnObjResponse getReturnObj() {
            return this.returnObj;
        }

        public void setReturnObj(ApplyPolicyEbsSnapReturnObjResponse returnObj) {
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

    public static class ApplyPolicyEbsSnapReturnObjResponse {
        /** 任务执行状态。 */
        @JsonProperty("snapshotPolicyJobResult")
        private String snapshotPolicyJobResult;

        public String getSnapshotPolicyJobResult() {
            return this.snapshotPolicyJobResult;
        }

        public void setSnapshotPolicyJobResult(String snapshotPolicyJobResult) {
            this.snapshotPolicyJobResult = snapshotPolicyJobResult;
        }
    }
}
