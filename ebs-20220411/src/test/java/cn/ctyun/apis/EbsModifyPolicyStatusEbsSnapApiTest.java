package cn.ctyun.apis;

import cn.ctyun.sdk.*;
import cn.ctyun.sdk.Credential;
import cn.ctyun.sdk.CtyunClient;
import cn.ctyun.sdk.CtyunRequestException;

import org.junit.jupiter.api.Test;

class EbsModifyPolicyStatusEbsSnapApiTest {
    @Test
    void send() throws CtyunRequestException {
        CtyunClient ctyunClient = CtyunClient.defaultClient();
        Credential credential = new Credential("<YOUR_AK>", "<YOUR_SK>");
        // Credential credential = Credential.credentialFromEnv();
        Apis apis = new Apis("<YOUR_ENDPOINT>", ctyunClient);

        EbsModifyPolicyStatusEbsSnapApi.ModifyPolicyStatusEbsSnapRequest request =
                new EbsModifyPolicyStatusEbsSnapApi.ModifyPolicyStatusEbsSnapRequest();
        request.setRegionID("41f64827f25f468595ffa3a5deb5d15d");
        request.setSnapshotPolicyID("0ae97ef5-6ee2-44af-9d05-1a509b0a1be6");
        request.setTargetStatus("activated");

        EbsModifyPolicyStatusEbsSnapApi.ModifyPolicyStatusEbsSnapResponse response =
                apis.ebsModifyPolicyStatusEbsSnapApi.send(credential, request);
        System.out.println(response);
    }
}
