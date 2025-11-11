package cn.ctyun.apis;

import cn.ctyun.sdk.*;
import cn.ctyun.sdk.Credential;
import cn.ctyun.sdk.CtyunClient;
import cn.ctyun.sdk.CtyunRequestException;

import org.junit.jupiter.api.Test;

class EbsUpdateEbsNameApiTest {
    @Test
    void send() throws CtyunRequestException {
        CtyunClient ctyunClient = CtyunClient.defaultClient();
        Credential credential = new Credential("<YOUR_AK>", "<YOUR_SK>");
        // Credential credential = Credential.credentialFromEnv();
        Apis apis = new Apis("<YOUR_ENDPOINT>", ctyunClient);

        EbsUpdateEbsNameApi.UpdateEbsNameRequest request =
                new EbsUpdateEbsNameApi.UpdateEbsNameRequest();
        request.setDiskName("ebs-newspec-test0211v7-change");
        request.setDiskID("0ae97ef5-6ee2-44af-9d05-1a509b0a1be6");
        request.setRegionID("81f7728662dd11ec810800155d307d5b");

        EbsUpdateEbsNameApi.UpdateEbsNameResponse response =
                apis.ebsUpdateEbsNameApi.send(credential, request);
        System.out.println(response);
    }
}
