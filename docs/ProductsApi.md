# ProductsApi

All URIs are relative to *https://service.inaras.be/octopus-rest-api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getProducts**](ProductsApi.md#getProducts) | **GET** /dossiers/{dossierId}/products | Get Products |
| [**insertUpdateProduct**](ProductsApi.md#insertUpdateProduct) | **PUT** /dossiers/{dossierId}/products | Modify or create Product |


<a id="getProducts"></a>
# **getProducts**
> List&lt;ProductServiceData&gt; getProducts(dossierId, dossierToken)

Get Products

Accept dossier token and return Products.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 2

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.ProductsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        ProductsApi apiInstance = new ProductsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        try {
            List<ProductServiceData> result = apiInstance.getProducts(dossierId, dossierToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ProductsApi#getProducts");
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

[**List&lt;ProductServiceData&gt;**](ProductServiceData.md)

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
| **404** | No Products found |  -  |
| **200** | Products array returned |  -  |

<a id="insertUpdateProduct"></a>
# **insertUpdateProduct**
> insertUpdateProduct(dossierId, dossierToken, productServiceData)

Modify or create Product

Accept dossiertoken and product object, return status Since Octopus is leading for the product key, ProductKey can be omitted when creating a new product.  If ProductKey or ExternProductNr is present, the product will be searched first, and if found the new product will be merged into the existing one.  If the product was not found a new one will be created with a new key.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 100

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.ProductsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        ProductsApi apiInstance = new ProductsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        ProductServiceData productServiceData = new ProductServiceData(); // ProductServiceData | productObject
        try {
            apiInstance.insertUpdateProduct(dossierId, dossierToken, productServiceData);
        } catch (ApiException e) {
            System.err.println("Exception when calling ProductsApi#insertUpdateProduct");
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
| **productServiceData** | [**ProductServiceData**](ProductServiceData.md)| productObject | |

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
| **201** | Product created |  -  |
| **204** | Product updated |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |

