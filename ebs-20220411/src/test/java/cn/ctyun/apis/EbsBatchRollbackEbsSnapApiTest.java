package cn.ctyun.apis;

import cn.ctyun.sdk.*;
import cn.ctyun.sdk.Credential;
import cn.ctyun.sdk.CtyunClient;
import cn.ctyun.sdk.CtyunRequestException;

import org.junit.jupiter.api.Test;

class EbsBatchRollbackEbsSnapApiTest {
    @Test
    void send() throws CtyunRequestException {
        CtyunClient ctyunClient = CtyunClient.defaultClient();
        Credential credential = new Credential("<YOUR_AK>", "<YOUR_SK>");
        // Credential credential = Credential.credentialFromEnv();
        Apis apis = new Apis("<YOUR_ENDPOINT>", ctyunClient);

        EbsBatchRollbackEbsSnapApi.BatchRollbackEbsSnapRequest request =
                new EbsBatchRollbackEbsSnapApi.BatchRollbackEbsSnapRequest();
        request.setSnapshotList(
                "3f868846-f47f-4619-a5b4-a02e9714f744,0fdd318a-89fd-4491-a3f4-6d504bce3c45");
        request.setRegionID("81f7728662dd11ec810800155d307d5b");
        request.setAzName("az2");

        EbsBatchRollbackEbsSnapApi.BatchRollbackEbsSnapResponse response =
                apis.ebsBatchRollbackEbsSnapApi.send(credential, request);
        System.out.println(response);
    }
}
