package cn.ctyun.apis;

import static cn.ctyun.apis.Apis.ENDPOINT_NAME;

import cn.ctyun.sdk.*;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** 您可以通过快照快速创建出多个具有相同数据的云硬盘，可用于业务的快速部署。 */
public class EbsNewFromSnapshotEbsSnapApi {
    private final CtyunRequestTemplate template;
    private final CtyunClient client;

    public EbsNewFromSnapshotEbsSnapApi(CtyunClient client) {
        this.client = client;
        this.template =
                new CtyunRequestTemplate(
                        ENDPOINT_NAME,
                        "POST",
                        "/v4/ebs/new-from-snapshot-ebs-snap",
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
    public NewFromSnapshotEbsSnapResponse send(
            Credential credential, NewFromSnapshotEbsSnapRequest request)
            throws CtyunRequestException {
        CtyunRequestBuilder builder = new CtyunRequestBuilder(template);
        builder.withCredential(credential);
        CtyunRequest ctReq = builder.build();
        ctReq.writeJson(request, template.contentType);
        CtyunResponse response = this.client.requestToEndpoint(ctReq);
        return response.parse(NewFromSnapshotEbsSnapResponse.class);
    }

    public static class NewFromSnapshotEbsSnapRequest {
        /** 快照ID。 */
        @JsonProperty("snapshotID")
        private String snapshotID;

        /** 客户端存根，用于保证订单幂等性。要求单个云平台账户内唯一。 */
        @JsonProperty("clientToken")
        private String clientToken;

        /** 资源池ID。 */
        @JsonProperty("regionID")
        private String regionID;

        /** 是否多云主机挂载，取值范围： ●true：是 ●false：否 默认值：false */
        @JsonProperty("multiAttach")
        private Boolean multiAttach;

        /** 企业项目ID，默认为”0” */
        @JsonProperty("projectID")
        private String projectID;

        /** 磁盘模式。当前仅支持VBD。 ●VBD（Virtual Block Device）：虚拟块存储设备。 */
        @JsonProperty("diskMode")
        private String diskMode;

        /** 磁盘命名，单账户单资源池下，命名需唯一。 仅允许英文字母、数字及_或者-，长度为2-63字符，不能以特殊字符开头。 */
        @JsonProperty("diskName")
        private String diskName;

        /**
         * 磁盘大小，单位GB。数据盘的取值范围为： ●超高IO/高IO/极速型SSD/普通IO：10GB~32768GB ●XSSD-0：10GB-65536GB
         * ●XSSD-1：20GB-65536GB ●XSSD-2：512GB-65536GB
         */
        @JsonProperty("diskSize")
        private Integer diskSize;

        /** 是否按需下单，取值范围： ●true：是 ●false：否 默认值：true */
        @JsonProperty("onDemand")
        private Boolean onDemand;

        /** 包周期类型，取值范围： ●year：包年。 ●month：包月。 onDemand为false时，必须指定该参数。 */
        @JsonProperty("cycleType")
        private String cycleType;

        /** 包周期数。onDemand为false时必须指定。 周期为年（year）时，周期最大长度不能超过5年。 周期为月（month）时，周期最大长度不能超过60月。 */
        @JsonProperty("cycleCount")
        private Integer cycleCount;

        public String getSnapshotID() {
            return this.snapshotID;
        }

        public void setSnapshotID(String snapshotID) {
            this.snapshotID = snapshotID;
        }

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
    }

    public static class NewFromSnapshotEbsSnapResponse {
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
        private NewFromSnapshotEbsSnapReturnObjResponse returnObj;

        /** 业务细分码，为product.module.code三段式码，请参考错误码。 */
        @JsonProperty("errorCode")
        private String errorCode;

        /** 业务细分码，为product.module.code三段式大驼峰码，请参考错误码。 */
        @JsonProperty("error")
        private String error;

        /**
         * 错误明细。一般情况下，会对订单侧(bss)的云硬盘订单业务相关的错误做明确的错误映射和提升，有唯一对应的errorCode。
         * 其他订单侧(bss)的错误，以ebs.order.procFailed的errorCode统一映射返回，并在errorDetail中返回订单侧的详细错误信息。
         */
        @JsonProperty("errorDetail")
        private NewFromSnapshotEbsSnapErrorDetailResponse errorDetail;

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

        public NewFromSnapshotEbsSnapReturnObjResponse getReturnObj() {
            return this.returnObj;
        }

        public void setReturnObj(NewFromSnapshotEbsSnapReturnObjResponse returnObj) {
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

        public NewFromSnapshotEbsSnapErrorDetailResponse getErrorDetail() {
            return this.errorDetail;
        }

        public void setErrorDetail(NewFromSnapshotEbsSnapErrorDetailResponse errorDetail) {
            this.errorDetail = errorDetail;
        }
    }

    public static class NewFromSnapshotEbsSnapReturnObjResponse {
        /** 订单ID。调用方在拿到masterOrderID之后，在若干错误情况下，可以使用materOrderID进一步确认订单状态及资源状态。 */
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

        /** 资源所属的资源池ID。 */
        @JsonProperty("regionID")
        private String regionID;

        /** 资源明细列表，参考表resources。 */
        @JsonProperty("resources")
        private List<NewFromSnapshotEbsSnapReturnObjResourcesResponse> resources;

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

        public List<NewFromSnapshotEbsSnapReturnObjResourcesResponse> getResources() {
            return this.resources;
        }

        public void setResources(List<NewFromSnapshotEbsSnapReturnObjResourcesResponse> resources) {
            this.resources = resources;
        }
    }

    public static class NewFromSnapshotEbsSnapErrorDetailResponse {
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

    public static class NewFromSnapshotEbsSnapReturnObjResourcesResponse {
        /** 云硬盘ID。 */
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

        /** 是否是主资源。 */
        @JsonProperty("isMaster")
        private Boolean isMaster;

        /** 资源规格，即为磁盘大小，单位为GB。 */
        @JsonProperty("itemValue")
        private Integer itemValue;

        /** 云硬盘名称。 */
        @JsonProperty("diskName")
        private String diskName;

        /** 云硬盘资源类型EBS（只有一种）。 */
        @JsonProperty("resourceType")
        private String resourceType;

        /** 订单ID。 */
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

        public String getDiskName() {
            return this.diskName;
        }

        public void setDiskName(String diskName) {
            this.diskName = diskName;
        }

        public String getResourceType() {
            return this.resourceType;
        }

        public void setResourceType(String resourceType) {
            this.resourceType = resourceType;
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
