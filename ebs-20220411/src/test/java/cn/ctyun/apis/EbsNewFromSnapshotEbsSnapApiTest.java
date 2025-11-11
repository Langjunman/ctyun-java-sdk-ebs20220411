package cn.ctyun.apis;

import cn.ctyun.sdk.Credential;
import cn.ctyun.sdk.CtyunClient;
import cn.ctyun.sdk.CtyunRequestException;
import cn.ctyun.sdk.Endpoint;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class EbsNewFromSnapshotEbsSnapApiTest {
    @Test
    void send() throws CtyunRequestException {
        String endpoint = EbsAccessConfig.get("endpoint.ebs");
        String ak = EbsAccessConfig.get("ak");
        String sk = EbsAccessConfig.get("sk");

        CtyunClient ctyunClient = CtyunClient.defaultClient();
        Credential credential = new Credential(ak, sk);
        ctyunClient.registerEndpoint(new Endpoint("ebs", endpoint));

        EbsNewFromSnapshotEbsSnapApi.NewFromSnapshotEbsSnapRequest request =
            new EbsNewFromSnapshotEbsSnapApi.NewFromSnapshotEbsSnapRequest();
        request.setClientToken(UUID.randomUUID().toString().replace("-", ""));
        request.setSnapshotID("c8ddfadf-0df4-472f-8ca3-2f60c696ae37");
        request.setRegionID(EbsAccessConfig.get("region.huadong1"));
        request.setDiskMode("VBD");
        request.setDiskName("disk-javasdk-test-03");
        request.setDiskSize(20);

        EbsNewFromSnapshotEbsSnapApi.NewFromSnapshotEbsSnapResponse response =
            new EbsNewFromSnapshotEbsSnapApi(ctyunClient).send(credential, request);
        Integer status_code = response.getStatusCode();
        String error_code = response.getErrorCode();

        if (error_code == null) {
            System.out.printf("API状态码与错误码: {\"statusCode\": %s, \"errorCode\": null}\n", status_code);
            return;
        }
        System.out.printf("API状态码与错误码: {\"statusCode\": %s, \"errorCode\": \"%s\"}\n", status_code, error_code);
    }
}
