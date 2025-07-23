# DossiersApi

All URIs are relative to *https://service.inaras.be/octopus-rest-api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**connectDossier**](DossiersApi.md#connectDossier) | **POST** /dossiers | Get Dossiertoken |
| [**getDossiers**](DossiersApi.md#getDossiers) | **GET** /dossiers | Get Dossiers |


<a id="connectDossier"></a>
# **connectDossier**
> DossierTokenResult connectDossier(dossierId, token, localeId)

Get Dossiertoken

Accept authentication token and return Dossiertoken.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 150

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.DossiersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        DossiersApi apiInstance = new DossiersApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID of the dossier you want to connect with
        String token = "token_example"; // String | Authentication token
        Integer localeId = 56; // Integer | Locale to be included in the DossierToken.Possible values are:<ul><li>0: keep default locale of the dossier</li><li>1: Nederlands (Dutch)</li><li>2: Frans (French)</li><li>3: Engels (English)</li><li>4: Duits (German)</li></ul>
        try {
            DossierTokenResult result = apiInstance.connectDossier(dossierId, token, localeId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DossiersApi#connectDossier");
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
| **dossierId** | **Integer**| Dossier ID of the dossier you want to connect with | |
| **token** | **String**| Authentication token | |
| **localeId** | **Integer**| Locale to be included in the DossierToken.Possible values are:&lt;ul&gt;&lt;li&gt;0: keep default locale of the dossier&lt;/li&gt;&lt;li&gt;1: Nederlands (Dutch)&lt;/li&gt;&lt;li&gt;2: Frans (French)&lt;/li&gt;&lt;li&gt;3: Engels (English)&lt;/li&gt;&lt;li&gt;4: Duits (German)&lt;/li&gt;&lt;/ul&gt; | [optional] |

### Return type

[**DossierTokenResult**](DossierTokenResult.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Dossiertoken returned |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **403** | Unauthorized or disabled dossier |  -  |

<a id="getDossiers"></a>
# **getDossiers**
> List&lt;DossierServiceData&gt; getDossiers(token)

Get Dossiers

Accept authentication token and return Dossiers list.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 150

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.DossiersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        DossiersApi apiInstance = new DossiersApi(defaultClient);
        String token = "token_example"; // String |  Authentication Token
        try {
            List<DossierServiceData> result = apiInstance.getDossiers(token);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DossiersApi#getDossiers");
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
| **token** | **String**|  Authentication Token | |

### Return type

[**List&lt;DossierServiceData&gt;**](DossierServiceData.md)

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
| **200** | Dossier array returned |  -  |

