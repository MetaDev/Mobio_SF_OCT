# AuthenticationApi

All URIs are relative to *https://service.inaras.be/octopus-rest-api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**authenticateUser**](AuthenticationApi.md#authenticateUser) | **POST** /authentication | Authenticate |


<a id="authenticateUser"></a>
# **authenticateUser**
> AuthenticationToken authenticateUser(softwareHouseUuid, credentials)

Authenticate

Authenticate user and return token (valid for 10 minutes)

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.AuthenticationApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        AuthenticationApi apiInstance = new AuthenticationApi(defaultClient);
        String softwareHouseUuid = "softwareHouseUuid_example"; // String | The Software House ID (provided by Octopus)
        Credentials credentials = new Credentials(); // Credentials | The user name and password for login
        try {
            AuthenticationToken result = apiInstance.authenticateUser(softwareHouseUuid, credentials);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AuthenticationApi#authenticateUser");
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
| **softwareHouseUuid** | **String**| The Software House ID (provided by Octopus) | |
| **credentials** | [**Credentials**](Credentials.md)| The user name and password for login | |

### Return type

[**AuthenticationToken**](AuthenticationToken.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **401** | Invalid credentials or softwarehouse Uuid provided |  -  |
| **200** | Authentication Token Generated |  -  |

