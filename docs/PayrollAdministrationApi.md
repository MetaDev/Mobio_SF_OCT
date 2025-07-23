# PayrollAdministrationApi

All URIs are relative to *https://service.inaras.be/octopus-rest-api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**importSoda**](PayrollAdministrationApi.md#importSoda) | **POST** /dossiers/{dossierId}/payroll | Import SODA file |


<a id="importSoda"></a>
# **importSoda**
> importSoda(dossierId, dossierToken, body)

Import SODA file

Accept dossier token and soda file stream to be processed.  This method uses the settings created when parsing a soda file manually in the desktop application.  These settings must exist for this method to execute properly.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.PayrollAdministrationApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        PayrollAdministrationApi apiInstance = new PayrollAdministrationApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        File body = new File("/path/to/file"); // File | desc
        try {
            apiInstance.importSoda(dossierId, dossierToken, body);
        } catch (ApiException e) {
            System.err.println("Exception when calling PayrollAdministrationApi#importSoda");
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
| **body** | **File**| desc | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/octet-stream
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **204** | Soda information imported |  -  |

