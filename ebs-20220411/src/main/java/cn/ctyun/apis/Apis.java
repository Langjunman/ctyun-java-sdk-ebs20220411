package cn.ctyun.apis;

import cn.ctyun.sdk.CtyunClient;
import cn.ctyun.sdk.Endpoint;

public class Apis {

    public static final String ENDPOINT_NAME = "ebs";

    public final EbsCreateEbsSnapApi ebsCreateEbsSnapApi;
    public final EbsListEbsSnapApi ebsListEbsSnapApi;
    public final EbsQuerySizeEbsSnapApi ebsQuerySizeEbsSnapApi;
    public final EbsRollbackEbsSnapApi ebsRollbackEbsSnapApi;
    public final EbsBatchRollbackEbsSnapApi ebsBatchRollbackEbsSnapApi;
    public final EbsNewFromSnapshotEbsSnapApi ebsNewFromSnapshotEbsSnapApi;
    public final EbsQueryPolicyEbsSnapApi ebsQueryPolicyEbsSnapApi;
    public final EbsCreatePolicyEbsSnapApi ebsCreatePolicyEbsSnapApi;
    public final EbsModifyPolicyEbsSnapApi ebsModifyPolicyEbsSnapApi;
    public final EbsApplyPolicyEbsSnapApi ebsApplyPolicyEbsSnapApi;
    public final EbsCancelPolicyEbsSnapApi ebsCancelPolicyEbsSnapApi;
    public final EbsModifyPolicyStatusEbsSnapApi ebsModifyPolicyStatusEbsSnapApi;
    public final EbsDeleteEbsSnapApi ebsDeleteEbsSnapApi;
    public final EbsDeletePolicyEbsSnapApi ebsDeletePolicyEbsSnapApi;
    public final EbsAttachEbsApi ebsAttachEbsApi;
    public final EbsDetachEbsApi ebsDetachEbsApi;
    public final EbsRenewEbsApi ebsRenewEbsApi;
    public final EbsRefundEbsApi ebsRefundEbsApi;
    public final EbsNewEbsApi ebsNewEbsApi;
    public final EbsUpdateEbsNameApi ebsUpdateEbsNameApi;
    public final EbsQueryEbsListApi ebsQueryEbsListApi;
    public final EbsQueryEbsByIDApi ebsQueryEbsByIDApi;
    public final EbsQueryEbsByNameApi ebsQueryEbsByNameApi;
    public final EbsCreateOrderEbsSnapApi ebsCreateOrderEbsSnapApi;
    public final EbsSetDeletePolicyEbsApi ebsSetDeletePolicyEbsApi;
    public final EbsUpdateIopsEbsApi ebsUpdateIopsEbsApi;
    public final EbsResizeEbsApi ebsResizeEbsApi;
    public final EbsCreateImageEbsApi ebsCreateImageEbsApi;

    public Apis(String endpointUrl, CtyunClient ctyunClient) {
        ctyunClient.registerEndpoint(new Endpoint(ENDPOINT_NAME, endpointUrl));
        this.ebsCreateEbsSnapApi = new EbsCreateEbsSnapApi(ctyunClient);
        this.ebsListEbsSnapApi = new EbsListEbsSnapApi(ctyunClient);
        this.ebsQuerySizeEbsSnapApi = new EbsQuerySizeEbsSnapApi(ctyunClient);
        this.ebsRollbackEbsSnapApi = new EbsRollbackEbsSnapApi(ctyunClient);
        this.ebsBatchRollbackEbsSnapApi = new EbsBatchRollbackEbsSnapApi(ctyunClient);
        this.ebsNewFromSnapshotEbsSnapApi = new EbsNewFromSnapshotEbsSnapApi(ctyunClient);
        this.ebsQueryPolicyEbsSnapApi = new EbsQueryPolicyEbsSnapApi(ctyunClient);
        this.ebsCreatePolicyEbsSnapApi = new EbsCreatePolicyEbsSnapApi(ctyunClient);
        this.ebsModifyPolicyEbsSnapApi = new EbsModifyPolicyEbsSnapApi(ctyunClient);
        this.ebsApplyPolicyEbsSnapApi = new EbsApplyPolicyEbsSnapApi(ctyunClient);
        this.ebsCancelPolicyEbsSnapApi = new EbsCancelPolicyEbsSnapApi(ctyunClient);
        this.ebsModifyPolicyStatusEbsSnapApi = new EbsModifyPolicyStatusEbsSnapApi(ctyunClient);
        this.ebsDeleteEbsSnapApi = new EbsDeleteEbsSnapApi(ctyunClient);
        this.ebsDeletePolicyEbsSnapApi = new EbsDeletePolicyEbsSnapApi(ctyunClient);
        this.ebsAttachEbsApi = new EbsAttachEbsApi(ctyunClient);
        this.ebsDetachEbsApi = new EbsDetachEbsApi(ctyunClient);
        this.ebsRenewEbsApi = new EbsRenewEbsApi(ctyunClient);
        this.ebsRefundEbsApi = new EbsRefundEbsApi(ctyunClient);
        this.ebsNewEbsApi = new EbsNewEbsApi(ctyunClient);
        this.ebsUpdateEbsNameApi = new EbsUpdateEbsNameApi(ctyunClient);
        this.ebsQueryEbsListApi = new EbsQueryEbsListApi(ctyunClient);
        this.ebsQueryEbsByIDApi = new EbsQueryEbsByIDApi(ctyunClient);
        this.ebsQueryEbsByNameApi = new EbsQueryEbsByNameApi(ctyunClient);
        this.ebsCreateOrderEbsSnapApi = new EbsCreateOrderEbsSnapApi(ctyunClient);
        this.ebsSetDeletePolicyEbsApi = new EbsSetDeletePolicyEbsApi(ctyunClient);
        this.ebsUpdateIopsEbsApi = new EbsUpdateIopsEbsApi(ctyunClient);
        this.ebsResizeEbsApi = new EbsResizeEbsApi(ctyunClient);
        this.ebsCreateImageEbsApi = new EbsCreateImageEbsApi(ctyunClient);
    }
}
