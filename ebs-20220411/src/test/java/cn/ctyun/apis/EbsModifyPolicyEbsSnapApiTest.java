package cn.ctyun.apis;

import cn.ctyun.sdk.Credential;
import cn.ctyun.sdk.CtyunClient;
import cn.ctyun.sdk.CtyunRequestException;
import cn.ctyun.sdk.Endpoint;
import org.junit.jupiter.api.Test;

class EbsModifyPolicyEbsSnapApiTest {
    @Test
    void send() throws CtyunRequestException {
        String endpoint = EbsAccessConfig.get("endpoint.ebs");
        String ak = EbsAccessConfig.get("ak");
        String sk = EbsAccessConfig.get("sk");

        CtyunClient ctyunClient = CtyunClient.defaultClient();
        Credential credential = new Credential(ak, sk);
        ctyunClient.registerEndpoint(new Endpoint("ebs", endpoint));

        EbsModifyPolicyEbsSnapApi.ModifyPolicyEbsSnapRequest request =
            new EbsModifyPolicyEbsSnapApi.ModifyPolicyEbsSnapRequest();
        request.setRegionID(EbsAccessConfig.get("region.huadong1"));
        request.setSnapshotPolicyID("c21e80b4-a2aa-4bd1-96e2-5885134089b5");
        request.setRepeatWeekdays("4,5,6");

        EbsModifyPolicyEbsSnapApi.ModifyPolicyEbsSnapResponse response =
            new EbsModifyPolicyEbsSnapApi(ctyunClient).send(credential, request);
        Integer status_code = response.getStatusCode();
        String error_code = response.getErrorCode();

        if (error_code == null) {
            System.out.printf("API状态码与错误码: {\"statusCode\": %s, \"errorCode\": null}\n", status_code);
            return;
        }
        System.out.printf("API状态码与错误码: {\"statusCode\": %s, \"errorCode\": \"%s\"}\n", status_code, error_code);
    }
}
