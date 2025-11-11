package cn.ctyun.apis;

import cn.ctyun.sdk.Credential;
import cn.ctyun.sdk.CtyunClient;
import cn.ctyun.sdk.CtyunRequestException;
import cn.ctyun.sdk.Endpoint;
import org.junit.jupiter.api.Test;

class EbsApplyPolicyEbsSnapApiTest {
    @Test
    void send() throws CtyunRequestException {
        String endpoint = EbsAccessConfig.get("endpoint.ebs");
        String ak = EbsAccessConfig.get("ak");
        String sk = EbsAccessConfig.get("sk");

        CtyunClient ctyunClient = CtyunClient.defaultClient();
        Credential credential = new Credential(ak, sk);
        ctyunClient.registerEndpoint(new Endpoint("ebs", endpoint));

        EbsApplyPolicyEbsSnapApi.ApplyPolicyEbsSnapRequest request =
            new EbsApplyPolicyEbsSnapApi.ApplyPolicyEbsSnapRequest();
        request.setRegionID(EbsAccessConfig.get("region.huadong1"));
        request.setSnapshotPolicyID("c21e80b4-a2aa-4bd1-96e2-5885134089b5");
        request.setTargetDiskIDs(
            "e5f40198-2409-400e-90a9-f2ef05a9bc27,762be1cc-ddc9-47b3-9627-c87439b2c24c");

        EbsApplyPolicyEbsSnapApi.ApplyPolicyEbsSnapResponse response =
            new EbsApplyPolicyEbsSnapApi(ctyunClient).send(credential, request);
        Integer status_code = response.getStatusCode();
        String error_code = response.getErrorCode();

        if (error_code == null) {
            System.out.printf("API状态码与错误码: {\"statusCode\": %s, \"errorCode\": null}\n", status_code);
            return;
        }
        System.out.printf("API状态码与错误码: {\"statusCode\": %s, \"errorCode\": \"%s\"}\n", status_code, error_code);
    }
}
