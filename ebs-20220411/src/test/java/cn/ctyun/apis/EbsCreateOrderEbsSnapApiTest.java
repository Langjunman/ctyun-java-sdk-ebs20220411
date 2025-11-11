package cn.ctyun.apis;

import cn.ctyun.sdk.Credential;
import cn.ctyun.sdk.CtyunClient;
import cn.ctyun.sdk.CtyunRequestException;
import cn.ctyun.sdk.Endpoint;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class EbsCreateOrderEbsSnapApiTest {
    @Test
    void send() throws CtyunRequestException {
        String endpoint = EbsAccessConfig.get("endpoint.ebs");
        String ak = EbsAccessConfig.get("ak");
        String sk = EbsAccessConfig.get("sk");

        CtyunClient ctyunClient = CtyunClient.defaultClient();
        Credential credential = new Credential(ak, sk);
        ctyunClient.registerEndpoint(new Endpoint("ebs", endpoint));

        EbsCreateOrderEbsSnapApi.CreateOrderEbsSnapRequest request =
            new EbsCreateOrderEbsSnapApi.CreateOrderEbsSnapRequest();
        request.setClientToken(UUID.randomUUID().toString().replace("-", ""));
        request.setRegionID(EbsAccessConfig.get("region.huadong1"));
        request.setDiskID("762be1cc-ddc9-47b3-9627-c87439b2c24c");

        EbsCreateOrderEbsSnapApi.CreateOrderEbsSnapResponse response =
            new EbsCreateOrderEbsSnapApi(ctyunClient).send(credential, request);
        Integer status_code = response.getStatusCode();
        String error_code = response.getErrorCode();

        if (error_code == null) {
            System.out.printf("API状态码与错误码: {\"statusCode\": %s, \"errorCode\": null}\n", status_code);
            return;
        }
        System.out.printf("API状态码与错误码: {\"statusCode\": %s, \"errorCode\": \"%s\"}\n", status_code, error_code);
    }
}
