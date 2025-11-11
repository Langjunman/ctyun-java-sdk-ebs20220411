package cn.ctyun.apis;

import cn.ctyun.sdk.Credential;
import cn.ctyun.sdk.CtyunClient;
import cn.ctyun.sdk.CtyunRequestException;
import cn.ctyun.sdk.Endpoint;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class EbsNewEbsApiTest {
    @Test
    void send() throws CtyunRequestException {
        String endpoint = EbsAccessConfig.get("endpoint.ebs");
        String ak = EbsAccessConfig.get("ak");
        String sk = EbsAccessConfig.get("sk");

        CtyunClient ctyunClient = CtyunClient.defaultClient();
        Credential credential = new Credential(ak, sk);
        ctyunClient.registerEndpoint(new Endpoint("ebs", endpoint));

        EbsNewEbsApi.NewEbsRequest request = new EbsNewEbsApi.NewEbsRequest();
        request.setClientToken(UUID.randomUUID().toString().replace("-", ""));
        request.setRegionID(EbsAccessConfig.get("region.huadong1"));
        request.setDiskMode("VBD");
        request.setDiskType("SATA");
        request.setDiskName("disk-javasdk-test-01");
        request.setDiskSize(10);
        request.setOnDemand(false);
        request.setCycleType("month");
        request.setCycleCount(1);
        request.setAzName(EbsAccessConfig.get("az.huadong1_az1"));

        EbsNewEbsApi.NewEbsResponse response = new EbsNewEbsApi(ctyunClient).send(credential, request);
        Integer status_code = response.getStatusCode();
        String error_code = response.getErrorCode();

        if (error_code == null) {
            System.out.printf("API状态码与错误码: {\"statusCode\": %s, \"errorCode\": null}\n", status_code);
            return;
        }
        System.out.printf("API状态码与错误码: {\"statusCode\": %s, \"errorCode\": \"%s\"}\n", status_code, error_code);
    }
}
