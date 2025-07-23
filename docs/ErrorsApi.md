# ErrorsApi

All URIs are relative to *https://service.inaras.be/octopus-rest-api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**generateSampleError**](ErrorsApi.md#generateSampleError) | **GET** /error | Generate error |


<a id="generateSampleError"></a>
# **generateSampleError**
> generateSampleError(errorCode, localeId)

Generate error

Generate error and return sample ErrorResult object.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 100

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.ErrorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        ErrorsApi apiInstance = new ErrorsApi(defaultClient);
        Integer errorCode = 56; // Integer | Error code to generate
        Integer localeId = 56; // Integer | Locale of the error message
        try {
            apiInstance.generateSampleError(errorCode, localeId);
        } catch (ApiException e) {
            System.err.println("Exception when calling ErrorsApi#generateSampleError");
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
| **errorCode** | **Integer**| Error code to generate | |
| **localeId** | **Integer**| Locale of the error message | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **400** | Invalid or missing parameters passed |  -  |

