package cn.ctyun.apis;

import static cn.ctyun.apis.Apis.ENDPOINT_NAME;

import cn.ctyun.sdk.*;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** 您可以删除不再需要的快照，以达到节省资源和成本的目的。 */
public class EbsDeleteEbsSnapApi {
    private final CtyunRequestTemplate template;
    private final CtyunClient client;

    public EbsDeleteEbsSnapApi(CtyunClient client) {
        this.client = client;
        this.template =
                new CtyunRequestTemplate(
                        ENDPOINT_NAME,
                        "POST",
                        "/v4/ebs_snapshot/delete-ebs-snap",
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
    public DeleteEbsSnapResponse send(Credential credential, DeleteEbsSnapRequest request)
            throws CtyunRequestException {
        CtyunRequestBuilder builder = new CtyunRequestBuilder(template);
        builder.withCredential(credential);
        CtyunRequest ctReq = builder.build();
        ctReq.writeJson(request, template.contentType);
        CtyunResponse response = this.client.requestToEndpoint(ctReq);
        return response.parse(DeleteEbsSnapResponse.class);
    }

    public static class DeleteEbsSnapRequest {
        /** 资源池ID，请根据查询资源池列表接口返回值进行传参，获取“regionId”参数。 */
        @JsonProperty("regionID")
        private String regionID;

        /**
         * 云硬盘快照ID列表，请根据“查询快照列表接口”，获取snapshotID参数的返回值并进行传参。当refundOrder为true时不校验该字段，将删除所有的快照，该字段传[
         * ]即可。
         */
        @JsonProperty("snapshotIDs")
        private List<String> snapshotIDs;

        /** 是否退订该硬盘下的所有的快照，取值范围： ●true：将删除所有的快照并删除订单 ●false：只删除快照不删除订单 默认值为false。 */
        @JsonProperty("refundOrder")
        private Boolean refundOrder;

        /** 云硬盘ID。 */
        @JsonProperty("diskID")
        private String diskID;

        public String getRegionID() {
            return this.regionID;
        }

        public void setRegionID(String regionID) {
            this.regionID = regionID;
        }

        public List<String> getSnapshotIDs() {
            return this.snapshotIDs;
        }

        public void setSnapshotIDs(List<String> snapshotIDs) {
            this.snapshotIDs = snapshotIDs;
        }

        public Boolean getRefundOrder() {
            return this.refundOrder;
        }

        public void setRefundOrder(Boolean refundOrder) {
            this.refundOrder = refundOrder;
        }

        public String getDiskID() {
            return this.diskID;
        }

        public void setDiskID(String diskID) {
            this.diskID = diskID;
        }
    }

    public static class DeleteEbsSnapResponse {
        /** 返回状态码（800为成功，900为处理中/失败）。 */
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
        private DeleteEbsSnapReturnObjResponse returnObj;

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

        public DeleteEbsSnapReturnObjResponse getReturnObj() {
            return this.returnObj;
        }

        public void setReturnObj(DeleteEbsSnapReturnObjResponse returnObj) {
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

    public static class DeleteEbsSnapReturnObjResponse {
        /** 删除快照任务ID，仅删除不退订时返回该字段。 */
        @JsonProperty("snapshotJobID")
        private String snapshotJobID;

        /** 状态不允许删除的快照ID列表，仅删除不退订时返回该字段。 */
        @JsonProperty("notAllowedList")
        private List<String> notAllowedList;

        /** 不存在的快照ID列表，仅删除不退订时返回该字段。 */
        @JsonProperty("notFoundList")
        private List<String> notFoundList;

        /** 主订单ID，退订时返回该参数，普通删除无该字段。 */
        @JsonProperty("masterOrderID")
        private String masterOrderID;

        /** 主订单号，退订时返回该参数，普通删除无该字段。 */
        @JsonProperty("masterOrderNO")
        private String masterOrderNO;

        /** 资源池ID，退订时返回该参数，普通删除无该字段。 */
        @JsonProperty("regionID")
        private String regionID;

        public String getSnapshotJobID() {
            return this.snapshotJobID;
        }

        public void setSnapshotJobID(String snapshotJobID) {
            this.snapshotJobID = snapshotJobID;
        }

        public List<String> getNotAllowedList() {
            return this.notAllowedList;
        }

        public void setNotAllowedList(List<String> notAllowedList) {
            this.notAllowedList = notAllowedList;
        }

        public List<String> getNotFoundList() {
            return this.notFoundList;
        }

        public void setNotFoundList(List<String> notFoundList) {
            this.notFoundList = notFoundList;
        }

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
}
