# CurrenciesApi

All URIs are relative to *https://service.inaras.be/octopus-rest-api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getCurrencyCodes**](CurrenciesApi.md#getCurrencyCodes) | **GET** /dossiers/{dossierId}/currencies | Get currency codes |


<a id="getCurrencyCodes"></a>
# **getCurrencyCodes**
> List&lt;String&gt; getCurrencyCodes(dossierId, dossierToken)

Get currency codes

Accept dossier id and token and retrieve the currency codes.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 2

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.CurrenciesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        CurrenciesApi apiInstance = new CurrenciesApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        try {
            List<String> result = apiInstance.getCurrencyCodes(dossierId, dossierToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CurrenciesApi#getCurrencyCodes");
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

**List&lt;String&gt;**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **200** | CurrencyCodeKey array returned |  -  |

