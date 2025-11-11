package cn.ctyun.apis;

import static cn.ctyun.apis.Apis.ENDPOINT_NAME;

import cn.ctyun.sdk.*;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** 无。 */
public class EbsListEbsSnapApi {
    private final CtyunRequestTemplate template;
    private final CtyunClient client;

    public EbsListEbsSnapApi(CtyunClient client) {
        this.client = client;
        this.template =
                new CtyunRequestTemplate(
                        ENDPOINT_NAME, "GET", "/v4/ebs_snapshot/list-ebs-snap", "application/json");
    }

    /**
     * 发起请求
     *
     * @param credential 用户信息
     * @param request 请求
     * @return 响应
     * @throws CtyunRequestException 异常
     */
    public ListEbsSnapResponse send(Credential credential, ListEbsSnapRequest request)
            throws CtyunRequestException {
        CtyunRequestBuilder builder = new CtyunRequestBuilder(template);
        builder.withCredential(credential);
        CtyunRequest ctReq = builder.build();
        if (request.regionID != null) {
            ctReq.addParam("regionID", request.regionID);
            request.regionID = null;
        }
        if (request.diskID != null) {
            ctReq.addParam("diskID", request.diskID);
            request.diskID = null;
        }
        if (request.snapshotID != null) {
            ctReq.addParam("snapshotID", request.snapshotID);
            request.snapshotID = null;
        }
        if (request.snapshotName != null) {
            ctReq.addParam("snapshotName", request.snapshotName);
            request.snapshotName = null;
        }
        if (request.snapshotStatus != null) {
            ctReq.addParam("snapshotStatus", request.snapshotStatus);
            request.snapshotStatus = null;
        }
        if (request.snapshotType != null) {
            ctReq.addParam("snapshotType", request.snapshotType);
            request.snapshotType = null;
        }
        if (request.volumeAttr != null) {
            ctReq.addParam("volumeAttr", request.volumeAttr);
            request.volumeAttr = null;
        }
        if (request.retentionPolicy != null) {
            ctReq.addParam("retentionPolicy", request.retentionPolicy);
            request.retentionPolicy = null;
        }
        if (request.maxResults != null) {
            ctReq.addParam("maxResults", String.valueOf(request.maxResults));
            request.maxResults = null;
        }
        if (request.nextToken != null) {
            ctReq.addParam("nextToken", request.nextToken);
            request.nextToken = null;
        }
        CtyunResponse response = this.client.requestToEndpoint(ctReq);
        return response.parse(ListEbsSnapResponse.class);
    }

    public static class ListEbsSnapRequest {
        /** 资源池ID，请根据查询资源池列表接口返回值进行传参，获取“regionId”参数。 */
        @JsonProperty("regionID")
        private String regionID;

        /** 云硬盘ID。 */
        @JsonProperty("diskID")
        private String diskID;

        /** 云硬盘快照ID。 */
        @JsonProperty("snapshotID")
        private String snapshotID;

        /** 云硬盘快照名称。支持输入名称的一部分做模糊匹配。 */
        @JsonProperty("snapshotName")
        private String snapshotName;

        /**
         * 云硬盘快照状态。取值为：<br>
         * ●available：可用。<br>
         * ●freezing：冻结。<br>
         * ●creating：创建中。<br>
         * ●deleting：删除中。<br>
         * ●rollbacking：回滚中。<br>
         * ●cloning：从快照创建云硬盘中。<br>
         * ●error：错误。
         */
        @JsonProperty("snapshotStatus")
        private String snapshotStatus;

        /**
         * 云硬盘快照创建类型。取值为：<br>
         * ●manu：手动。<br>
         * ●timer：自动。
         */
        @JsonProperty("snapshotType")
        private String snapshotType;

        /**
         * 云硬盘属性。取值为：<br>
         * ●data：数据盘。<br>
         * ●system：系统盘。
         */
        @JsonProperty("volumeAttr")
        private String volumeAttr;

        /**
         * 云硬盘快照保留策略。取值为：<br>
         * ●forever：永久保留。<br>
         * ●custom：自定义保留天数。
         */
        @JsonProperty("retentionPolicy")
        private String retentionPolicy;

        /**
         * 期望返回快照的数量，默认10，最大值为1000。默认值仅当参数nextToken指定了参数值时才有效，否则默认值及整个参数都无效。受此参数限制而未返回的快照，可通过nextToken参数带入返回消息中returnObj对象里同名参数的值进行接续查询。
         */
        @JsonProperty("maxResults")
        private Integer maxResults;

        /**
         * 期望返回的首个快照的标志，默认为满足以上请求参数过滤条件的最后创建的快照的标志。默认值仅当参数maxResults指定了参数值时才有效，否则默认值及整个参数都无效。返回的快照数受参数maxResults限制，一般首次请求不为此参数指定参数值，后续指定返回消息中returnObj对象里同名参数的值进行接续查询。
         */
        @JsonProperty("nextToken")
        private String nextToken;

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

        public String getSnapshotID() {
            return this.snapshotID;
        }

        public void setSnapshotID(String snapshotID) {
            this.snapshotID = snapshotID;
        }

        public String getSnapshotName() {
            return this.snapshotName;
        }

        public void setSnapshotName(String snapshotName) {
            this.snapshotName = snapshotName;
        }

        public String getSnapshotStatus() {
            return this.snapshotStatus;
        }

        public void setSnapshotStatus(String snapshotStatus) {
            this.snapshotStatus = snapshotStatus;
        }

        public String getSnapshotType() {
            return this.snapshotType;
        }

        public void setSnapshotType(String snapshotType) {
            this.snapshotType = snapshotType;
        }

        public String getVolumeAttr() {
            return this.volumeAttr;
        }

        public void setVolumeAttr(String volumeAttr) {
            this.volumeAttr = volumeAttr;
        }

        public String getRetentionPolicy() {
            return this.retentionPolicy;
        }

        public void setRetentionPolicy(String retentionPolicy) {
            this.retentionPolicy = retentionPolicy;
        }

        public Integer getMaxResults() {
            return this.maxResults;
        }

        public void setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
        }

        public String getNextToken() {
            return this.nextToken;
        }

        public void setNextToken(String nextToken) {
            this.nextToken = nextToken;
        }
    }

    public static class ListEbsSnapResponse {
        /** 返回状态码（800为成功，900为失败）。 */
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
        private ListEbsSnapReturnObjResponse returnObj;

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

        public ListEbsSnapReturnObjResponse getReturnObj() {
            return this.returnObj;
        }

        public void setReturnObj(ListEbsSnapReturnObjResponse returnObj) {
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

    public static class ListEbsSnapReturnObjResponse {
        /** 云硬盘快照使用量，单位为B。 */
        @JsonProperty("snapshotSize")
        private Integer snapshotSize;

        /** 云硬盘快照总个数。 */
        @JsonProperty("snapshotTotal")
        private Integer snapshotTotal;

        /** 云硬盘快照列表。 */
        @JsonProperty("snapshotList")
        private List<ListEbsSnapReturnObjSnapshotListResponse> snapshotList;

        /** 云硬盘手动快照总个数，只有传diskID时返回此字段。 */
        @JsonProperty("snapshotManuTotal")
        private Integer snapshotManuTotal;

        /** 下一个快照的标志。当下一个快照不存在时，此字段没有有效返回值。仅当请求参数指定nextToken或maxResults时此参数才有意义。 */
        @JsonProperty("nextToken")
        private String nextToken;

        public Integer getSnapshotSize() {
            return this.snapshotSize;
        }

        public void setSnapshotSize(Integer snapshotSize) {
            this.snapshotSize = snapshotSize;
        }

        public Integer getSnapshotTotal() {
            return this.snapshotTotal;
        }

        public void setSnapshotTotal(Integer snapshotTotal) {
            this.snapshotTotal = snapshotTotal;
        }

        public List<ListEbsSnapReturnObjSnapshotListResponse> getSnapshotList() {
            return this.snapshotList;
        }

        public void setSnapshotList(List<ListEbsSnapReturnObjSnapshotListResponse> snapshotList) {
            this.snapshotList = snapshotList;
        }

        public Integer getSnapshotManuTotal() {
            return this.snapshotManuTotal;
        }

        public void setSnapshotManuTotal(Integer snapshotManuTotal) {
            this.snapshotManuTotal = snapshotManuTotal;
        }

        public String getNextToken() {
            return this.nextToken;
        }

        public void setNextToken(String nextToken) {
            this.nextToken = nextToken;
        }
    }

    public static class ListEbsSnapReturnObjSnapshotListResponse {
        /** 可用区名称。 */
        @JsonProperty("availabilityZone")
        private String availabilityZone;

        /** 云硬盘快照名称。 */
        @JsonProperty("snapshotName")
        private String snapshotName;

        /**
         * 云硬盘快照状态，<br>
         * creating/deleting/rollbacking<br>
         * /cloning/available/error，<br>
         * 分别对应创建中/<br>
         * 删除中/回滚中<br>
         * /从快照创建云硬盘中/<br>
         * 可用/错误
         */
        @JsonProperty("snapshotStatus")
        private String snapshotStatus;

        /** 创建时间。 */
        @JsonProperty("createTime")
        private String createTime;

        /** 可用区名称。 */
        @JsonProperty("azName")
        private String azName;

        /** 删除时间。 */
        @JsonProperty("deleteTime")
        private String deleteTime;

        /** 描述信息。 */
        @JsonProperty("description")
        private String description;

        /** 过期时间。 */
        @JsonProperty("expireTime")
        private String expireTime;

        /** 是否被冻结。 */
        @JsonProperty("freezing")
        private Boolean freezing;

        /** 是否是加密盘。 */
        @JsonProperty("isEncryted")
        private Boolean isEncryted;

        /** 是否跨AZ。 */
        @JsonProperty("isMaz")
        private Boolean isMaz;

        /** 资源池ID。 */
        @JsonProperty("regionID")
        private String regionID;

        /** 是否是按需计费资源。 */
        @JsonProperty("isTalkOrder")
        private Boolean isTalkOrder;

        /** 快照保留策略，取值为： ●custom：自定义保留天数。 ●forever：永久保留。 */
        @JsonProperty("retentionPolicy")
        private String retentionPolicy;

        /** 快照保留时间。 */
        @JsonProperty("retentionTime")
        private String retentionTime;

        /** 快照ID。 */
        @JsonProperty("snapshotID")
        private String snapshotID;

        /** 快照类型，取值为： ●manu：手动。 ●timer：自动。 */
        @JsonProperty("snapshotType")
        private String snapshotType;

        /** 更新时间。 */
        @JsonProperty("updateTime")
        private String updateTime;

        /** 云硬盘属性，取值为： ●data：数据盘。 ●system：系统盘。 */
        @JsonProperty("volumeAttr")
        private String volumeAttr;

        /** 云硬盘名称。 */
        @JsonProperty("volumeName")
        private String volumeName;

        /** 云硬盘大小。 */
        @JsonProperty("volumeSize")
        private Integer volumeSize;

        /**
         * 云硬盘来源，如果为空，<br>
         * 则是普通云硬盘，<br>
         * 如果不为空，<br>
         * 则是由快照创建而来，<br>
         * 显示来源快照ID
         */
        @JsonProperty("volumeSource")
        private String volumeSource;

        /** 云硬盘的状态，请参考<a href="https://www.ctyun.cn/document/10027696/10168629">云硬盘使用状态</a> */
        @JsonProperty("volumeStatus")
        private String volumeStatus;

        /** 云硬盘ID。 */
        @JsonProperty("diskID")
        private String diskID;

        /**
         * 云硬盘类型，取值为： ●SATA：普通IO。 ●SAS：高IO。 ●SSD：超高IO。 ●FAST-SSD：极速型SSD。
         * ●XSSD-0、XSSD-1、XSSD-2：X系列云硬盘。
         */
        @JsonProperty("volumeType")
        private String volumeType;

        public String getAvailabilityZone() {
            return this.availabilityZone;
        }

        public void setAvailabilityZone(String availabilityZone) {
            this.availabilityZone = availabilityZone;
        }

        public String getSnapshotName() {
            return this.snapshotName;
        }

        public void setSnapshotName(String snapshotName) {
            this.snapshotName = snapshotName;
        }

        public String getSnapshotStatus() {
            return this.snapshotStatus;
        }

        public void setSnapshotStatus(String snapshotStatus) {
            this.snapshotStatus = snapshotStatus;
        }

        public String getCreateTime() {
            return this.createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getAzName() {
            return this.azName;
        }

        public void setAzName(String azName) {
            this.azName = azName;
        }

        public String getDeleteTime() {
            return this.deleteTime;
        }

        public void setDeleteTime(String deleteTime) {
            this.deleteTime = deleteTime;
        }

        public String getDescription() {
            return this.description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getExpireTime() {
            return this.expireTime;
        }

        public void setExpireTime(String expireTime) {
            this.expireTime = expireTime;
        }

        public Boolean getFreezing() {
            return this.freezing;
        }

        public void setFreezing(Boolean freezing) {
            this.freezing = freezing;
        }

        public Boolean getIsEncryted() {
            return this.isEncryted;
        }

        public void setIsEncryted(Boolean isEncryted) {
            this.isEncryted = isEncryted;
        }

        public Boolean getIsMaz() {
            return this.isMaz;
        }

        public void setIsMaz(Boolean isMaz) {
            this.isMaz = isMaz;
        }

        public String getRegionID() {
            return this.regionID;
        }

        public void setRegionID(String regionID) {
            this.regionID = regionID;
        }

        public Boolean getIsTalkOrder() {
            return this.isTalkOrder;
        }

        public void setIsTalkOrder(Boolean isTalkOrder) {
            this.isTalkOrder = isTalkOrder;
        }

        public String getRetentionPolicy() {
            return this.retentionPolicy;
        }

        public void setRetentionPolicy(String retentionPolicy) {
            this.retentionPolicy = retentionPolicy;
        }

        public String getRetentionTime() {
            return this.retentionTime;
        }

        public void setRetentionTime(String retentionTime) {
            this.retentionTime = retentionTime;
        }

        public String getSnapshotID() {
            return this.snapshotID;
        }

        public void setSnapshotID(String snapshotID) {
            this.snapshotID = snapshotID;
        }

        public String getSnapshotType() {
            return this.snapshotType;
        }

        public void setSnapshotType(String snapshotType) {
            this.snapshotType = snapshotType;
        }

        public String getUpdateTime() {
            return this.updateTime;
        }

        public void setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
        }

        public String getVolumeAttr() {
            return this.volumeAttr;
        }

        public void setVolumeAttr(String volumeAttr) {
            this.volumeAttr = volumeAttr;
        }

        public String getVolumeName() {
            return this.volumeName;
        }

        public void setVolumeName(String volumeName) {
            this.volumeName = volumeName;
        }

        public Integer getVolumeSize() {
            return this.volumeSize;
        }

        public void setVolumeSize(Integer volumeSize) {
            this.volumeSize = volumeSize;
        }

        public String getVolumeSource() {
            return this.volumeSource;
        }

        public void setVolumeSource(String volumeSource) {
            this.volumeSource = volumeSource;
        }

        public String getVolumeStatus() {
            return this.volumeStatus;
        }

        public void setVolumeStatus(String volumeStatus) {
            this.volumeStatus = volumeStatus;
        }

        public String getDiskID() {
            return this.diskID;
        }

        public void setDiskID(String diskID) {
            this.diskID = diskID;
        }

        public String getVolumeType() {
            return this.volumeType;
        }

        public void setVolumeType(String volumeType) {
            this.volumeType = volumeType;
        }
    }
}
