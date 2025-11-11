package cn.ctyun.apis;

import static cn.ctyun.apis.Apis.ENDPOINT_NAME;

import cn.ctyun.sdk.*;

import com.fasterxml.jackson.annotation.JsonProperty;

/** 您可以通过此接口在指定地域下创建一条自动快照策略。自动快照策略可以周期性地为云硬盘创建自动快照。 */
public class EbsCreatePolicyEbsSnapApi {
    private final CtyunRequestTemplate template;
    private final CtyunClient client;

    public EbsCreatePolicyEbsSnapApi(CtyunClient client) {
        this.client = client;
        this.template =
                new CtyunRequestTemplate(
                        ENDPOINT_NAME,
                        "POST",
                        "/v4/ebs_snapshot/create-policy-ebs-snap",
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
    public CreatePolicyEbsSnapResponse send(
            Credential credential, CreatePolicyEbsSnapRequest request)
            throws CtyunRequestException {
        CtyunRequestBuilder builder = new CtyunRequestBuilder(template);
        builder.withCredential(credential);
        CtyunRequest ctReq = builder.build();
        ctReq.writeJson(request, template.contentType);
        CtyunResponse response = this.client.requestToEndpoint(ctReq);
        return response.parse(CreatePolicyEbsSnapResponse.class);
    }

    public static class CreatePolicyEbsSnapRequest {
        /** 资源池ID。 */
        @JsonProperty("regionID")
        private String regionID;

        /** 快照策略名称，只能由英文字母、数字、下划线、中划线组成，只能以英文字母开头，长度2-63字符。 */
        @JsonProperty("snapshotPolicyName")
        private String snapshotPolicyName;

        /** 创建快照的重复日期，0-6分别代表周日-周六，多个日期用英文逗号隔开。 */
        @JsonProperty("repeatWeekdays")
        private String repeatWeekdays;

        /** 创建快照的重复时间，0-23分别代表零点-23点，多个时间用英文逗号隔开。 */
        @JsonProperty("repeatTimes")
        private String repeatTimes;

        /** 创建快照的保留时间，输入范围为[-1，1-65535]，-1代表永久保留。单位为天。 */
        @JsonProperty("retentionTime")
        private Integer retentionTime;

        /** 是否启用策略，取值范围： ●true：启用。 ●false：不启用。 默认为true。 */
        @JsonProperty("isEnabled")
        private Boolean isEnabled;

        /** 企业项目，默认为“0”。 */
        @JsonProperty("projectID")
        private String projectID;

        public String getRegionID() {
            return this.regionID;
        }

        public void setRegionID(String regionID) {
            this.regionID = regionID;
        }

        public String getSnapshotPolicyName() {
            return this.snapshotPolicyName;
        }

        public void setSnapshotPolicyName(String snapshotPolicyName) {
            this.snapshotPolicyName = snapshotPolicyName;
        }

        public String getRepeatWeekdays() {
            return this.repeatWeekdays;
        }

        public void setRepeatWeekdays(String repeatWeekdays) {
            this.repeatWeekdays = repeatWeekdays;
        }

        public String getRepeatTimes() {
            return this.repeatTimes;
        }

        public void setRepeatTimes(String repeatTimes) {
            this.repeatTimes = repeatTimes;
        }

        public Integer getRetentionTime() {
            return this.retentionTime;
        }

        public void setRetentionTime(Integer retentionTime) {
            this.retentionTime = retentionTime;
        }

        public Boolean getIsEnabled() {
            return this.isEnabled;
        }

        public void setIsEnabled(Boolean isEnabled) {
            this.isEnabled = isEnabled;
        }

        public String getProjectID() {
            return this.projectID;
        }

        public void setProjectID(String projectID) {
            this.projectID = projectID;
        }
    }

    public static class CreatePolicyEbsSnapResponse {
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
        private CreatePolicyEbsSnapReturnObjResponse returnObj;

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

        public CreatePolicyEbsSnapReturnObjResponse getReturnObj() {
            return this.returnObj;
        }

        public void setReturnObj(CreatePolicyEbsSnapReturnObjResponse returnObj) {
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

    public static class CreatePolicyEbsSnapReturnObjResponse {
        /** 策略ID。 */
        @JsonProperty("snapshotPolicyID")
        private String snapshotPolicyID;

        /** 任务执行状态。 */
        @JsonProperty("snapshotPolicyJobResult")
        private String snapshotPolicyJobResult;

        public String getSnapshotPolicyID() {
            return this.snapshotPolicyID;
        }

        public void setSnapshotPolicyID(String snapshotPolicyID) {
            this.snapshotPolicyID = snapshotPolicyID;
        }

        public String getSnapshotPolicyJobResult() {
            return this.snapshotPolicyJobResult;
        }

        public void setSnapshotPolicyJobResult(String snapshotPolicyJobResult) {
            this.snapshotPolicyJobResult = snapshotPolicyJobResult;
        }
    }
}
