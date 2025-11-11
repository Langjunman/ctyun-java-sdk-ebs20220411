package cn.ctyun.apis;

import static cn.ctyun.apis.Apis.ENDPOINT_NAME;

import cn.ctyun.sdk.*;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** 基于资源池ID和云硬盘名称查询云硬盘详情。 */
public class EbsQueryEbsByNameApi {
    private final CtyunRequestTemplate template;
    private final CtyunClient client;

    public EbsQueryEbsByNameApi(CtyunClient client) {
        this.client = client;
        this.template =
                new CtyunRequestTemplate(
                        ENDPOINT_NAME, "GET", "/v4/ebs/info-by-name-ebs", "application/json");
    }

    /**
     * 发起请求
     *
     * @param credential 用户信息
     * @param request 请求
     * @return 响应
     * @throws CtyunRequestException 异常
     */
    public QueryEbsByNameResponse send(Credential credential, QueryEbsByNameRequest request)
            throws CtyunRequestException {
        CtyunRequestBuilder builder = new CtyunRequestBuilder(template);
        builder.withCredential(credential);
        CtyunRequest ctReq = builder.build();
        if (request.regionID != null) {
            ctReq.addParam("regionID", request.regionID);
            request.regionID = null;
        }
        if (request.diskName != null) {
            ctReq.addParam("diskName", request.diskName);
            request.diskName = null;
        }
        CtyunResponse response = this.client.requestToEndpoint(ctReq);
        return response.parse(QueryEbsByNameResponse.class);
    }

    public static class QueryEbsByNameRequest {
        /** 资源池ID。 */
        @JsonProperty("regionID")
        private String regionID;

        /** 云硬盘名称。 */
        @JsonProperty("diskName")
        private String diskName;

        public String getRegionID() {
            return this.regionID;
        }

        public void setRegionID(String regionID) {
            this.regionID = regionID;
        }

        public String getDiskName() {
            return this.diskName;
        }

        public void setDiskName(String diskName) {
            this.diskName = diskName;
        }
    }

    public static class QueryEbsByNameResponse {
        /** 返回状态码(800为成功，900为失败)。 */
        @JsonProperty("statusCode")
        private Integer statusCode;

        /** 成功或失败时的描述，一般为英文描述。 */
        @JsonProperty("message")
        private String message;

        /** 成功或失败时的描述，一般为中文描述。 */
        @JsonProperty("description")
        private String description;

        /** 云硬盘信息查询结果。 */
        @JsonProperty("returnObj")
        private QueryEbsByNameReturnObjResponse returnObj;

        /** 业务细分码，为product.module.code三段式码，请参考错误码。 */
        @JsonProperty("errorCode")
        private String errorCode;

        /** 业务细分码，为product.module.code三段式大驼峰码，请参考错误码。 */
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

        public QueryEbsByNameReturnObjResponse getReturnObj() {
            return this.returnObj;
        }

        public void setReturnObj(QueryEbsByNameReturnObjResponse returnObj) {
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

    public static class QueryEbsByNameReturnObjResponse {
        /** 云硬盘名称。 */
        @JsonProperty("diskName")
        private String diskName;

        /** 云硬盘ID。 */
        @JsonProperty("diskID")
        private String diskID;

        /** 磁盘大小，单位为GB。 */
        @JsonProperty("diskSize")
        private Integer diskSize;

        /**
         * 磁盘规格类型，取值为： ●SATA：普通IO。 ●SAS：高IO。 ●SSD：超高IO。 ●FAST-SSD：极速型SSD。
         * ●XSSD-0、XSSD-1、XSSD-2：X系列云硬盘。
         */
        @JsonProperty("diskType")
        private String diskType;

        /**
         * 云硬盘磁盘模式，取值为： ●VBD（Virtual Block Device）：虚拟块存储设备。 ●ISCSI （Internet Small Computer System
         * Interface）：小型计算机系统接口。 ●FCSAN（Fibre Channel SAN）：光纤通道协议的SAN网络。
         */
        @JsonProperty("diskMode")
        private String diskMode;

        /** 参考 <a href='https://www.ctyun.cn/document/10027696/10168629'>云硬盘使用状态</a> */
        @JsonProperty("diskStatus")
        private String diskStatus;

        /** 创建时刻，epoch时戳，精度毫秒。 */
        @JsonProperty("createTime")
        private Long createTime;

        /** 更新时刻，epoch时戳，精度毫秒。 */
        @JsonProperty("updateTime")
        private Long updateTime;

        /** 过期时刻，epoch时戳，精度毫秒。 */
        @JsonProperty("expireTime")
        private Long expireTime;

        /** 只有为系统盘时才返回该字段。 */
        @JsonProperty("isSystemVolume")
        private Boolean isSystemVolume;

        /** 是否随云主机一起订购。 */
        @JsonProperty("isPackaged")
        private Boolean isPackaged;

        /** 绑定的云主机名称，有挂载时才返回 */
        @JsonProperty("instanceName")
        private String instanceName;

        /** 绑定的云主机ID，有挂载时才返回。 */
        @JsonProperty("instanceID")
        private String instanceID;

        /** 云主机状态，参考<a href='https://www.ctyun.cn/document/10027696/10168629'>云主机使用状态</a> */
        @JsonProperty("instanceStatus")
        private String instanceStatus;

        /** 是否是共享云硬盘。 */
        @JsonProperty("multiAttach")
        private Boolean multiAttach;

        /** 挂载信息。如果是共享挂载云硬盘，则返回多项；无挂载时不返回该字段。 */
        @JsonProperty("attachments")
        private List<QueryEbsByNameReturnObjAttachmentsResponse> attachments;

        /** 云硬盘所属的企业项目ID。 */
        @JsonProperty("projectID")
        private String projectID;

        /** 是否是加密盘。 */
        @JsonProperty("isEncrypt")
        private Boolean isEncrypt;

        /** 加密盘密钥UUID，是加密盘时才返回。 */
        @JsonProperty("kmsUUID")
        private String kmsUUID;

        /** 是否按需订购，按需时才返回该字段。 */
        @JsonProperty("onDemand")
        private Boolean onDemand;

        /** 包周期类型，year：年，month：月。非按需时才返回。 */
        @JsonProperty("cycleType")
        private String cycleType;

        /** 包周期数，非按需时才返回。 */
        @JsonProperty("cycleCount")
        private Integer cycleCount;

        /** 资源池ID。 */
        @JsonProperty("regionID")
        private String regionID;

        /** 多可用区下的可用区名称。 */
        @JsonProperty("azName")
        private String azName;

        /** 云硬盘是否已冻结。 */
        @JsonProperty("diskFreeze")
        private Boolean diskFreeze;

        /** XSSD类型盘的预配置iops，未配置返回0，其他类型盘不返回。 */
        @JsonProperty("provisionedIops")
        private Integer provisionedIops;

        /** 云硬盘绑定的快照策略ID，若没有绑定则返回null。 */
        @JsonProperty("snapshotPolicyID")
        private String snapshotPolicyID;

        /** 标签信息。资源池支持标签功能才返回。 */
        @JsonProperty("labels")
        private List<QueryEbsByNameReturnObjLabelsResponse> labels;

        /** 专属云存储池ID，只有磁盘为专属云盘时才返回。 */
        @JsonProperty("decPoolID")
        private String decPoolID;

        /** 专属云存储池名称，只有磁盘为专属云盘时才返回。 */
        @JsonProperty("decPoolName")
        private String decPoolName;

        /** 是否随云硬盘释放快照。只有支持快照的资源池会返回。 */
        @JsonProperty("deleteSnapWithEbs")
        private String deleteSnapWithEbs;

        /** 云硬盘iops。只有资源池支持展示iops才会返回。 */
        @JsonProperty("iops")
        private Integer iops;

        /** 云硬盘吞吐量，单位为MB/s。只有资源池支持展示吞吐量才会返回。 */
        @JsonProperty("throughput")
        private Float throughput;

        /** 云硬盘创建源类型。只有单独订购的盘在有数据源场景下返回，取值为:image/snapshot/backup。 */
        @JsonProperty("volumeSourceType")
        private String volumeSourceType;

        /** 云硬盘创建源ID。只有单独订购的盘在有数据源场景下返回。 */
        @JsonProperty("volumeSourceID")
        private String volumeSourceID;

        public String getDiskName() {
            return this.diskName;
        }

        public void setDiskName(String diskName) {
            this.diskName = diskName;
        }

        public String getDiskID() {
            return this.diskID;
        }

        public void setDiskID(String diskID) {
            this.diskID = diskID;
        }

        public Integer getDiskSize() {
            return this.diskSize;
        }

        public void setDiskSize(Integer diskSize) {
            this.diskSize = diskSize;
        }

        public String getDiskType() {
            return this.diskType;
        }

        public void setDiskType(String diskType) {
            this.diskType = diskType;
        }

        public String getDiskMode() {
            return this.diskMode;
        }

        public void setDiskMode(String diskMode) {
            this.diskMode = diskMode;
        }

        public String getDiskStatus() {
            return this.diskStatus;
        }

        public void setDiskStatus(String diskStatus) {
            this.diskStatus = diskStatus;
        }

        public Long getCreateTime() {
            return this.createTime;
        }

        public void setCreateTime(Long createTime) {
            this.createTime = createTime;
        }

        public Long getUpdateTime() {
            return this.updateTime;
        }

        public void setUpdateTime(Long updateTime) {
            this.updateTime = updateTime;
        }

        public Long getExpireTime() {
            return this.expireTime;
        }

        public void setExpireTime(Long expireTime) {
            this.expireTime = expireTime;
        }

        public Boolean getIsSystemVolume() {
            return this.isSystemVolume;
        }

        public void setIsSystemVolume(Boolean isSystemVolume) {
            this.isSystemVolume = isSystemVolume;
        }

        public Boolean getIsPackaged() {
            return this.isPackaged;
        }

        public void setIsPackaged(Boolean isPackaged) {
            this.isPackaged = isPackaged;
        }

        public String getInstanceName() {
            return this.instanceName;
        }

        public void setInstanceName(String instanceName) {
            this.instanceName = instanceName;
        }

        public String getInstanceID() {
            return this.instanceID;
        }

        public void setInstanceID(String instanceID) {
            this.instanceID = instanceID;
        }

        public String getInstanceStatus() {
            return this.instanceStatus;
        }

        public void setInstanceStatus(String instanceStatus) {
            this.instanceStatus = instanceStatus;
        }

        public Boolean getMultiAttach() {
            return this.multiAttach;
        }

        public void setMultiAttach(Boolean multiAttach) {
            this.multiAttach = multiAttach;
        }

        public List<QueryEbsByNameReturnObjAttachmentsResponse> getAttachments() {
            return this.attachments;
        }

        public void setAttachments(List<QueryEbsByNameReturnObjAttachmentsResponse> attachments) {
            this.attachments = attachments;
        }

        public String getProjectID() {
            return this.projectID;
        }

        public void setProjectID(String projectID) {
            this.projectID = projectID;
        }

        public Boolean getIsEncrypt() {
            return this.isEncrypt;
        }

        public void setIsEncrypt(Boolean isEncrypt) {
            this.isEncrypt = isEncrypt;
        }

        public String getKmsUUID() {
            return this.kmsUUID;
        }

        public void setKmsUUID(String kmsUUID) {
            this.kmsUUID = kmsUUID;
        }

        public Boolean getOnDemand() {
            return this.onDemand;
        }

        public void setOnDemand(Boolean onDemand) {
            this.onDemand = onDemand;
        }

        public String getCycleType() {
            return this.cycleType;
        }

        public void setCycleType(String cycleType) {
            this.cycleType = cycleType;
        }

        public Integer getCycleCount() {
            return this.cycleCount;
        }

        public void setCycleCount(Integer cycleCount) {
            this.cycleCount = cycleCount;
        }

        public String getRegionID() {
            return this.regionID;
        }

        public void setRegionID(String regionID) {
            this.regionID = regionID;
        }

        public String getAzName() {
            return this.azName;
        }

        public void setAzName(String azName) {
            this.azName = azName;
        }

        public Boolean getDiskFreeze() {
            return this.diskFreeze;
        }

        public void setDiskFreeze(Boolean diskFreeze) {
            this.diskFreeze = diskFreeze;
        }

        public Integer getProvisionedIops() {
            return this.provisionedIops;
        }

        public void setProvisionedIops(Integer provisionedIops) {
            this.provisionedIops = provisionedIops;
        }

        public String getSnapshotPolicyID() {
            return this.snapshotPolicyID;
        }

        public void setSnapshotPolicyID(String snapshotPolicyID) {
            this.snapshotPolicyID = snapshotPolicyID;
        }

        public List<QueryEbsByNameReturnObjLabelsResponse> getLabels() {
            return this.labels;
        }

        public void setLabels(List<QueryEbsByNameReturnObjLabelsResponse> labels) {
            this.labels = labels;
        }

        public String getDecPoolID() {
            return this.decPoolID;
        }

        public void setDecPoolID(String decPoolID) {
            this.decPoolID = decPoolID;
        }

        public String getDecPoolName() {
            return this.decPoolName;
        }

        public void setDecPoolName(String decPoolName) {
            this.decPoolName = decPoolName;
        }

        public String getDeleteSnapWithEbs() {
            return this.deleteSnapWithEbs;
        }

        public void setDeleteSnapWithEbs(String deleteSnapWithEbs) {
            this.deleteSnapWithEbs = deleteSnapWithEbs;
        }

        public Integer getIops() {
            return this.iops;
        }

        public void setIops(Integer iops) {
            this.iops = iops;
        }

        public Float getThroughput() {
            return this.throughput;
        }

        public void setThroughput(Float throughput) {
            this.throughput = throughput;
        }

        public String getVolumeSourceType() {
            return this.volumeSourceType;
        }

        public void setVolumeSourceType(String volumeSourceType) {
            this.volumeSourceType = volumeSourceType;
        }

        public String getVolumeSourceID() {
            return this.volumeSourceID;
        }

        public void setVolumeSourceID(String volumeSourceID) {
            this.volumeSourceID = volumeSourceID;
        }
    }

    public static class QueryEbsByNameReturnObjAttachmentsResponse {
        /** 绑定的云主机ID。 */
        @JsonProperty("instanceID")
        private String instanceID;

        /** 挂载ID。 */
        @JsonProperty("attachmentID")
        private String attachmentID;

        /** 挂载的设备名，比如/dev/sda。 */
        @JsonProperty("device")
        private String device;

        public String getInstanceID() {
            return this.instanceID;
        }

        public void setInstanceID(String instanceID) {
            this.instanceID = instanceID;
        }

        public String getAttachmentID() {
            return this.attachmentID;
        }

        public void setAttachmentID(String attachmentID) {
            this.attachmentID = attachmentID;
        }

        public String getDevice() {
            return this.device;
        }

        public void setDevice(String device) {
            this.device = device;
        }
    }

    public static class QueryEbsByNameReturnObjLabelsResponse {
        /** 标签键。 */
        @JsonProperty("key")
        private String key;

        /** 标签值。 */
        @JsonProperty("value")
        private String value;

        /** 标签ID。 */
        @JsonProperty("labelId")
        private String labelId;

        public String getKey() {
            return this.key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public String getValue() {
            return this.value;
        }

        public void setValue(String value) {
            this.value = value;
        }

        public String getLabelId() {
            return this.labelId;
        }

        public void setLabelId(String labelId) {
            this.labelId = labelId;
        }
    }
}
