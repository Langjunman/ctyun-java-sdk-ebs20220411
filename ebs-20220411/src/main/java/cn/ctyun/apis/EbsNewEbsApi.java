package cn.ctyun.apis;

import static cn.ctyun.apis.Apis.ENDPOINT_NAME;

import cn.ctyun.sdk.*;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** 支持按需/包年包月创建云硬盘。 */
public class EbsNewEbsApi {
    private final CtyunRequestTemplate template;
    private final CtyunClient client;

    public EbsNewEbsApi(CtyunClient client) {
        this.client = client;
        this.template =
                new CtyunRequestTemplate(
                        ENDPOINT_NAME, "POST", "/v4/ebs/new-ebs", "application/json");
    }

    /**
     * 发起请求
     *
     * @param credential 用户信息
     * @param request 请求
     * @return 响应
     * @throws CtyunRequestException 异常
     */
    public NewEbsResponse send(Credential credential, NewEbsRequest request)
            throws CtyunRequestException {
        CtyunRequestBuilder builder = new CtyunRequestBuilder(template);
        builder.withCredential(credential);
        CtyunRequest ctReq = builder.build();
        ctReq.writeJson(request, template.contentType);
        CtyunResponse response = this.client.requestToEndpoint(ctReq);
        return response.parse(NewEbsResponse.class);
    }

    public static class NewEbsRequest {
        /** 客户端存根，用于保证订单幂等性。要求单个云平台账户内唯一。 */
        @JsonProperty("clientToken")
        private String clientToken;

        /** 资源池ID。 */
        @JsonProperty("regionID")
        private String regionID;

        /** 是否多云主机挂载，取值范围： ●true：是 ●false：否 默认值：false */
        @JsonProperty("multiAttach")
        private Boolean multiAttach;

        /** 是否加密盘，取值范围： ●true：是 ●false：否 默认值：false 共享盘、ISCSI模式磁盘、极速型SSD类型盘、XSSD系列盘不支持加密。 */
        @JsonProperty("isEncrypt")
        private Boolean isEncrypt;

        /** 如果是加密盘，需要提供kms的uuid，传入空字符串""则使用默认密钥。 */
        @JsonProperty("kmsUUID")
        private String kmsUUID;

        /** 企业项目ID，默认为0。 */
        @JsonProperty("projectID")
        private String projectID;

        /**
         * 云硬盘磁盘模式，分为： ●VBD（Virtual Block Device）：虚拟块存储设备。 ●ISCSI （Internet Small Computer System
         * Interface）：小型计算机系统接口。 ●FCSAN（Fibre Channel SAN）：光纤通道协议的SAN网络。
         */
        @JsonProperty("diskMode")
        private String diskMode;

        /**
         * 云硬盘类型及相关限制： ●SATA：普通IO ●SAS：高IO，只有该类型支持FCSAN模式 ●SSD：超高IO ●FAST-SSD：极速型SSD，不支持ISCSI模式
         * ●XSSD-0、XSSD-1、XSSD-2：X系列云硬盘，不支持加密，不支持ISCSI模式或FCSAN模式
         */
        @JsonProperty("diskType")
        private String diskType;

        /** 磁盘命名，单账户单资源池下，命名需唯一。 仅允许英文字母、数字及_或者-，长度为2-63字符，不能以特殊字符开头。 */
        @JsonProperty("diskName")
        private String diskName;

        /**
         * 云硬盘大小，单位GB。数据盘的取值范围： ●超高IO/高IO/极速型SSD/普通IO：10GB~32768GB ●XSSD-0：10GB-65536GB
         * ●XSSD-1：20GB-65536GB ●XSSD-2：512GB-65536GB
         */
        @JsonProperty("diskSize")
        private Integer diskSize;

        /** 是否按需下单，取值范围： ●true：是 ●false：否 默认值：true */
        @JsonProperty("onDemand")
        private Boolean onDemand;

        /** 包周期类型，year：年，month：月。 onDemand为false时，必须指定year和month的值。 */
        @JsonProperty("cycleType")
        private String cycleType;

        /** 包周期数。onDemand为false时必须指定。 周期为年（year）时，周期最大长度不能超过5年。 周期为月（month）时，周期最大长度不能超过60月。 */
        @JsonProperty("cycleCount")
        private Integer cycleCount;

        /**
         * 镜像ID，如果用镜像创建，只支持数据盘的私有镜像和共享镜像，所创建的数据盘的所在地域要与镜像源一致，容量不可小于镜像对应的磁盘容量。
         * 不支持批量创建操作，从镜像创建的数据盘不支持加密、ISCSI和FCSAN高级配置。
         */
        @JsonProperty("imageID")
        private String imageID;

        /** 多可用区资源池下，必须指定可用区。 */
        @JsonProperty("azName")
        private String azName;

        /**
         * XSSD类型盘的预配置iops值，最小值为1，其他类型的盘不支持设置。具体取值范围如下： ●XSSD-0：（基础IOPS（min{1800+12×容量， 10,000}） +
         * 预配置IOPS） ≤ min{500×容量，50,000} ●XSSD-1：（基础IOPS（min{1800+50×容量， 50000}） + 预配置IOPS） ≤
         * min{500×容量，100000} ●XSSD-2：（基础IOPS（min{3000+50×容量， 100000}） + 预配置IOPS） ≤
         * min{500×容量，1000000}
         */
        @JsonProperty("provisionedIops")
        private Integer provisionedIops;

        /** 设置全部快照是否随盘删除，取值范围： ●true：是 ●false：否 默认值：false */
        @JsonProperty("deleteSnapWithEbs")
        private Boolean deleteSnapWithEbs;

        /** 设置云硬盘标签，实际绑定标签的结果请查询云硬盘详情的labels返回值是否如预期。 */
        @JsonProperty("labels")
        private List<NewEbsLabelsRequest> labels;

        /**
         * 云硬盘备份ID参数，有以下限制： ●从备份创建盘仅支持VBD模式。 ●新盘容量不能小于备份源盘容量。 ●不支持配置加密属性（自动与备份源盘保持一致）。 ●备份状态必须是可用。
         */
        @JsonProperty("backupID")
        private String backupID;

        /** 专属云存储池ID，对应的资源池ID需要是专属云的资源池ID。 */
        @JsonProperty("decPoolID")
        private String decPoolID;

        public String getClientToken() {
            return this.clientToken;
        }

        public void setClientToken(String clientToken) {
            this.clientToken = clientToken;
        }

        public String getRegionID() {
            return this.regionID;
        }

        public void setRegionID(String regionID) {
            this.regionID = regionID;
        }

        public Boolean getMultiAttach() {
            return this.multiAttach;
        }

        public void setMultiAttach(Boolean multiAttach) {
            this.multiAttach = multiAttach;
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

        public String getProjectID() {
            return this.projectID;
        }

        public void setProjectID(String projectID) {
            this.projectID = projectID;
        }

        public String getDiskMode() {
            return this.diskMode;
        }

        public void setDiskMode(String diskMode) {
            this.diskMode = diskMode;
        }

        public String getDiskType() {
            return this.diskType;
        }

        public void setDiskType(String diskType) {
            this.diskType = diskType;
        }

        public String getDiskName() {
            return this.diskName;
        }

        public void setDiskName(String diskName) {
            this.diskName = diskName;
        }

        public Integer getDiskSize() {
            return this.diskSize;
        }

        public void setDiskSize(Integer diskSize) {
            this.diskSize = diskSize;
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

        public String getImageID() {
            return this.imageID;
        }

        public void setImageID(String imageID) {
            this.imageID = imageID;
        }

        public String getAzName() {
            return this.azName;
        }

        public void setAzName(String azName) {
            this.azName = azName;
        }

        public Integer getProvisionedIops() {
            return this.provisionedIops;
        }

        public void setProvisionedIops(Integer provisionedIops) {
            this.provisionedIops = provisionedIops;
        }

        public Boolean getDeleteSnapWithEbs() {
            return this.deleteSnapWithEbs;
        }

        public void setDeleteSnapWithEbs(Boolean deleteSnapWithEbs) {
            this.deleteSnapWithEbs = deleteSnapWithEbs;
        }

        public List<NewEbsLabelsRequest> getLabels() {
            return this.labels;
        }

        public void setLabels(List<NewEbsLabelsRequest> labels) {
            this.labels = labels;
        }

        public String getBackupID() {
            return this.backupID;
        }

        public void setBackupID(String backupID) {
            this.backupID = backupID;
        }

        public String getDecPoolID() {
            return this.decPoolID;
        }

        public void setDecPoolID(String decPoolID) {
            this.decPoolID = decPoolID;
        }
    }

    public static class NewEbsLabelsRequest {
        /** 标签的key值，长度不能超过32个字符。 */
        @JsonProperty("key")
        private String key;

        /** 标签的value值，长度不能超过32个字符。 */
        @JsonProperty("value")
        private String value;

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
    }

    public static class NewEbsResponse {
        /** 返回状态码(800为成功，900为处理中/失败)。 */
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
        private NewEbsReturnObjResponse returnObj;

        /** 业务细分码，为Product.Module.Code三段式码.请参考错误码。 */
        @JsonProperty("errorCode")
        private String errorCode;

        /** 业务细分码，为Product.Module.Code三段式大驼峰码. 请参考错误码。 */
        @JsonProperty("error")
        private String error;

        /**
         * 错误明细。一般情况下，会对订单侧(bss)的云硬盘订单业务相关的错误做明确的错误映射和提升，有唯一对应的errorCode。<br>
         * 其他订单侧(bss)的错误，以Ebs.Order.ProcFailed的errorCode统一映射返回，并在errorDetail中返回订单侧的详细错误信息。
         */
        @JsonProperty("errorDetail")
        private NewEbsErrorDetailResponse errorDetail;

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

        public NewEbsReturnObjResponse getReturnObj() {
            return this.returnObj;
        }

        public void setReturnObj(NewEbsReturnObjResponse returnObj) {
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

        public NewEbsErrorDetailResponse getErrorDetail() {
            return this.errorDetail;
        }

        public void setErrorDetail(NewEbsErrorDetailResponse errorDetail) {
            this.errorDetail = errorDetail;
        }
    }

    public static class NewEbsReturnObjResponse {
        /** 订单ID。调用方在拿到masterOrderID之后，在若干错误情况下，可以使用materOrderID进一步确认订单状态及资源状态。参考错误码。 */
        @JsonProperty("masterOrderID")
        private String masterOrderID;

        /** 订单号。 */
        @JsonProperty("masterOrderNO")
        private String masterOrderNO;

        /** 主资源ID。 */
        @JsonProperty("masterResourceID")
        private String masterResourceID;

        /** 主资源状态。只有主订单资源会返回。 */
        @JsonProperty("masterResourceStatus")
        private String masterResourceStatus;

        /** 资源所属资源池ID。 */
        @JsonProperty("regionID")
        private String regionID;

        /** 资源明细列表，参考表resources。 */
        @JsonProperty("resources")
        private List<NewEbsReturnObjResourcesResponse> resources;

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

        public String getMasterResourceID() {
            return this.masterResourceID;
        }

        public void setMasterResourceID(String masterResourceID) {
            this.masterResourceID = masterResourceID;
        }

        public String getMasterResourceStatus() {
            return this.masterResourceStatus;
        }

        public void setMasterResourceStatus(String masterResourceStatus) {
            this.masterResourceStatus = masterResourceStatus;
        }

        public String getRegionID() {
            return this.regionID;
        }

        public void setRegionID(String regionID) {
            this.regionID = regionID;
        }

        public List<NewEbsReturnObjResourcesResponse> getResources() {
            return this.resources;
        }

        public void setResources(List<NewEbsReturnObjResourcesResponse> resources) {
            this.resources = resources;
        }
    }

    public static class NewEbsErrorDetailResponse {
        /** bss错误明细码，包含于bss格式化JSON错误信息中。 */
        @JsonProperty("bssErrCode")
        private String bssErrCode;

        /** bss错误信息，包含于bss格式化JSON错误信息中。 */
        @JsonProperty("bssErrMsg")
        private String bssErrMsg;

        /** 无法明确解码bss错误信息时，原样透出的bss错误信息。 */
        @JsonProperty("bssOrigErr")
        private String bssOrigErr;

        /** bss格式化JSON错误信息的前置提示信息。 */
        @JsonProperty("bssErrPrefixHint")
        private String bssErrPrefixHint;

        public String getBssErrCode() {
            return this.bssErrCode;
        }

        public void setBssErrCode(String bssErrCode) {
            this.bssErrCode = bssErrCode;
        }

        public String getBssErrMsg() {
            return this.bssErrMsg;
        }

        public void setBssErrMsg(String bssErrMsg) {
            this.bssErrMsg = bssErrMsg;
        }

        public String getBssOrigErr() {
            return this.bssOrigErr;
        }

        public void setBssOrigErr(String bssOrigErr) {
            this.bssOrigErr = bssOrigErr;
        }

        public String getBssErrPrefixHint() {
            return this.bssErrPrefixHint;
        }

        public void setBssErrPrefixHint(String bssErrPrefixHint) {
            this.bssErrPrefixHint = bssErrPrefixHint;
        }
    }

    public static class NewEbsReturnObjResourcesResponse {
        /** 资源底层ID，即云硬盘ID。 */
        @JsonProperty("diskID")
        private String diskID;

        /** 订单ID。 */
        @JsonProperty("orderID")
        private String orderID;

        /** 启动时刻，epoch时戳，毫秒精度。 */
        @JsonProperty("startTime")
        private Long startTime;

        /** 创建时刻，epoch时戳，毫秒精度。 */
        @JsonProperty("createTime")
        private Long createTime;

        /** 更新时刻，epoch时戳，毫秒精度。 */
        @JsonProperty("updateTime")
        private Long updateTime;

        /** 资源状态。 */
        @JsonProperty("status")
        private Integer status;

        /** 是否是主资源项。 */
        @JsonProperty("isMaster")
        private Boolean isMaster;

        /** 资源规格，即为磁盘大小，单位为GB。 */
        @JsonProperty("itemValue")
        private Integer itemValue;

        /** 资源类型，云硬盘为EBS。 */
        @JsonProperty("resourceType")
        private String resourceType;

        /** 云硬盘名称。 */
        @JsonProperty("diskName")
        private String diskName;

        /** 订单ID。调用方在拿到masterOrderID之后，在若干错误情况下，可以使用materOrderID进一步确认订单状态及资源状态。 */
        @JsonProperty("masterOrderID")
        private String masterOrderID;

        /** 主资源ID。 */
        @JsonProperty("masterResourceID")
        private String masterResourceID;

        public String getDiskID() {
            return this.diskID;
        }

        public void setDiskID(String diskID) {
            this.diskID = diskID;
        }

        public String getOrderID() {
            return this.orderID;
        }

        public void setOrderID(String orderID) {
            this.orderID = orderID;
        }

        public Long getStartTime() {
            return this.startTime;
        }

        public void setStartTime(Long startTime) {
            this.startTime = startTime;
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

        public Integer getStatus() {
            return this.status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public Boolean getIsMaster() {
            return this.isMaster;
        }

        public void setIsMaster(Boolean isMaster) {
            this.isMaster = isMaster;
        }

        public Integer getItemValue() {
            return this.itemValue;
        }

        public void setItemValue(Integer itemValue) {
            this.itemValue = itemValue;
        }

        public String getResourceType() {
            return this.resourceType;
        }

        public void setResourceType(String resourceType) {
            this.resourceType = resourceType;
        }

        public String getDiskName() {
            return this.diskName;
        }

        public void setDiskName(String diskName) {
            this.diskName = diskName;
        }

        public String getMasterOrderID() {
            return this.masterOrderID;
        }

        public void setMasterOrderID(String masterOrderID) {
            this.masterOrderID = masterOrderID;
        }

        public String getMasterResourceID() {
            return this.masterResourceID;
        }

        public void setMasterResourceID(String masterResourceID) {
            this.masterResourceID = masterResourceID;
        }
    }
}
