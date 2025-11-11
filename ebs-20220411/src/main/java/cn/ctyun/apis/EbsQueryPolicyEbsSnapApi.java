package cn.ctyun.apis;

import static cn.ctyun.apis.Apis.ENDPOINT_NAME;

import cn.ctyun.sdk.*;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** 您可以调用此接口查询某资源池下自动快照策略详情或列表。 */
public class EbsQueryPolicyEbsSnapApi {
    private final CtyunRequestTemplate template;
    private final CtyunClient client;

    public EbsQueryPolicyEbsSnapApi(CtyunClient client) {
        this.client = client;
        this.template =
                new CtyunRequestTemplate(
                        ENDPOINT_NAME,
                        "GET",
                        "/v4/ebs_snapshot/query-policy-ebs-snap",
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
    public QueryPolicyEbsSnapResponse send(Credential credential, QueryPolicyEbsSnapRequest request)
            throws CtyunRequestException {
        CtyunRequestBuilder builder = new CtyunRequestBuilder(template);
        builder.withCredential(credential);
        CtyunRequest ctReq = builder.build();
        if (request.regionID != null) {
            ctReq.addParam("regionID", request.regionID);
            request.regionID = null;
        }
        if (request.snapshotPolicyID != null) {
            ctReq.addParam("snapshotPolicyID", request.snapshotPolicyID);
            request.snapshotPolicyID = null;
        }
        if (request.snapshotPolicyName != null) {
            ctReq.addParam("snapshotPolicyName", request.snapshotPolicyName);
            request.snapshotPolicyName = null;
        }
        CtyunResponse response = this.client.requestToEndpoint(ctReq);
        return response.parse(QueryPolicyEbsSnapResponse.class);
    }

    public static class QueryPolicyEbsSnapRequest {
        /** 资源池ID。 */
        @JsonProperty("regionID")
        private String regionID;

        /** 快照策略ID。 */
        @JsonProperty("snapshotPolicyID")
        private String snapshotPolicyID;

        /** 快照策略名称。 */
        @JsonProperty("snapshotPolicyName")
        private String snapshotPolicyName;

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

        public String getSnapshotPolicyName() {
            return this.snapshotPolicyName;
        }

        public void setSnapshotPolicyName(String snapshotPolicyName) {
            this.snapshotPolicyName = snapshotPolicyName;
        }
    }

    public static class QueryPolicyEbsSnapResponse {
        /** 返回状态码（800为成功，900为处理中/失败，详见errorCode）。 */
        @JsonProperty("statusCode")
        private Integer statusCode;

        /** 成功或失败时的描述，一般为英文描述。 */
        @JsonProperty("message")
        private String message;

        /** 成功或失败时的描述，一般为中文描述。 */
        @JsonProperty("description")
        private String description;

        /** 参考响应示例。 */
        @JsonProperty("returnObj")
        private QueryPolicyEbsSnapReturnObjResponse returnObj;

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

        public QueryPolicyEbsSnapReturnObjResponse getReturnObj() {
            return this.returnObj;
        }

        public void setReturnObj(QueryPolicyEbsSnapReturnObjResponse returnObj) {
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

    public static class QueryPolicyEbsSnapReturnObjResponse {
        /** 自动快照策略总数量。 */
        @JsonProperty("snapshotPolicyTotalCount")
        private Integer snapshotPolicyTotalCount;

        /** 自动快照策略列表。 */
        @JsonProperty("snapshotPolicyList")
        private List<QueryPolicyEbsSnapReturnObjSnapshotPolicyListResponse> snapshotPolicyList;

        public Integer getSnapshotPolicyTotalCount() {
            return this.snapshotPolicyTotalCount;
        }

        public void setSnapshotPolicyTotalCount(Integer snapshotPolicyTotalCount) {
            this.snapshotPolicyTotalCount = snapshotPolicyTotalCount;
        }

        public List<QueryPolicyEbsSnapReturnObjSnapshotPolicyListResponse> getSnapshotPolicyList() {
            return this.snapshotPolicyList;
        }

        public void setSnapshotPolicyList(
                List<QueryPolicyEbsSnapReturnObjSnapshotPolicyListResponse> snapshotPolicyList) {
            this.snapshotPolicyList = snapshotPolicyList;
        }
    }

    public static class QueryPolicyEbsSnapReturnObjSnapshotPolicyListResponse {
        /** 自动快照策略ID。 */
        @JsonProperty("snapshotPolicyID")
        private String snapshotPolicyID;

        /** 自动快照策略名称。 */
        @JsonProperty("snapshotPolicyName")
        private String snapshotPolicyName;

        /** 自动快照策略状态，取值范围： ●activated:启用。 ●deactivated：停用。 */
        @JsonProperty("snapshotPolicyStatus")
        private String snapshotPolicyStatus;

        /** 创建快照的重复日期，0-6分别代表周日-周六，多个日期用英文逗号隔开。 */
        @JsonProperty("repeatWeekdays")
        private String repeatWeekdays;

        /** 创建快照的重复时间，0-23分别代表零点-23点，多个时间用英文逗号隔开。 */
        @JsonProperty("repeatTimes")
        private String repeatTimes;

        /** 创建快照的保留时间，输入范围为[-1，1-65535]，-1代表永久保留。单位为天。 */
        @JsonProperty("retentionTime")
        private Integer retentionTime;

        /** 企业项目。 */
        @JsonProperty("projectID")
        private String projectID;

        /** 关联云硬盘的数量。 */
        @JsonProperty("boundDiskNum")
        private Integer boundDiskNum;

        /** 策略创建时间。 */
        @JsonProperty("snapshotPolicyCreateTime")
        private String snapshotPolicyCreateTime;

        public String getSnapshotPolicyID() {
            return this.snapshotPolicyID;
        }

        public void setSnapshotPolicyID(String snapshotPolicyID) {
            this.snapshotPolicyID = snapshotPolicyID;
        }

        public String getSnapshotPolicyName() {
            return this.snapshotPolicyName;
        }

        public void setSnapshotPolicyName(String snapshotPolicyName) {
            this.snapshotPolicyName = snapshotPolicyName;
        }

        public String getSnapshotPolicyStatus() {
            return this.snapshotPolicyStatus;
        }

        public void setSnapshotPolicyStatus(String snapshotPolicyStatus) {
            this.snapshotPolicyStatus = snapshotPolicyStatus;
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

        public String getProjectID() {
            return this.projectID;
        }

        public void setProjectID(String projectID) {
            this.projectID = projectID;
        }

        public Integer getBoundDiskNum() {
            return this.boundDiskNum;
        }

        public void setBoundDiskNum(Integer boundDiskNum) {
            this.boundDiskNum = boundDiskNum;
        }

        public String getSnapshotPolicyCreateTime() {
            return this.snapshotPolicyCreateTime;
        }

        public void setSnapshotPolicyCreateTime(String snapshotPolicyCreateTime) {
            this.snapshotPolicyCreateTime = snapshotPolicyCreateTime;
        }
    }
}
