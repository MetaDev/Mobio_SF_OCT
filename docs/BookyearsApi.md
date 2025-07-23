# BookyearsApi

All URIs are relative to *https://service.inaras.be/octopus-rest-api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**bookBookyear**](BookyearsApi.md#bookBookyear) | **POST** /dossiers/{dossierId}/bookyears/book | Book bookyear to the next bookyear |
| [**closeBookyear**](BookyearsApi.md#closeBookyear) | **POST** /dossiers/{dossierId}/bookyears/{bookyearId}/close | Close bookyear (and book it to the next one) |
| [**getBookyear**](BookyearsApi.md#getBookyear) | **GET** /dossiers/{dossierId}/bookyears/{bookyearId} | Get bookyear |
| [**getBookyears**](BookyearsApi.md#getBookyears) | **GET** /dossiers/{dossierId}/bookyears | Get Bookyears |
| [**insertBookyear**](BookyearsApi.md#insertBookyear) | **POST** /dossiers/{dossierId}/bookyears | Create bookyear |
| [**updateBookyear**](BookyearsApi.md#updateBookyear) | **PUT** /dossiers/{dossierId}/bookyears | Update bookyear |


<a id="bookBookyear"></a>
# **bookBookyear**
> BookyearDetailServiceData bookBookyear(dossierId, dossierToken, bookBookyearRequest)

Book bookyear to the next bookyear

Accept dossiertoken and book bookyear request.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BookyearsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BookyearsApi apiInstance = new BookyearsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | Dossiertoken
        BookBookyearRequest bookBookyearRequest = new BookBookyearRequest(); // BookBookyearRequest | Book bookyear request
        try {
            BookyearDetailServiceData result = apiInstance.bookBookyear(dossierId, dossierToken, bookBookyearRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BookyearsApi#bookBookyear");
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
| **bookBookyearRequest** | [**BookBookyearRequest**](BookBookyearRequest.md)| Book bookyear request | |

### Return type

[**BookyearDetailServiceData**](BookyearDetailServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | Bookyear booked to the next one |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |

<a id="closeBookyear"></a>
# **closeBookyear**
> BookyearDetailServiceData closeBookyear(dossierId, dossierToken, bookyearId, copyAllAccountDescriptions)

Close bookyear (and book it to the next one)

Accept dossiertoken and book bookyear request.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BookyearsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BookyearsApi apiInstance = new BookyearsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | Dossiertoken
        Integer bookyearId = 56; // Integer | Bookyear id
        Boolean copyAllAccountDescriptions = true; // Boolean | Copy all account descriptions
        try {
            BookyearDetailServiceData result = apiInstance.closeBookyear(dossierId, dossierToken, bookyearId, copyAllAccountDescriptions);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BookyearsApi#closeBookyear");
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
| **bookyearId** | **Integer**| Bookyear id | |
| **copyAllAccountDescriptions** | **Boolean**| Copy all account descriptions | |

### Return type

[**BookyearDetailServiceData**](BookyearDetailServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | Bookyear closed and booked to the next one |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |

<a id="getBookyear"></a>
# **getBookyear**
> BookyearDetailServiceData getBookyear(dossierId, bookyearId, dossierToken)

Get bookyear

Accept Dossier Id, dossiertoken, Bookyear Id, and return bookyear data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BookyearsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BookyearsApi apiInstance = new BookyearsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        Integer bookyearId = 56; // Integer | Bookyear ID
        String dossierToken = "dossierToken_example"; // String | Dossiertoken
        try {
            BookyearDetailServiceData result = apiInstance.getBookyear(dossierId, bookyearId, dossierToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BookyearsApi#getBookyear");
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
| **bookyearId** | **Integer**| Bookyear ID | |
| **dossierToken** | **String**| Dossiertoken | |

### Return type

[**BookyearDetailServiceData**](BookyearDetailServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Bookyear data returned |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **404** | Bookyear not found |  -  |

<a id="getBookyears"></a>
# **getBookyears**
> List&lt;BookyearServiceData&gt; getBookyears(dossierId, dossierToken)

Get Bookyears

Accept dossier token and return Bookyears.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BookyearsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BookyearsApi apiInstance = new BookyearsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        try {
            List<BookyearServiceData> result = apiInstance.getBookyears(dossierId, dossierToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BookyearsApi#getBookyears");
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

[**List&lt;BookyearServiceData&gt;**](BookyearServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **404** | No Bookyears found |  -  |
| **200** | Bookyear array returned |  -  |

<a id="insertBookyear"></a>
# **insertBookyear**
> BookyearDetailServiceData insertBookyear(dossierId, dossierToken, bookyearInsertRequest)

Create bookyear

Accept dossiertoken and insert bookyear request, return bookyear data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BookyearsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BookyearsApi apiInstance = new BookyearsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | Dossiertoken
        BookyearInsertRequest bookyearInsertRequest = new BookyearInsertRequest(); // BookyearInsertRequest | Bookyear insert request
        try {
            BookyearDetailServiceData result = apiInstance.insertBookyear(dossierId, dossierToken, bookyearInsertRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BookyearsApi#insertBookyear");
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
| **bookyearInsertRequest** | [**BookyearInsertRequest**](BookyearInsertRequest.md)| Bookyear insert request | |

### Return type

[**BookyearDetailServiceData**](BookyearDetailServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Bookyear created |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |

<a id="updateBookyear"></a>
# **updateBookyear**
> BookyearDetailServiceData updateBookyear(dossierId, dossierToken, bookyearUpdateRequest)

Update bookyear

Accept dossiertoken and update bookyear request, return bookyear data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BookyearsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BookyearsApi apiInstance = new BookyearsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | Dossiertoken
        BookyearUpdateRequest bookyearUpdateRequest = new BookyearUpdateRequest(); // BookyearUpdateRequest | Bookyear update request
        try {
            BookyearDetailServiceData result = apiInstance.updateBookyear(dossierId, dossierToken, bookyearUpdateRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BookyearsApi#updateBookyear");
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
| **bookyearUpdateRequest** | [**BookyearUpdateRequest**](BookyearUpdateRequest.md)| Bookyear update request | |

### Return type

[**BookyearDetailServiceData**](BookyearDetailServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Bookyear updated |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **404** | Bookyear not found |  -  |

