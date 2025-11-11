package cn.ctyun.apis;

import static cn.ctyun.apis.Apis.ENDPOINT_NAME;

import cn.ctyun.sdk.*;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** 您可设置自动快照策略状态为启用/停用，启用状态的自动快照策略才可以执行创建自动快照任务。 */
public class EbsModifyPolicyStatusEbsSnapApi {
    private final CtyunRequestTemplate template;
    private final CtyunClient client;

    public EbsModifyPolicyStatusEbsSnapApi(CtyunClient client) {
        this.client = client;
        this.template =
                new CtyunRequestTemplate(
                        ENDPOINT_NAME,
                        "POST",
                        "/v4/ebs_snapshot/modify-policy-status-ebs-snap",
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
    public ModifyPolicyStatusEbsSnapResponse send(
            Credential credential, ModifyPolicyStatusEbsSnapRequest request)
            throws CtyunRequestException {
        CtyunRequestBuilder builder = new CtyunRequestBuilder(template);
        builder.withCredential(credential);
        CtyunRequest ctReq = builder.build();
        ctReq.writeJson(request, template.contentType);
        CtyunResponse response = this.client.requestToEndpoint(ctReq);
        return response.parse(ModifyPolicyStatusEbsSnapResponse.class);
    }

    public static class ModifyPolicyStatusEbsSnapRequest {
        /** 资源池ID。 */
        @JsonProperty("regionID")
        private String regionID;

        /** 快照策略ID，多个策略用英文逗号隔开。 */
        @JsonProperty("snapshotPolicyID")
        private String snapshotPolicyID;

        /** 目标状态，取值范围： ●activated：启用。 ●nonactivated：停用。 */
        @JsonProperty("targetStatus")
        private String targetStatus;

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

        public String getTargetStatus() {
            return this.targetStatus;
        }

        public void setTargetStatus(String targetStatus) {
            this.targetStatus = targetStatus;
        }
    }

    public static class ModifyPolicyStatusEbsSnapResponse {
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
        private ModifyPolicyStatusEbsSnapReturnObjResponse returnObj;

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

        public ModifyPolicyStatusEbsSnapReturnObjResponse getReturnObj() {
            return this.returnObj;
        }

        public void setReturnObj(ModifyPolicyStatusEbsSnapReturnObjResponse returnObj) {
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

    public static class ModifyPolicyStatusEbsSnapReturnObjResponse {
        /** 任务执行状态。 */
        @JsonProperty("snapshotPolicyJobResult")
        private String snapshotPolicyJobResult;

        /** 执行“启用/关闭快照策略”操作失败的快照策略列表。有执行失败的场景下返回 */
        @JsonProperty("failedList")
        private List<String> failedList;

        public String getSnapshotPolicyJobResult() {
            return this.snapshotPolicyJobResult;
        }

        public void setSnapshotPolicyJobResult(String snapshotPolicyJobResult) {
            this.snapshotPolicyJobResult = snapshotPolicyJobResult;
        }

        public List<String> getFailedList() {
            return this.failedList;
        }

        public void setFailedList(List<String> failedList) {
            this.failedList = failedList;
        }
    }
}
