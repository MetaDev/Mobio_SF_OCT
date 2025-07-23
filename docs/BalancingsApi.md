# BalancingsApi

All URIs are relative to *https://service.inaras.be/octopus-rest-api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**deleteBalancing**](BalancingsApi.md#deleteBalancing) | **DELETE** /dossiers/{dossierId}/balancings/delete | Delete balancing |
| [**deleteBalancingByBookingline**](BalancingsApi.md#deleteBalancingByBookingline) | **DELETE** /dossiers/{dossierId}/balancings/bookingline/delete | Delete all balancing data for a specific booking line |
| [**deleteBalancingByDocument**](BalancingsApi.md#deleteBalancingByDocument) | **DELETE** /dossiers/{dossierId}/balancings/document/delete | Delete all balancing data for a document |
| [**getModifiedBalancingRelations**](BalancingsApi.md#getModifiedBalancingRelations) | **GET** /dossiers/{dossierId}/balancings/modified | Get modified balancings  |
| [**insertBalancing**](BalancingsApi.md#insertBalancing) | **POST** /dossiers/{dossierId}/balancings | Insert balancing |


<a id="deleteBalancing"></a>
# **deleteBalancing**
> deleteBalancing(dossierId, dossierToken, deleteBalancingItemRequest)

Delete balancing

Accept dossier token and balancing key, and delete balancing.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BalancingsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BalancingsApi apiInstance = new BalancingsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        DeleteBalancingItemRequest deleteBalancingItemRequest = new DeleteBalancingItemRequest(); // DeleteBalancingItemRequest | Balancing item debet and credit identification
        try {
            apiInstance.deleteBalancing(dossierId, dossierToken, deleteBalancingItemRequest);
        } catch (ApiException e) {
            System.err.println("Exception when calling BalancingsApi#deleteBalancing");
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
| **deleteBalancingItemRequest** | [**DeleteBalancingItemRequest**](DeleteBalancingItemRequest.md)| Balancing item debet and credit identification | |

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
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **204** | Balancing deleted |  -  |

<a id="deleteBalancingByBookingline"></a>
# **deleteBalancingByBookingline**
> deleteBalancingByBookingline(dossierId, dossierToken, balancingKeyServiceData)

Delete all balancing data for a specific booking line

Accept dossier token and Balancing Key Service Data, and delete balancing data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BalancingsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BalancingsApi apiInstance = new BalancingsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        BalancingKeyServiceData balancingKeyServiceData = new BalancingKeyServiceData(); // BalancingKeyServiceData | Balancing key identification
        try {
            apiInstance.deleteBalancingByBookingline(dossierId, dossierToken, balancingKeyServiceData);
        } catch (ApiException e) {
            System.err.println("Exception when calling BalancingsApi#deleteBalancingByBookingline");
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
| **balancingKeyServiceData** | [**BalancingKeyServiceData**](BalancingKeyServiceData.md)| Balancing key identification | |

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
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **204** | Balancing data deleted |  -  |

<a id="deleteBalancingByDocument"></a>
# **deleteBalancingByDocument**
> deleteBalancingByDocument(dossierId, dossierToken, documentKeyServiceData)

Delete all balancing data for a document

Accept dossier token and document key, and delete balancing data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BalancingsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BalancingsApi apiInstance = new BalancingsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        DocumentKeyServiceData documentKeyServiceData = new DocumentKeyServiceData(); // DocumentKeyServiceData | Balancing data document identification
        try {
            apiInstance.deleteBalancingByDocument(dossierId, dossierToken, documentKeyServiceData);
        } catch (ApiException e) {
            System.err.println("Exception when calling BalancingsApi#deleteBalancingByDocument");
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
| **documentKeyServiceData** | [**DocumentKeyServiceData**](DocumentKeyServiceData.md)| Balancing data document identification | |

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
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **204** | Balancing data deleted |  -  |

<a id="getModifiedBalancingRelations"></a>
# **getModifiedBalancingRelations**
> SyncBalancings getModifiedBalancingRelations(dossierId, dossierToken, modifiedTimeStamp)

Get modified balancings 

Accept dossier token and modifiedTimeStamp and return modified and deleted balancings.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 48

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BalancingsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BalancingsApi apiInstance = new BalancingsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        String modifiedTimeStamp = "2020-02-08 14:55:00.000"; // String | Modified Timestamp
        try {
            SyncBalancings result = apiInstance.getModifiedBalancingRelations(dossierId, dossierToken, modifiedTimeStamp);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BalancingsApi#getModifiedBalancingRelations");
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
| **modifiedTimeStamp** | **String**| Modified Timestamp | |

### Return type

[**SyncBalancings**](SyncBalancings.md)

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
| **404** | No modified balancings found |  -  |
| **200** | Modified balancings returned |  -  |

<a id="insertBalancing"></a>
# **insertBalancing**
> insertBalancing(dossierId, dossierToken, balancingServiceData)

Insert balancing

Accept dossier token and balancing data, and insert balancing.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BalancingsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BalancingsApi apiInstance = new BalancingsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        BalancingServiceData balancingServiceData = new BalancingServiceData(); // BalancingServiceData | Balancing data object
        try {
            apiInstance.insertBalancing(dossierId, dossierToken, balancingServiceData);
        } catch (ApiException e) {
            System.err.println("Exception when calling BalancingsApi#insertBalancing");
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
| **balancingServiceData** | [**BalancingServiceData**](BalancingServiceData.md)| Balancing data object | |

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
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **201** | Balancing inserted |  -  |

