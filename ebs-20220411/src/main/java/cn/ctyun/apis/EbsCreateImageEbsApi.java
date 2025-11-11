package cn.ctyun.apis;

import static cn.ctyun.apis.Apis.ENDPOINT_NAME;

import cn.ctyun.sdk.*;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** 为未挂载的数据盘/系统盘创建私有镜像。 */
public class EbsCreateImageEbsApi {
    private final CtyunRequestTemplate template;
    private final CtyunClient client;

    public EbsCreateImageEbsApi(CtyunClient client) {
        this.client = client;
        this.template =
                new CtyunRequestTemplate(
                        ENDPOINT_NAME, "POST", "/v4/ebs/create-image-ebs", "application/json");
    }

    /**
     * 发起请求
     *
     * @param credential 用户信息
     * @param request 请求
     * @return 响应
     * @throws CtyunRequestException 异常
     */
    public CreateImageEbsResponse send(Credential credential, CreateImageEbsRequest request)
            throws CtyunRequestException {
        CtyunRequestBuilder builder = new CtyunRequestBuilder(template);
        builder.withCredential(credential);
        CtyunRequest ctReq = builder.build();
        ctReq.writeJson(request, template.contentType);
        CtyunResponse response = this.client.requestToEndpoint(ctReq);
        return response.parse(CreateImageEbsResponse.class);
    }

    public static class CreateImageEbsRequest {
        /** 资源池ID。 */
        @JsonProperty("regionID")
        private String regionID;

        /** 要创建镜像的云硬盘ID。 */
        @JsonProperty("diskID")
        private String diskID;

        /** 镜像名称。注意：长度为2~32个字符，只能由数字、字母、“-”组成，不能以数字、“-”开头，且不能以“-”结尾。 */
        @JsonProperty("imageName")
        private String imageName;

        /** 镜像描述信息。注意：长度为1~128个字符，不允许换行，不允许空白字符开头或结尾。 */
        @JsonProperty("description")
        private String description;

        /** 企业项目ID，默认值“0”。 */
        @JsonProperty("projectID")
        private String projectID;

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

        public String getImageName() {
            return this.imageName;
        }

        public void setImageName(String imageName) {
            this.imageName = imageName;
        }

        public String getDescription() {
            return this.description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getProjectID() {
            return this.projectID;
        }

        public void setProjectID(String projectID) {
            this.projectID = projectID;
        }
    }

    public static class CreateImageEbsResponse {
        /** 返回状态码(800为成功，900为失败)。 */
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
        private CreateImageEbsReturnObjResponse returnObj;

        /** 业务细分码，为Product.Module.Code三段式码。请参考错误码。 */
        @JsonProperty("errorCode")
        private String errorCode;

        /** 业务细分码，为Product.Module.Code三段式大驼峰码。请参考错误码。 */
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

        public CreateImageEbsReturnObjResponse getReturnObj() {
            return this.returnObj;
        }

        public void setReturnObj(CreateImageEbsReturnObjResponse returnObj) {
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

    public static class CreateImageEbsReturnObjResponse {
        /** 镜像列表。 */
        @JsonProperty("images")
        private List<CreateImageEbsReturnObjImagesResponse> images;

        public List<CreateImageEbsReturnObjImagesResponse> getImages() {
            return this.images;
        }

        public void setImages(List<CreateImageEbsReturnObjImagesResponse> images) {
            this.images = images;
        }
    }

    public static class CreateImageEbsReturnObjImagesResponse {
        /** 镜像ID。 */
        @JsonProperty("imageID")
        private String imageID;

        /** 镜像名称。 */
        @JsonProperty("imageName")
        private String imageName;

        /**
         * 镜像类型。取值范围（值：描述）：<br>
         * （空或空字符串）：系统盘镜像；<br>
         * data_disk_image：数据盘镜像。
         */
        @JsonProperty("imageType")
        private String imageType;

        /** 镜像大小，单位为byte，返回时正在队列中或者创建中，值为0。 */
        @JsonProperty("size")
        private Integer size;

        /** 镜像状态，见枚举值。 */
        @JsonProperty("status")
        private String status;

        /** 镜像可见类型，始终为private（私有镜像）。 */
        @JsonProperty("visibility")
        private String visibility;

        /** 私有镜像来源的系统盘/数据盘ID。 */
        @JsonProperty("diskID")
        private String diskID;

        /** 磁盘容量，单位为GB。 */
        @JsonProperty("diskSize")
        private Integer diskSize;

        /**
         * 磁盘格式，取值范围（值：描述）：<br>
         * qcow2：QCOW2格式；<br>
         * raw：RAW格式；<br>
         * vhd：VHD格式；<br>
         * vmdk：VMDK格式。
         */
        @JsonProperty("diskFormat")
        private String diskFormat;

        /** 可用区名称。 */
        @JsonProperty("azName")
        private String azName;

        /** 企业项目。 */
        @JsonProperty("projectID")
        private String projectID;

        /** 镜像描述。 */
        @JsonProperty("description")
        private String description;

        /**
         * 镜像系统架构，取值范围（值：描述）：<br>
         * aarch64：AArch64架构，仅支持UEFI启动方式；<br>
         * x86_64：x86_64架构，支持BIOS和UEFI启动方式。
         */
        @JsonProperty("architecture")
        private String architecture;

        /** 容器格式。 */
        @JsonProperty("containerFormat")
        private String containerFormat;

        /** 镜像创建时间，epoch秒数，即从1970-01-01 00:00:00 UTC到当前时间的秒数。 */
        @JsonProperty("createdTime")
        private Long createdTime;

        /** 镜像更新时间，epoch秒数，即从1970-01-01 00:00:00 UTC到当前时间的秒数。 */
        @JsonProperty("updatedTime")
        private Long updatedTime;

        /** 最大内存。 */
        @JsonProperty("maximumRAM")
        private Integer maximumRAM;

        /** 最小内存。 */
        @JsonProperty("minimumRAM")
        private Integer minimumRAM;

        /** 操作系统的发行版名称。 */
        @JsonProperty("osDistro")
        private String osDistro;

        /**
         * 操作系统类型，取值范围（值：描述）：<br>
         * linux：Linux系操作系统；<br>
         * windows：Windows系操作系统。
         */
        @JsonProperty("osType")
        private String osType;

        /** 操作系统版本。 */
        @JsonProperty("osVersion")
        private String osVersion;

        /** 私有镜像来源的云主机/物理机ID。 */
        @JsonProperty("sourceServerID")
        private String sourceServerID;

        public String getImageID() {
            return this.imageID;
        }

        public void setImageID(String imageID) {
            this.imageID = imageID;
        }

        public String getImageName() {
            return this.imageName;
        }

        public void setImageName(String imageName) {
            this.imageName = imageName;
        }

        public String getImageType() {
            return this.imageType;
        }

        public void setImageType(String imageType) {
            this.imageType = imageType;
        }

        public Integer getSize() {
            return this.size;
        }

        public void setSize(Integer size) {
            this.size = size;
        }

        public String getStatus() {
            return this.status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getVisibility() {
            return this.visibility;
        }

        public void setVisibility(String visibility) {
            this.visibility = visibility;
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

        public String getDiskFormat() {
            return this.diskFormat;
        }

        public void setDiskFormat(String diskFormat) {
            this.diskFormat = diskFormat;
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

        public String getDescription() {
            return this.description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getArchitecture() {
            return this.architecture;
        }

        public void setArchitecture(String architecture) {
            this.architecture = architecture;
        }

        public String getContainerFormat() {
            return this.containerFormat;
        }

        public void setContainerFormat(String containerFormat) {
            this.containerFormat = containerFormat;
        }

        public Long getCreatedTime() {
            return this.createdTime;
        }

        public void setCreatedTime(Long createdTime) {
            this.createdTime = createdTime;
        }

        public Long getUpdatedTime() {
            return this.updatedTime;
        }

        public void setUpdatedTime(Long updatedTime) {
            this.updatedTime = updatedTime;
        }

        public Integer getMaximumRAM() {
            return this.maximumRAM;
        }

        public void setMaximumRAM(Integer maximumRAM) {
            this.maximumRAM = maximumRAM;
        }

        public Integer getMinimumRAM() {
            return this.minimumRAM;
        }

        public void setMinimumRAM(Integer minimumRAM) {
            this.minimumRAM = minimumRAM;
        }

        public String getOsDistro() {
            return this.osDistro;
        }

        public void setOsDistro(String osDistro) {
            this.osDistro = osDistro;
        }

        public String getOsType() {
            return this.osType;
        }

        public void setOsType(String osType) {
            this.osType = osType;
        }

        public String getOsVersion() {
            return this.osVersion;
        }

        public void setOsVersion(String osVersion) {
            this.osVersion = osVersion;
        }

        public String getSourceServerID() {
            return this.sourceServerID;
        }

        public void setSourceServerID(String sourceServerID) {
            this.sourceServerID = sourceServerID;
        }
    }
}
