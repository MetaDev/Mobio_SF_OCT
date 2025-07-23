# ReportsApi

All URIs are relative to *https://service.inaras.be/octopus-rest-api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getReportHistoryAccount**](ReportsApi.md#getReportHistoryAccount) | **POST** /dossiers/{dossierId}/reports/accounts/history | Get history account report |
| [**getReportHistoryClient**](ReportsApi.md#getReportHistoryClient) | **POST** /dossiers/{dossierId}/reports/clients/history | Get history client report |
| [**getReportHistoryCostCentre**](ReportsApi.md#getReportHistoryCostCentre) | **POST** /dossiers/{dossierId}/reports/costcentres/history | Get history costcentre report |
| [**getReportHistorySupplier**](ReportsApi.md#getReportHistorySupplier) | **POST** /dossiers/{dossierId}/reports/suppliers/history | Get history supplier report |
| [**getReportOpenAccount**](ReportsApi.md#getReportOpenAccount) | **POST** /dossiers/{dossierId}/reports/accounts/open | Get open account report |
| [**getReportOpenClient**](ReportsApi.md#getReportOpenClient) | **POST** /dossiers/{dossierId}/reports/clients/open | Get open client report |
| [**getReportOpenSupplier**](ReportsApi.md#getReportOpenSupplier) | **POST** /dossiers/{dossierId}/reports/suppliers/open | Get open supplier report |


<a id="getReportHistoryAccount"></a>
# **getReportHistoryAccount**
> List&lt;HistoryData&gt; getReportHistoryAccount(dossierId, dossierToken, historyAccountQueryData)

Get history account report

Accept dossier token and History Account Query Data and return History Data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.ReportsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        ReportsApi apiInstance = new ReportsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        HistoryAccountQueryData historyAccountQueryData = new HistoryAccountQueryData(); // HistoryAccountQueryData | History Account Query Data
        try {
            List<HistoryData> result = apiInstance.getReportHistoryAccount(dossierId, dossierToken, historyAccountQueryData);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ReportsApi#getReportHistoryAccount");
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
| **historyAccountQueryData** | [**HistoryAccountQueryData**](HistoryAccountQueryData.md)| History Account Query Data | |

### Return type

[**List&lt;HistoryData&gt;**](HistoryData.md)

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
| **404** | No history data found |  -  |
| **500** | Invalid History Account Query Data |  -  |
| **200** | History Data returned |  -  |

<a id="getReportHistoryClient"></a>
# **getReportHistoryClient**
> List&lt;HistoryData&gt; getReportHistoryClient(dossierId, dossierToken, historyRelationQueryData)

Get history client report

Accept dossier token and History Relation Query Data and return History Client Data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.ReportsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        ReportsApi apiInstance = new ReportsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        HistoryRelationQueryData historyRelationQueryData = new HistoryRelationQueryData(); // HistoryRelationQueryData | History Relation Query Data
        try {
            List<HistoryData> result = apiInstance.getReportHistoryClient(dossierId, dossierToken, historyRelationQueryData);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ReportsApi#getReportHistoryClient");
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
| **historyRelationQueryData** | [**HistoryRelationQueryData**](HistoryRelationQueryData.md)| History Relation Query Data | |

### Return type

[**List&lt;HistoryData&gt;**](HistoryData.md)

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
| **404** | No history client data found |  -  |
| **500** | Invalid History Relation Query Data |  -  |
| **200** | History Client Data returned |  -  |

<a id="getReportHistoryCostCentre"></a>
# **getReportHistoryCostCentre**
> List&lt;HistoryCostCentreData&gt; getReportHistoryCostCentre(dossierId, dossierToken, historyCostCentreQueryData)

Get history costcentre report

Accept dossier token and History CostCentre Query Data and return History CostCentre Data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.ReportsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        ReportsApi apiInstance = new ReportsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        HistoryCostCentreQueryData historyCostCentreQueryData = new HistoryCostCentreQueryData(); // HistoryCostCentreQueryData | History CostCentre Query Data
        try {
            List<HistoryCostCentreData> result = apiInstance.getReportHistoryCostCentre(dossierId, dossierToken, historyCostCentreQueryData);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ReportsApi#getReportHistoryCostCentre");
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
| **historyCostCentreQueryData** | [**HistoryCostCentreQueryData**](HistoryCostCentreQueryData.md)| History CostCentre Query Data | |

### Return type

[**List&lt;HistoryCostCentreData&gt;**](HistoryCostCentreData.md)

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
| **404** | No history costcentre data found |  -  |
| **500** | Invalid History Costcentre Query Data |  -  |
| **200** | History CostCentre Data returned |  -  |

<a id="getReportHistorySupplier"></a>
# **getReportHistorySupplier**
> List&lt;HistoryData&gt; getReportHistorySupplier(dossierId, dossierToken, historyRelationQueryData)

Get history supplier report

Accept dossier token and History Relation Query Data and return History Supplier Data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.ReportsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        ReportsApi apiInstance = new ReportsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        HistoryRelationQueryData historyRelationQueryData = new HistoryRelationQueryData(); // HistoryRelationQueryData | History Relation Query Data
        try {
            List<HistoryData> result = apiInstance.getReportHistorySupplier(dossierId, dossierToken, historyRelationQueryData);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ReportsApi#getReportHistorySupplier");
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
| **historyRelationQueryData** | [**HistoryRelationQueryData**](HistoryRelationQueryData.md)| History Relation Query Data | |

### Return type

[**List&lt;HistoryData&gt;**](HistoryData.md)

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
| **404** | No history supplier data found |  -  |
| **500** | Invalid History Relation Query Data |  -  |
| **200** | History Supplier Data returned |  -  |

<a id="getReportOpenAccount"></a>
# **getReportOpenAccount**
> List&lt;OpenData&gt; getReportOpenAccount(dossierId, dossierToken, openAccountQueryData)

Get open account report

Accept dossier token and Open Account Query Data and return Open Account Data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.ReportsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        ReportsApi apiInstance = new ReportsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        OpenAccountQueryData openAccountQueryData = new OpenAccountQueryData(); // OpenAccountQueryData | Open Account Query Data
        try {
            List<OpenData> result = apiInstance.getReportOpenAccount(dossierId, dossierToken, openAccountQueryData);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ReportsApi#getReportOpenAccount");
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
| **openAccountQueryData** | [**OpenAccountQueryData**](OpenAccountQueryData.md)| Open Account Query Data | |

### Return type

[**List&lt;OpenData&gt;**](OpenData.md)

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
| **404** | No open account data found |  -  |
| **500** | Invalid Open Account Query Data |  -  |
| **200** | Open Account Data returned |  -  |

<a id="getReportOpenClient"></a>
# **getReportOpenClient**
> List&lt;OpenData&gt; getReportOpenClient(dossierId, dossierToken, openRelationQueryData)

Get open client report

Accept dossier token and Open Relation Query Data and return Open Client Data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.ReportsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        ReportsApi apiInstance = new ReportsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        OpenRelationQueryData openRelationQueryData = new OpenRelationQueryData(); // OpenRelationQueryData | Open Relation Query Data
        try {
            List<OpenData> result = apiInstance.getReportOpenClient(dossierId, dossierToken, openRelationQueryData);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ReportsApi#getReportOpenClient");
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
| **openRelationQueryData** | [**OpenRelationQueryData**](OpenRelationQueryData.md)| Open Relation Query Data | |

### Return type

[**List&lt;OpenData&gt;**](OpenData.md)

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
| **404** | No open client data found |  -  |
| **500** | Invalid Open Relation Query Data |  -  |
| **200** | Open Client Data returned |  -  |

<a id="getReportOpenSupplier"></a>
# **getReportOpenSupplier**
> List&lt;OpenData&gt; getReportOpenSupplier(dossierId, dossierToken, openRelationQueryData)

Get open supplier report

Accept dossier token and Open Relation Query Data and return Open Supplier Data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.ReportsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        ReportsApi apiInstance = new ReportsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        OpenRelationQueryData openRelationQueryData = new OpenRelationQueryData(); // OpenRelationQueryData | Open Relation Query Data
        try {
            List<OpenData> result = apiInstance.getReportOpenSupplier(dossierId, dossierToken, openRelationQueryData);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ReportsApi#getReportOpenSupplier");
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
| **openRelationQueryData** | [**OpenRelationQueryData**](OpenRelationQueryData.md)| Open Relation Query Data | |

### Return type

[**List&lt;OpenData&gt;**](OpenData.md)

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
| **404** | No open supplier data found |  -  |
| **500** | Invalid Open Relation Query Data |  -  |
| **200** | Open Supplier Data returned |  -  |

