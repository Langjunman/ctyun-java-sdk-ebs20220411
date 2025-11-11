package cn.ctyun.apis;

import static cn.ctyun.apis.Apis.ENDPOINT_NAME;

import cn.ctyun.sdk.*;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** 天翼云云硬盘快照服务以云硬盘的快照使用总容量为粒度进行统计并计费。您可以查询某个资源池下的快照使用量，快照使用总容量为当前云硬盘中所有快照的数据块所占用的存储空间之和。 */
public class EbsQuerySizeEbsSnapApi {
    private final CtyunRequestTemplate template;
    private final CtyunClient client;

    public EbsQuerySizeEbsSnapApi(CtyunClient client) {
        this.client = client;
        this.template =
                new CtyunRequestTemplate(
                        ENDPOINT_NAME,
                        "GET",
                        "/v4/ebs_snapshot/query_size-ebs-snap",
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
    public QuerySizeEbsSnapResponse send(Credential credential, QuerySizeEbsSnapRequest request)
            throws CtyunRequestException {
        CtyunRequestBuilder builder = new CtyunRequestBuilder(template);
        builder.withCredential(credential);
        CtyunRequest ctReq = builder.build();
        if (request.regionID != null) {
            ctReq.addParam("regionID", request.regionID);
            request.regionID = null;
        }
        CtyunResponse response = this.client.requestToEndpoint(ctReq);
        return response.parse(QuerySizeEbsSnapResponse.class);
    }

    public static class QuerySizeEbsSnapRequest {
        /** 资源池ID。 */
        @JsonProperty("regionID")
        private String regionID;

        public String getRegionID() {
            return this.regionID;
        }

        public void setRegionID(String regionID) {
            this.regionID = regionID;
        }
    }

    public static class QuerySizeEbsSnapResponse {
        /** 返回状态码（800为成功，900为失败/处理中）。 */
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
        private QuerySizeEbsSnapReturnObjResponse returnObj;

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

        public QuerySizeEbsSnapReturnObjResponse getReturnObj() {
            return this.returnObj;
        }

        public void setReturnObj(QuerySizeEbsSnapReturnObjResponse returnObj) {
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

    public static class QuerySizeEbsSnapReturnObjResponse {
        /** region下的所有云硬盘快照的使用量，单位为B。 */
        @JsonProperty("snapshotTotalSize")
        private Integer snapshotTotalSize;

        /** 云硬盘快照数量。 */
        @JsonProperty("snapshotTotalCount")
        private Integer snapshotTotalCount;

        /** 可用区名称。 */
        @JsonProperty("azDisplayName")
        private String azDisplayName;

        /** 不同类型的快照占用的使用量详情。 */
        @JsonProperty("details")
        private List<QuerySizeEbsSnapReturnObjDetailsResponse> details;

        public Integer getSnapshotTotalSize() {
            return this.snapshotTotalSize;
        }

        public void setSnapshotTotalSize(Integer snapshotTotalSize) {
            this.snapshotTotalSize = snapshotTotalSize;
        }

        public Integer getSnapshotTotalCount() {
            return this.snapshotTotalCount;
        }

        public void setSnapshotTotalCount(Integer snapshotTotalCount) {
            this.snapshotTotalCount = snapshotTotalCount;
        }

        public String getAzDisplayName() {
            return this.azDisplayName;
        }

        public void setAzDisplayName(String azDisplayName) {
            this.azDisplayName = azDisplayName;
        }

        public List<QuerySizeEbsSnapReturnObjDetailsResponse> getDetails() {
            return this.details;
        }

        public void setDetails(List<QuerySizeEbsSnapReturnObjDetailsResponse> details) {
            this.details = details;
        }
    }

    public static class QuerySizeEbsSnapReturnObjDetailsResponse {
        /**
         * 云硬盘类型，取值为： ●SATA：普通IO。 ●SAS：高IO。 ●SSD：超高IO。 ●FAST-SSD：极速型SSD。
         * ●XSSD-0、XSSD-1、XSSD-2：X系列云硬盘。
         */
        @JsonProperty("volumeType")
        private String volumeType;

        /** 单个类型的云硬盘的快照使用量，单位为B。 */
        @JsonProperty("snapshotSize")
        private Integer snapshotSize;

        public String getVolumeType() {
            return this.volumeType;
        }

        public void setVolumeType(String volumeType) {
            this.volumeType = volumeType;
        }

        public Integer getSnapshotSize() {
            return this.snapshotSize;
        }

        public void setSnapshotSize(Integer snapshotSize) {
            this.snapshotSize = snapshotSize;
        }
    }
}
