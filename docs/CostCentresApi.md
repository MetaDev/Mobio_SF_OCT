# CostCentresApi

All URIs are relative to *https://service.inaras.be/octopus-rest-api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getActiveCostCentres**](CostCentresApi.md#getActiveCostCentres) | **GET** /dossiers/{dossierId}/costcentres/active | Get Active (closed &#x3D; false) Costcentres |
| [**getCostCentres**](CostCentresApi.md#getCostCentres) | **GET** /dossiers/{dossierId}/costcentres | Get Costcentres |
| [**insertUpdateCostCentre**](CostCentresApi.md#insertUpdateCostCentre) | **PUT** /dossiers/{dossierId}/costcentres | Update/Create Costcentre |


<a id="getActiveCostCentres"></a>
# **getActiveCostCentres**
> List&lt;CostCentreServiceData&gt; getActiveCostCentres(dossierId, dossierToken)

Get Active (closed &#x3D; false) Costcentres

Accept dossier token and return active Costcentres.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 2

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.CostCentresApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        CostCentresApi apiInstance = new CostCentresApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        try {
            List<CostCentreServiceData> result = apiInstance.getActiveCostCentres(dossierId, dossierToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CostCentresApi#getActiveCostCentres");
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

[**List&lt;CostCentreServiceData&gt;**](CostCentreServiceData.md)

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
| **404** | No active CostCentres found |  -  |
| **200** | ConstCentre array returned |  -  |

<a id="getCostCentres"></a>
# **getCostCentres**
> List&lt;CostCentreServiceData&gt; getCostCentres(dossierId, dossierToken)

Get Costcentres

Accept dossier token and return Costcentres.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 2

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.CostCentresApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        CostCentresApi apiInstance = new CostCentresApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        try {
            List<CostCentreServiceData> result = apiInstance.getCostCentres(dossierId, dossierToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CostCentresApi#getCostCentres");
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

[**List&lt;CostCentreServiceData&gt;**](CostCentreServiceData.md)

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
| **404** | No CostCentres found |  -  |
| **200** | ConstCentre array returned |  -  |

<a id="insertUpdateCostCentre"></a>
# **insertUpdateCostCentre**
> insertUpdateCostCentre(dossierId, dossierToken, costCentreServiceData)

Update/Create Costcentre

Accept dossiertoken and updated/new costcentre object, return status.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.CostCentresApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        CostCentresApi apiInstance = new CostCentresApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | Dossiertoken
        CostCentreServiceData costCentreServiceData = new CostCentreServiceData(); // CostCentreServiceData | Costcentre Object
        try {
            apiInstance.insertUpdateCostCentre(dossierId, dossierToken, costCentreServiceData);
        } catch (ApiException e) {
            System.err.println("Exception when calling CostCentresApi#insertUpdateCostCentre");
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
| **dossierToken** | **String**| Dossiertoken | |
| **costCentreServiceData** | [**CostCentreServiceData**](CostCentreServiceData.md)| Costcentre Object | |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Costcentre created |  -  |
| **204** | Costcentre updated |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |

