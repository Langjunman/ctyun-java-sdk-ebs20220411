package cn.ctyun.apis;

import static cn.ctyun.apis.Apis.ENDPOINT_NAME;

import cn.ctyun.sdk.*;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** 查询某地域全部云硬盘详情。 */
public class EbsQueryEbsListApi {
    private final CtyunRequestTemplate template;
    private final CtyunClient client;

    public EbsQueryEbsListApi(CtyunClient client) {
        this.client = client;
        this.template =
                new CtyunRequestTemplate(
                        ENDPOINT_NAME, "GET", "/v4/ebs/list-ebs", "application/json");
    }

    /**
     * 发起请求
     *
     * @param credential 用户信息
     * @param request 请求
     * @return 响应
     * @throws CtyunRequestException 异常
     */
    public QueryEbsListResponse send(Credential credential, QueryEbsListRequest request)
            throws CtyunRequestException {
        CtyunRequestBuilder builder = new CtyunRequestBuilder(template);
        builder.withCredential(credential);
        CtyunRequest ctReq = builder.build();
        if (request.regionID != null) {
            ctReq.addParam("regionID", request.regionID);
            request.regionID = null;
        }
        if (request.pageNo != null) {
            ctReq.addParam("pageNo", String.valueOf(request.pageNo));
            request.pageNo = null;
        }
        if (request.pageSize != null) {
            ctReq.addParam("pageSize", String.valueOf(request.pageSize));
            request.pageSize = null;
        }
        if (request.decPoolID != null) {
            ctReq.addParam("decPoolID", request.decPoolID);
            request.decPoolID = null;
        }
        if (request.decPoolName != null) {
            ctReq.addParam("decPoolName", request.decPoolName);
            request.decPoolName = null;
        }
        if (request.azName != null) {
            ctReq.addParam("azName", request.azName);
            request.azName = null;
        }
        if (request.projectID != null) {
            ctReq.addParam("projectID", request.projectID);
            request.projectID = null;
        }
        if (request.diskType != null) {
            ctReq.addParam("diskType", request.diskType);
            request.diskType = null;
        }
        if (request.diskMode != null) {
            ctReq.addParam("diskMode", request.diskMode);
            request.diskMode = null;
        }
        if (request.multiAttach != null) {
            ctReq.addParam("multiAttach", request.multiAttach);
            request.multiAttach = null;
        }
        if (request.isSystemVolume != null) {
            ctReq.addParam("isSystemVolume", request.isSystemVolume);
            request.isSystemVolume = null;
        }
        if (request.isEncrypt != null) {
            ctReq.addParam("isEncrypt", request.isEncrypt);
            request.isEncrypt = null;
        }
        if (request.queryContent != null) {
            ctReq.addParam("queryContent", request.queryContent);
            request.queryContent = null;
        }
        if (request.queryKeys != null) {
            ctReq.addParam("queryKeys", request.queryKeys);
            request.queryKeys = null;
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
        return response.parse(QueryEbsListResponse.class);
    }

    public static class QueryEbsListRequest {
        /** 资源池ID。 */
        @JsonProperty("regionID")
        private String regionID;

        /**
         * 页编号，默认1。当使用分页浏览方案查询可用区账户云硬盘时，此参数用于指定返回页的页编号。当nextToken或maxResults参数有指定参数值时，即采用据token浏览方案查询，此参数失去作用。
         */
        @JsonProperty("pageNo")
        private Integer pageNo;

        /**
         * 页大小，默认10，最大值为300。当使用分页浏览方案查询可用区账户云硬盘时，此参数用于指定返回页的页大小，即单页的盘数量。当nextToken或maxResults参数有指定参数值时，即采用据token浏览方案查询，此参数失去作用。
         */
        @JsonProperty("pageSize")
        private Integer pageSize;

        /** 专属云存储池ID，可以查询该专属池下的所有磁盘。 */
        @JsonProperty("decPoolID")
        private String decPoolID;

        /** 专属云存储池名称，可以查询该专属池下的所有磁盘。 */
        @JsonProperty("decPoolName")
        private String decPoolName;

        /** 可用区。 */
        @JsonProperty("azName")
        private String azName;

        /** 企业项目。 */
        @JsonProperty("projectID")
        private String projectID;

        /**
         * 云硬盘类型。取值为：<br>
         * ●SATA：普通IO。<br>
         * ●SAS：高IO。<br>
         * ●SSD：超高IO。<br>
         * ●FAST-SSD：极速型SSD、<br>
         * ●XSSD-0、XSSD-1、XSSD-2：X系列云硬盘。
         */
        @JsonProperty("diskType")
        private String diskType;

        /**
         * 云硬盘模式。取值为：<br>
         * ●VBD：虚拟块存储设备。<br>
         * ●ISCSI：小型计算机系统接口。<br>
         * ●FCSAN：光纤通道协议的SAN网络。
         */
        @JsonProperty("diskMode")
        private String diskMode;

        /**
         * 是否共享盘。取值为：<br>
         * ●true：共享盘。<br>
         * ●false：非共享盘。
         */
        @JsonProperty("multiAttach")
        private String multiAttach;

        /**
         * 是否为系统盘。取值为：<br>
         * ●true：系统盘。<br>
         * ●false：数据盘。
         */
        @JsonProperty("isSystemVolume")
        private String isSystemVolume;

        /**
         * 是否加密盘。取值为：<br>
         * ●true：加密盘。<br>
         * ●false：非加密盘。
         */
        @JsonProperty("isEncrypt")
        private String isEncrypt;

        /** 模糊查询盘的信息，包括盘ID、盘名称、挂载主机ID、挂载主机名称等信息。 */
        @JsonProperty("queryContent")
        private String queryContent;

        /**
         * 指定模糊查询的键。只有传入queryContent才生效，目前支持的值为name（云硬盘名称）、diskID（云硬盘id）、instanceID(挂载云主机id)。指定多个键则用“,”分隔。
         */
        @JsonProperty("queryKeys")
        private String queryKeys;

        /**
         * 期望返回盘的数量，默认10，最大值为1000。使用此参数时，参数pageNo和pageSize将失去作用。受此参数限制而未返回的盘，可通过nextToken参数带入响应参数中的nextToken参数值进行接续查询。
         */
        @JsonProperty("maxResults")
        private Integer maxResults;

        /**
         * 期望返回的首个盘的标志，默认为满足以上请求参数过滤条件的最后创建的盘的标志。使用此参数时，参数pageNo和pageSize失去作用，返回的盘数受参数maxResults限制。一般使用据token浏览方案查询可用区账户云硬盘时，首次请求不为此参数指定参数值，后续指定返回消息中returnObj对象里同名参数的值进行接续查询。
         */
        @JsonProperty("nextToken")
        private String nextToken;

        public String getRegionID() {
            return this.regionID;
        }

        public void setRegionID(String regionID) {
            this.regionID = regionID;
        }

        public Integer getPageNo() {
            return this.pageNo;
        }

        public void setPageNo(Integer pageNo) {
            this.pageNo = pageNo;
        }

        public Integer getPageSize() {
            return this.pageSize;
        }

        public void setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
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

        public String getAzName() {
            return this.azName;
        }

        public void setAzName(String azName) {
            this.azName = azName;
        }

        public String getProjectID() {
            return this.projectID;
        }

        public void setProjectID(String projectID) {
            this.projectID = projectID;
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

        public String getMultiAttach() {
            return this.multiAttach;
        }

        public void setMultiAttach(String multiAttach) {
            this.multiAttach = multiAttach;
        }

        public String getIsSystemVolume() {
            return this.isSystemVolume;
        }

        public void setIsSystemVolume(String isSystemVolume) {
            this.isSystemVolume = isSystemVolume;
        }

        public String getIsEncrypt() {
            return this.isEncrypt;
        }

        public void setIsEncrypt(String isEncrypt) {
            this.isEncrypt = isEncrypt;
        }

        public String getQueryContent() {
            return this.queryContent;
        }

        public void setQueryContent(String queryContent) {
            this.queryContent = queryContent;
        }

        public String getQueryKeys() {
            return this.queryKeys;
        }

        public void setQueryKeys(String queryKeys) {
            this.queryKeys = queryKeys;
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

    public static class QueryEbsListResponse {
        /** 返回状态码(800为成功，900为失败)。 */
        @JsonProperty("statusCode")
        private Integer statusCode;

        /** 成功或失败时的描述，一般为英文描述。 */
        @JsonProperty("message")
        private String message;

        /** 成功或失败时的描述，一般为中文描述。 */
        @JsonProperty("description")
        private String description;

        /** 返回数据体。 */
        @JsonProperty("returnObj")
        private QueryEbsListReturnObjResponse returnObj;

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

        public QueryEbsListReturnObjResponse getReturnObj() {
            return this.returnObj;
        }

        public void setReturnObj(QueryEbsListReturnObjResponse returnObj) {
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

    public static class QueryEbsListReturnObjResponse {
        /** 返回数据集合。 */
        @JsonProperty("diskList")
        private List<QueryEbsListReturnObjDiskListResponse> diskList;

        /** 云硬盘总数。diskTotal即将废弃，建议使用totalCount。 */
        @JsonProperty("diskTotal")
        private Integer diskTotal;

        /** 当前页记录数目。 */
        @JsonProperty("currentCount")
        private Integer currentCount;

        /** 总记录数。 */
        @JsonProperty("totalCount")
        private Integer totalCount;

        /** 总页数。 */
        @JsonProperty("totalPage")
        private Integer totalPage;

        /** 下一个盘的标志。当下一个盘不存在时，此字段没有有效返回值。当使用分页浏览方案查询可用区账户云硬盘时，此参数没有意义。 */
        @JsonProperty("nextToken")
        private String nextToken;

        public List<QueryEbsListReturnObjDiskListResponse> getDiskList() {
            return this.diskList;
        }

        public void setDiskList(List<QueryEbsListReturnObjDiskListResponse> diskList) {
            this.diskList = diskList;
        }

        public Integer getDiskTotal() {
            return this.diskTotal;
        }

        public void setDiskTotal(Integer diskTotal) {
            this.diskTotal = diskTotal;
        }

        public Integer getCurrentCount() {
            return this.currentCount;
        }

        public void setCurrentCount(Integer currentCount) {
            this.currentCount = currentCount;
        }

        public Integer getTotalCount() {
            return this.totalCount;
        }

        public void setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
        }

        public Integer getTotalPage() {
            return this.totalPage;
        }

        public void setTotalPage(Integer totalPage) {
            this.totalPage = totalPage;
        }

        public String getNextToken() {
            return this.nextToken;
        }

        public void setNextToken(String nextToken) {
            this.nextToken = nextToken;
        }
    }

    public static class QueryEbsListReturnObjDiskListResponse {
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

        /** 创建时刻，epoch时戳，精度为毫秒。 */
        @JsonProperty("createTime")
        private Long createTime;

        /** 更新时刻，epoch时戳，精度为毫秒。 */
        @JsonProperty("updateTime")
        private Long updateTime;

        /** 过期时刻，epoch时戳，精度为毫秒。 */
        @JsonProperty("expireTime")
        private Long expireTime;

        /** 只有为系统盘时才返回该字段。 */
        @JsonProperty("isSystemVolume")
        private Boolean isSystemVolume;

        /** 是否随云主机一起订购。 */
        @JsonProperty("isPackaged")
        private Boolean isPackaged;

        /** 绑定的云主机名称，有挂载时才返回。多挂载情况下只返回第一个。 */
        @JsonProperty("instanceName")
        private String instanceName;

        /** 绑定的云主机ID，有挂载时才返回。多挂载情况下只返回第一个。 */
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
        private List<QueryEbsListReturnObjDiskListAttachmentsResponse> attachments;

        /** 云硬盘所属的企业项目ID。 */
        @JsonProperty("projectID")
        private String projectID;

        /** 是否是加密盘。 */
        @JsonProperty("isEncrypt")
        private Boolean isEncrypt;

        /** 加密盘密钥UUID，是加密盘时才返回。 */
        @JsonProperty("kmsUUID")
        private String kmsUUID;

        /** 资源池ID。 */
        @JsonProperty("regionID")
        private String regionID;

        /** 多可用区下的可用区名字，非多可用区不返回该字段。 */
        @JsonProperty("azName")
        private String azName;

        /** 云硬盘是否已冻结。 */
        @JsonProperty("diskFreeze")
        private Boolean diskFreeze;

        /** XSSD类型盘的预配置iops，未配置返回0，其他类型云硬盘不返回。 */
        @JsonProperty("provisionedIops")
        private Integer provisionedIops;

        /** 专属云存储池ID，只有磁盘为专属云盘时才返回。 */
        @JsonProperty("decPoolID")
        private String decPoolID;

        /** 专属云存储池名称，只有磁盘为专属云盘时才返回。 */
        @JsonProperty("decPoolName")
        private String decPoolName;

        /** 是否随云硬盘释放快照。只有支持快照的资源池会返回。 */
        @JsonProperty("deleteSnapWithEbs")
        private String deleteSnapWithEbs;

        /** 云硬盘绑定的快照策略。只有支持快照的资源池会返回。 */
        @JsonProperty("snapshotPolicyID")
        private String snapshotPolicyID;

        /** 云硬盘iops。只有资源池支持展示iops才会返回。 */
        @JsonProperty("iops")
        private Integer iops;

        /** 云硬盘吞吐量，单位MB/s。只有资源池支持展示吞吐量才会返回。 */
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

        public List<QueryEbsListReturnObjDiskListAttachmentsResponse> getAttachments() {
            return this.attachments;
        }

        public void setAttachments(
                List<QueryEbsListReturnObjDiskListAttachmentsResponse> attachments) {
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

        public String getSnapshotPolicyID() {
            return this.snapshotPolicyID;
        }

        public void setSnapshotPolicyID(String snapshotPolicyID) {
            this.snapshotPolicyID = snapshotPolicyID;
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

    public static class QueryEbsListReturnObjDiskListAttachmentsResponse {
        /** 绑定的云主机ID。 */
        @JsonProperty("instanceID")
        private String instanceID;

        /** 挂载ID。 */
        @JsonProperty("attachmentID")
        private String attachmentID;

        /** 挂载的设备名，例如/dev/sda。 */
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
}
