# ProductgroupsApi

All URIs are relative to *https://service.inaras.be/octopus-rest-api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getProductgroups**](ProductgroupsApi.md#getProductgroups) | **GET** /dossiers/{dossierId}/productgroups | Get Productgroups |


<a id="getProductgroups"></a>
# **getProductgroups**
> List&lt;ProductGroupServiceData&gt; getProductgroups(dossierId, dossierToken)

Get Productgroups

Accept dossier token and return Productgroups.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 2

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.ProductgroupsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        ProductgroupsApi apiInstance = new ProductgroupsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        try {
            List<ProductGroupServiceData> result = apiInstance.getProductgroups(dossierId, dossierToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ProductgroupsApi#getProductgroups");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **dossierId** | **Integer**| Dossier ID | |
| **dossierToken** | **String**| dossierToken | |

### Return type

[**List&lt;ProductGroupServiceData&gt;**](ProductGroupServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **404** | No Productgroups found |  -  |
| **200** | Productgroup array returned |  -  |

