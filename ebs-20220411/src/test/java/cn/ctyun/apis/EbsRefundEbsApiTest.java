package cn.ctyun.apis;

import cn.ctyun.sdk.Credential;
import cn.ctyun.sdk.CtyunClient;
import cn.ctyun.sdk.CtyunRequestException;
import cn.ctyun.sdk.Endpoint;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class EbsRefundEbsApiTest {
    @Test
    void send() throws CtyunRequestException {
        String endpoint = EbsAccessConfig.get("endpoint.ebs");
        String ak = EbsAccessConfig.get("ak");
        String sk = EbsAccessConfig.get("sk");

        CtyunClient ctyunClient = CtyunClient.defaultClient();
        Credential credential = new Credential(ak, sk);
        ctyunClient.registerEndpoint(new Endpoint("ebs", endpoint));

        EbsRefundEbsApi.RefundEbsRequest request = new EbsRefundEbsApi.RefundEbsRequest();
        request.setClientToken(UUID.randomUUID().toString().replace("-", ""));
        request.setRegionID(EbsAccessConfig.get("region.huadong1"));
        request.setDiskID("e5f40198-2409-400e-90a9-f2ef05a9bc27");
        request.setDeleteSnapWithEbs(true);

        EbsRefundEbsApi.RefundEbsResponse response = new EbsRefundEbsApi(ctyunClient).send(credential, request);
        Integer status_code = response.getStatusCode();
        String error_code = response.getErrorCode();

        if (error_code == null) {
            System.out.printf("API状态码与错误码: {\"statusCode\": %s, \"errorCode\": null}\n", status_code);
            return;
        }
        System.out.printf("API状态码与错误码: {\"statusCode\": %s, \"errorCode\": \"%s\"}\n", status_code, error_code);
    }
}
