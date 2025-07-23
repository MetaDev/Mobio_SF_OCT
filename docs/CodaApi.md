# CodaApi

All URIs are relative to *https://service.inaras.be/octopus-rest-api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**importCoda**](CodaApi.md#importCoda) | **POST** /dossiers/{dossierId}/coda | Import coda |


<a id="importCoda"></a>
# **importCoda**
> CodaImportReportServiceData importCoda(dossierId, dossierToken, body, publishPdfInDms)

Import coda

Accept dossiertoken and coda data and import coda.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.CodaApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        CodaApi apiInstance = new CodaApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        String body = "body_example"; // String | Coda data
        Boolean publishPdfInDms = true; // Boolean | Indicates if a pdf file should be stored in Dms.
        try {
            CodaImportReportServiceData result = apiInstance.importCoda(dossierId, dossierToken, body, publishPdfInDms);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CodaApi#importCoda");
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
| **body** | **String**| Coda data | |
| **publishPdfInDms** | **Boolean**| Indicates if a pdf file should be stored in Dms. | [optional] |

### Return type

[**CodaImportReportServiceData**](CodaImportReportServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **200** | Coda Import Report Service Data returned |  -  |

