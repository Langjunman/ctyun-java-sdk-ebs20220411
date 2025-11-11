package cn.ctyun.apis;

import cn.ctyun.sdk.*;
import cn.ctyun.sdk.Credential;
import cn.ctyun.sdk.CtyunClient;
import cn.ctyun.sdk.CtyunRequestException;

import org.junit.jupiter.api.Test;

class EbsSetDeletePolicyEbsApiTest {
    @Test
    void send() throws CtyunRequestException {
        CtyunClient ctyunClient = CtyunClient.defaultClient();
        Credential credential = new Credential("<YOUR_AK>", "<YOUR_SK>");
        // Credential credential = Credential.credentialFromEnv();
        Apis apis = new Apis("<YOUR_ENDPOINT>", ctyunClient);

        EbsSetDeletePolicyEbsApi.SetDeletePolicyEbsRequest request =
                new EbsSetDeletePolicyEbsApi.SetDeletePolicyEbsRequest();
        request.setRegionID("41f64827f25f468595ffa3a5deb5d15d");
        request.setDiskID("4afo4ffa-7fd0-4307-822-69808d2a5cb");
        request.setDeleteSnapWithEbs(true);

        EbsSetDeletePolicyEbsApi.SetDeletePolicyEbsResponse response =
                apis.ebsSetDeletePolicyEbsApi.send(credential, request);
        System.out.println(response);
    }
}
