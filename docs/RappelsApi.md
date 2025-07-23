# RappelsApi

All URIs are relative to *https://service.inaras.be/octopus-rest-api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**exportRappel**](RappelsApi.md#exportRappel) | **GET** /dossiers/{dossierId}/rappels/export | Export Rappel |
| [**getRappelInformation**](RappelsApi.md#getRappelInformation) | **GET** /dossiers/{dossierId}/rappels | Get Rappel information |


<a id="exportRappel"></a>
# **exportRappel**
> ExportedRappelResult exportRappel(dossierId, dossierToken, relationId, rappelId)

Export Rappel

Accept dossier token and export Rappel.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.RappelsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        RappelsApi apiInstance = new RappelsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        Integer relationId = 56; // Integer | Relation ID
        Integer rappelId = 56; // Integer | Rappel ID
        try {
            ExportedRappelResult result = apiInstance.exportRappel(dossierId, dossierToken, relationId, rappelId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling RappelsApi#exportRappel");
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
| **relationId** | **Integer**| Relation ID | |
| **rappelId** | **Integer**| Rappel ID | |

### Return type

[**ExportedRappelResult**](ExportedRappelResult.md)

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
| **404** | Document not found |  -  |
| **200** | ExportedRappelResult object returned |  -  |

<a id="getRappelInformation"></a>
# **getRappelInformation**
> List&lt;RappelServiceData&gt; getRappelInformation(dossierId, dossierToken, expirationDate)

Get Rappel information

Accept dossier token and return Rappel information.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.RappelsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        RappelsApi apiInstance = new RappelsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        String expirationDate = "2020-02-08"; // String | Expiration Date
        try {
            List<RappelServiceData> result = apiInstance.getRappelInformation(dossierId, dossierToken, expirationDate);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling RappelsApi#getRappelInformation");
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
| **expirationDate** | **String**| Expiration Date | |

### Return type

[**List&lt;RappelServiceData&gt;**](RappelServiceData.md)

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
| **404** | Rappel information not found |  -  |
| **200** | Rappel Information returned |  -  |

