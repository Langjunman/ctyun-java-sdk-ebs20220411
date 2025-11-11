package cn.ctyun.apis;

import cn.ctyun.sdk.*;
import cn.ctyun.sdk.Credential;
import cn.ctyun.sdk.CtyunClient;
import cn.ctyun.sdk.CtyunRequestException;

import org.junit.jupiter.api.Test;

class EbsQuerySizeEbsSnapApiTest {
    @Test
    void send() throws CtyunRequestException {
        CtyunClient ctyunClient = CtyunClient.defaultClient();
        Credential credential = new Credential("<YOUR_AK>", "<YOUR_SK>");
        // Credential credential = Credential.credentialFromEnv();
        Apis apis = new Apis("<YOUR_ENDPOINT>", ctyunClient);

        EbsQuerySizeEbsSnapApi.QuerySizeEbsSnapRequest request =
                new EbsQuerySizeEbsSnapApi.QuerySizeEbsSnapRequest();
        request.setRegionID("fc862f71-d629-4a0e-9fe0-b104963b3f05");

        EbsQuerySizeEbsSnapApi.QuerySizeEbsSnapResponse response =
                apis.ebsQuerySizeEbsSnapApi.send(credential, request);
        System.out.println(response);
    }
}
