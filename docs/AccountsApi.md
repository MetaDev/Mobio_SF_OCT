# AccountsApi

All URIs are relative to *https://service.inaras.be/octopus-rest-api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getAccounts**](AccountsApi.md#getAccounts) | **GET** /dossiers/{dossierId}/accounts | Get Accounts |
| [**getModifiedAccountAmounts**](AccountsApi.md#getModifiedAccountAmounts) | **GET** /dossiers/{dossierId}/accounts/amounts/modified | Get Modified Account Amounts |
| [**getModifiedAccounts**](AccountsApi.md#getModifiedAccounts) | **GET** /dossiers/{dossierId}/accounts/modified | Get Modified Accounts |
| [**insertUpdateAccount**](AccountsApi.md#insertUpdateAccount) | **PUT** /dossiers/{dossierId}/accounts | Modify or Create Account |


<a id="getAccounts"></a>
# **getAccounts**
> List&lt;AccountServiceData&gt; getAccounts(dossierId, bookyearId, dossierToken)

Get Accounts

Accept dossier token and bookyear Id and return Accounts.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 2

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.AccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        AccountsApi apiInstance = new AccountsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        Integer bookyearId = 56; // Integer | Bookyear ID
        String dossierToken = "dossierToken_example"; // String | Dossier Token
        try {
            List<AccountServiceData> result = apiInstance.getAccounts(dossierId, bookyearId, dossierToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AccountsApi#getAccounts");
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
| **dossierToken** | **String**| Dossier Token | |

### Return type

[**List&lt;AccountServiceData&gt;**](AccountServiceData.md)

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
| **404** | No accounts found |  -  |
| **200** | Account array returned |  -  |

<a id="getModifiedAccountAmounts"></a>
# **getModifiedAccountAmounts**
> SyncAccountAmounts getModifiedAccountAmounts(dossierId, dossierToken, modifiedTimeStamp)

Get Modified Account Amounts

Accept dossier token, modified timestamp, and return modified/deleted Account Amounts.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 48

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.AccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        AccountsApi apiInstance = new AccountsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | Dossier Token
        String modifiedTimeStamp = "2020-02-08 14:55:00.000"; // String | Modified Timestamp
        try {
            SyncAccountAmounts result = apiInstance.getModifiedAccountAmounts(dossierId, dossierToken, modifiedTimeStamp);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AccountsApi#getModifiedAccountAmounts");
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
| **dossierToken** | **String**| Dossier Token | |
| **modifiedTimeStamp** | **String**| Modified Timestamp | [optional] |

### Return type

[**SyncAccountAmounts**](SyncAccountAmounts.md)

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
| **404** | No modified account amounts found |  -  |
| **200** | Modified/deleted Account Amount arrays returned |  -  |

<a id="getModifiedAccounts"></a>
# **getModifiedAccounts**
> SyncAccounts getModifiedAccounts(dossierId, modifiedTimeStamp, dossierToken)

Get Modified Accounts

Accept dossier token, modified timestamp, and return modified/deleted Accounts.  &lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 48

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.AccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        AccountsApi apiInstance = new AccountsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String modifiedTimeStamp = "2020-02-08 14:55:00.000"; // String | Modified Timestamp
        String dossierToken = "dossierToken_example"; // String | Dossier Token
        try {
            SyncAccounts result = apiInstance.getModifiedAccounts(dossierId, modifiedTimeStamp, dossierToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AccountsApi#getModifiedAccounts");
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
| **modifiedTimeStamp** | **String**| Modified Timestamp | |
| **dossierToken** | **String**| Dossier Token | |

### Return type

[**SyncAccounts**](SyncAccounts.md)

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
| **404** | No modified accounts found |  -  |
| **200** | Modified/deleted Account arrays returned |  -  |

<a id="insertUpdateAccount"></a>
# **insertUpdateAccount**
> insertUpdateAccount(dossierId, dossierToken, accountServiceData)

Modify or Create Account

Accept dossier token and modified or new account.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.AccountsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        AccountsApi apiInstance = new AccountsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | Dossier Token
        AccountServiceData accountServiceData = new AccountServiceData(); // AccountServiceData | Account
        try {
            apiInstance.insertUpdateAccount(dossierId, dossierToken, accountServiceData);
        } catch (ApiException e) {
            System.err.println("Exception when calling AccountsApi#insertUpdateAccount");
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
| **dossierToken** | **String**| Dossier Token | |
| **accountServiceData** | [**AccountServiceData**](AccountServiceData.md)| Account | |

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
| **201** | Account created |  -  |
| **204** | Account updated |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |

