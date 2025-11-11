package cn.ctyun.apis;

import cn.ctyun.sdk.*;
import cn.ctyun.sdk.Credential;
import cn.ctyun.sdk.CtyunClient;
import cn.ctyun.sdk.CtyunRequestException;

import org.junit.jupiter.api.Test;

class EbsRollbackEbsSnapApiTest {
    @Test
    void send() throws CtyunRequestException {
        CtyunClient ctyunClient = CtyunClient.defaultClient();
        Credential credential = new Credential("<YOUR_AK>", "<YOUR_SK>");
        // Credential credential = Credential.credentialFromEnv();
        Apis apis = new Apis("<YOUR_ENDPOINT>", ctyunClient);

        EbsRollbackEbsSnapApi.RollbackEbsSnapRequest request =
                new EbsRollbackEbsSnapApi.RollbackEbsSnapRequest();
        request.setSnapshotID("3f868846-f47f-4619-a5b4-a02e9714f744");
        request.setDiskID("9fabb6c2-2f75-4685-8fbe-4430dadf5175");
        request.setRegionID("81f7728662dd11ec810800155d307d5b");
        request.setAzName("az1");

        EbsRollbackEbsSnapApi.RollbackEbsSnapResponse response =
                apis.ebsRollbackEbsSnapApi.send(credential, request);
        System.out.println(response);
    }
}
