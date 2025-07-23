# JournalsApi

All URIs are relative to *https://service.inaras.be/octopus-rest-api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**deleteJournal**](JournalsApi.md#deleteJournal) | **DELETE** /dossiers/{dossierId}/bookyears/{bookyearId}/journals/{journalTypeCode}/{sequenceNumber} | Delete journal |
| [**getBuyJournal**](JournalsApi.md#getBuyJournal) | **GET** /dossiers/{dossierId}/bookyears/{bookyearId}/journals/A/{sequenceNumber} | Get Buy journal |
| [**getDeliveryJournal**](JournalsApi.md#getDeliveryJournal) | **GET** /dossiers/{dossierId}/bookyears/{bookyearId}/journals/L/{sequenceNumber} | Get Delivery journal |
| [**getDiversJournal**](JournalsApi.md#getDiversJournal) | **GET** /dossiers/{dossierId}/bookyears/{bookyearId}/journals/D/{sequenceNumber} | Get Divers journal |
| [**getFinancialJournal**](JournalsApi.md#getFinancialJournal) | **GET** /dossiers/{dossierId}/bookyears/{bookyearId}/journals/F/{sequenceNumber} | Get Financial journal |
| [**getFinancialJournalBalance**](JournalsApi.md#getFinancialJournalBalance) | **GET** /dossiers/{dossierId}/bookyears/{bookyearId}/journals/{journalKey} | Get Financial Journal Balance |
| [**getJournals**](JournalsApi.md#getJournals) | **GET** /dossiers/{dossierId}/bookyears/{bookyearId}/journals | Get Journals |
| [**getModifiedJournals**](JournalsApi.md#getModifiedJournals) | **GET** /dossiers/{dossierId}/journals/modified | Get modified journals |
| [**getSellJournal**](JournalsApi.md#getSellJournal) | **GET** /dossiers/{dossierId}/bookyears/{bookyearId}/journals/V/{sequenceNumber} | Get Sell journal |
| [**insertBuyJournal**](JournalsApi.md#insertBuyJournal) | **POST** /dossiers/{dossierId}/journals/A | Create Buy journal |
| [**insertDeliveryJournal**](JournalsApi.md#insertDeliveryJournal) | **POST** /dossiers/{dossierId}/journals/L | Create Delivery journal |
| [**insertDiversJournal**](JournalsApi.md#insertDiversJournal) | **POST** /dossiers/{dossierId}/journals/D | Create Divers journal |
| [**insertFinancialJournal**](JournalsApi.md#insertFinancialJournal) | **POST** /dossiers/{dossierId}/journals/F | Create Financial journal |
| [**insertSellJournal**](JournalsApi.md#insertSellJournal) | **POST** /dossiers/{dossierId}/journals/V | Create Sell journal |
| [**updateBuyJournal**](JournalsApi.md#updateBuyJournal) | **PUT** /dossiers/{dossierId}/journals/A | Update Buy journal |
| [**updateDeliveryJournal**](JournalsApi.md#updateDeliveryJournal) | **PUT** /dossiers/{dossierId}/journals/L | Update Delivery journal |
| [**updateDiversJournal**](JournalsApi.md#updateDiversJournal) | **PUT** /dossiers/{dossierId}/journals/D | Update Divers journal |
| [**updateFinancialJournal**](JournalsApi.md#updateFinancialJournal) | **PUT** /dossiers/{dossierId}/journals/F | Update Financial journal |
| [**updateSellJournal**](JournalsApi.md#updateSellJournal) | **PUT** /dossiers/{dossierId}/journals/V | Update Sell journal |


<a id="deleteJournal"></a>
# **deleteJournal**
> deleteJournal(dossierId, bookyearId, journalTypeCode, sequenceNumber, dossierToken)

Delete journal

Accept dossiertoken and delete journal.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.JournalsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        JournalsApi apiInstance = new JournalsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        Integer bookyearId = 56; // Integer | Bookyear ID
        String journalTypeCode = "A"; // String | Journal Type
        Integer sequenceNumber = 56; // Integer | Buy journal sequence number
        String dossierToken = "dossierToken_example"; // String | Dossiertoken
        try {
            apiInstance.deleteJournal(dossierId, bookyearId, journalTypeCode, sequenceNumber, dossierToken);
        } catch (ApiException e) {
            System.err.println("Exception when calling JournalsApi#deleteJournal");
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
| **journalTypeCode** | **String**| Journal Type | [enum: A, V, F, D, L] |
| **sequenceNumber** | **Integer**| Buy journal sequence number | |
| **dossierToken** | **String**| Dossiertoken | |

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
| **204** | Journal deleted |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **403** | Delete forbidden |  -  |
| **404** | Journal not found |  -  |

<a id="getBuyJournal"></a>
# **getBuyJournal**
> BuyJournalServiceData getBuyJournal(dossierId, bookyearId, sequenceNumber, dossierToken)

Get Buy journal

Accept Dossier Id, dossiertoken, Bookyear Id and journal sequence number, and return journal data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.JournalsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        JournalsApi apiInstance = new JournalsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        Integer bookyearId = 56; // Integer | Bookyear ID
        Integer sequenceNumber = 56; // Integer | Buy journal sequence number
        String dossierToken = "dossierToken_example"; // String | Dossiertoken
        try {
            BuyJournalServiceData result = apiInstance.getBuyJournal(dossierId, bookyearId, sequenceNumber, dossierToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling JournalsApi#getBuyJournal");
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
| **sequenceNumber** | **Integer**| Buy journal sequence number | |
| **dossierToken** | **String**| Dossiertoken | |

### Return type

[**BuyJournalServiceData**](BuyJournalServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Journal data returned |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **404** | Journal not found |  -  |

<a id="getDeliveryJournal"></a>
# **getDeliveryJournal**
> DeliveryJournalServiceData getDeliveryJournal(dossierId, bookyearId, sequenceNumber, dossierToken)

Get Delivery journal

Accept Dossier Id, dossiertoken, Bookyear Id and journal sequence number, and return journal data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.JournalsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        JournalsApi apiInstance = new JournalsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        Integer bookyearId = 56; // Integer | Bookyear ID
        Integer sequenceNumber = 56; // Integer | Delivery journal sequence number
        String dossierToken = "dossierToken_example"; // String | Dossiertoken
        try {
            DeliveryJournalServiceData result = apiInstance.getDeliveryJournal(dossierId, bookyearId, sequenceNumber, dossierToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling JournalsApi#getDeliveryJournal");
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
| **sequenceNumber** | **Integer**| Delivery journal sequence number | |
| **dossierToken** | **String**| Dossiertoken | |

### Return type

[**DeliveryJournalServiceData**](DeliveryJournalServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Journal data returned |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **404** | Journal not found |  -  |

<a id="getDiversJournal"></a>
# **getDiversJournal**
> DiversJournalServiceData getDiversJournal(dossierId, bookyearId, sequenceNumber, dossierToken)

Get Divers journal

Accept Dossier Id, dossiertoken, Bookyear Id and journal sequence number, and return journal data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.JournalsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        JournalsApi apiInstance = new JournalsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        Integer bookyearId = 56; // Integer | Bookyear ID
        Integer sequenceNumber = 56; // Integer | Buy journal sequence number
        String dossierToken = "dossierToken_example"; // String | Dossiertoken
        try {
            DiversJournalServiceData result = apiInstance.getDiversJournal(dossierId, bookyearId, sequenceNumber, dossierToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling JournalsApi#getDiversJournal");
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
| **sequenceNumber** | **Integer**| Buy journal sequence number | |
| **dossierToken** | **String**| Dossiertoken | |

### Return type

[**DiversJournalServiceData**](DiversJournalServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Journal data returned |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **404** | Journal not found |  -  |

<a id="getFinancialJournal"></a>
# **getFinancialJournal**
> FinancialJournalServiceData getFinancialJournal(dossierId, bookyearId, sequenceNumber, dossierToken)

Get Financial journal

Accept Dossier Id, dossiertoken, Bookyear Id and journal sequence number, and return journal data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.JournalsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        JournalsApi apiInstance = new JournalsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        Integer bookyearId = 56; // Integer | Bookyear ID
        Integer sequenceNumber = 56; // Integer | Financial journal sequence number
        String dossierToken = "dossierToken_example"; // String | Dossiertoken
        try {
            FinancialJournalServiceData result = apiInstance.getFinancialJournal(dossierId, bookyearId, sequenceNumber, dossierToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling JournalsApi#getFinancialJournal");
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
| **sequenceNumber** | **Integer**| Financial journal sequence number | |
| **dossierToken** | **String**| Dossiertoken | |

### Return type

[**FinancialJournalServiceData**](FinancialJournalServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Journal data returned |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **404** | Journal not found |  -  |

<a id="getFinancialJournalBalance"></a>
# **getFinancialJournalBalance**
> JournalBalance getFinancialJournalBalance(dossierId, bookyearId, journalKey, dossierToken)

Get Financial Journal Balance

Accept dossier token, bookYearKey and JournalKey, and retrieves the journal balance.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.JournalsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        JournalsApi apiInstance = new JournalsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        Integer bookyearId = 56; // Integer | Bookyear ID
        String journalKey = "journalKey_example"; // String | Journal Key
        String dossierToken = "dossierToken_example"; // String | dossierToken
        try {
            JournalBalance result = apiInstance.getFinancialJournalBalance(dossierId, bookyearId, journalKey, dossierToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling JournalsApi#getFinancialJournalBalance");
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
| **journalKey** | **String**| Journal Key | |
| **dossierToken** | **String**| dossierToken | |

### Return type

[**JournalBalance**](JournalBalance.md)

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
| **404** | bookyear or journals not found |  -  |
| **200** | JournalBalance returned |  -  |

<a id="getJournals"></a>
# **getJournals**
> List&lt;JournalServiceData&gt; getJournals(dossierId, bookyearId, dossierToken)

Get Journals

Accept dossier token and bookYearKey and retrieves the journals for this bookyear.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.JournalsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        JournalsApi apiInstance = new JournalsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        Integer bookyearId = 56; // Integer | Bookyear ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        try {
            List<JournalServiceData> result = apiInstance.getJournals(dossierId, bookyearId, dossierToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling JournalsApi#getJournals");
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
| **dossierToken** | **String**| dossierToken | |

### Return type

[**List&lt;JournalServiceData&gt;**](JournalServiceData.md)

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
| **404** | No Journals found |  -  |
| **200** | Journal array returned |  -  |

<a id="getModifiedJournals"></a>
# **getModifiedJournals**
> ModifiedJournalServiceData getModifiedJournals(dossierId, dossierToken, modifiedTimeStamp)

Get modified journals

Accept Dossier Id, dossiertoken, modifiedTimestamp, and return modified journal data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 48

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.JournalsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        JournalsApi apiInstance = new JournalsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | Dossiertoken
        String modifiedTimeStamp = "2020-02-08 14:55:00.000"; // String | Modified Timestamp
        try {
            ModifiedJournalServiceData result = apiInstance.getModifiedJournals(dossierId, dossierToken, modifiedTimeStamp);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling JournalsApi#getModifiedJournals");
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
| **modifiedTimeStamp** | **String**| Modified Timestamp | |

### Return type

[**ModifiedJournalServiceData**](ModifiedJournalServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Journal data returned |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |

<a id="getSellJournal"></a>
# **getSellJournal**
> SellJournalServiceData getSellJournal(dossierId, bookyearId, sequenceNumber, dossierToken)

Get Sell journal

Accept Dossier Id, dossiertoken, Bookyear Id and journal sequence number, and return journal data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.JournalsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        JournalsApi apiInstance = new JournalsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        Integer bookyearId = 56; // Integer | Bookyear ID
        Integer sequenceNumber = 56; // Integer | Sell journal sequence number
        String dossierToken = "dossierToken_example"; // String | Dossiertoken
        try {
            SellJournalServiceData result = apiInstance.getSellJournal(dossierId, bookyearId, sequenceNumber, dossierToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling JournalsApi#getSellJournal");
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
| **sequenceNumber** | **Integer**| Sell journal sequence number | |
| **dossierToken** | **String**| Dossiertoken | |

### Return type

[**SellJournalServiceData**](SellJournalServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Journal data returned |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **404** | Journal not found |  -  |

<a id="insertBuyJournal"></a>
# **insertBuyJournal**
> BuyJournalServiceData insertBuyJournal(dossierId, dossierToken, buyJournalInsertRequest)

Create Buy journal

Accept dossiertoken and insert buy journal request, return journal data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.JournalsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        JournalsApi apiInstance = new JournalsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | Dossiertoken
        BuyJournalInsertRequest buyJournalInsertRequest = new BuyJournalInsertRequest(); // BuyJournalInsertRequest | Buy Journal insert request
        try {
            BuyJournalServiceData result = apiInstance.insertBuyJournal(dossierId, dossierToken, buyJournalInsertRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling JournalsApi#insertBuyJournal");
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
| **buyJournalInsertRequest** | [**BuyJournalInsertRequest**](BuyJournalInsertRequest.md)| Buy Journal insert request | |

### Return type

[**BuyJournalServiceData**](BuyJournalServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Journal created |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |

<a id="insertDeliveryJournal"></a>
# **insertDeliveryJournal**
> DeliveryJournalServiceData insertDeliveryJournal(dossierId, dossierToken, deliveryJournalInsertRequest)

Create Delivery journal

Accept dossiertoken and insert delivery journal request, return journal data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.JournalsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        JournalsApi apiInstance = new JournalsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | Dossiertoken
        DeliveryJournalInsertRequest deliveryJournalInsertRequest = new DeliveryJournalInsertRequest(); // DeliveryJournalInsertRequest | Sell Journal insert request
        try {
            DeliveryJournalServiceData result = apiInstance.insertDeliveryJournal(dossierId, dossierToken, deliveryJournalInsertRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling JournalsApi#insertDeliveryJournal");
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
| **deliveryJournalInsertRequest** | [**DeliveryJournalInsertRequest**](DeliveryJournalInsertRequest.md)| Sell Journal insert request | |

### Return type

[**DeliveryJournalServiceData**](DeliveryJournalServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Journal created |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |

<a id="insertDiversJournal"></a>
# **insertDiversJournal**
> DiversJournalServiceData insertDiversJournal(dossierId, dossierToken, diversJournalInsertRequest)

Create Divers journal

Accept dossiertoken and insert divers journal request, return journal data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.JournalsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        JournalsApi apiInstance = new JournalsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | Dossiertoken
        DiversJournalInsertRequest diversJournalInsertRequest = new DiversJournalInsertRequest(); // DiversJournalInsertRequest | Divers Journal insert request
        try {
            DiversJournalServiceData result = apiInstance.insertDiversJournal(dossierId, dossierToken, diversJournalInsertRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling JournalsApi#insertDiversJournal");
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
| **diversJournalInsertRequest** | [**DiversJournalInsertRequest**](DiversJournalInsertRequest.md)| Divers Journal insert request | |

### Return type

[**DiversJournalServiceData**](DiversJournalServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Journal created |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |

<a id="insertFinancialJournal"></a>
# **insertFinancialJournal**
> FinancialJournalServiceData insertFinancialJournal(dossierId, dossierToken, financialJournalInsertRequest)

Create Financial journal

Accept dossiertoken and insert financial journal request, return journal data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.JournalsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        JournalsApi apiInstance = new JournalsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | Dossiertoken
        FinancialJournalInsertRequest financialJournalInsertRequest = new FinancialJournalInsertRequest(); // FinancialJournalInsertRequest | Financial Journal insert request
        try {
            FinancialJournalServiceData result = apiInstance.insertFinancialJournal(dossierId, dossierToken, financialJournalInsertRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling JournalsApi#insertFinancialJournal");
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
| **financialJournalInsertRequest** | [**FinancialJournalInsertRequest**](FinancialJournalInsertRequest.md)| Financial Journal insert request | |

### Return type

[**FinancialJournalServiceData**](FinancialJournalServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Journal created |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |

<a id="insertSellJournal"></a>
# **insertSellJournal**
> SellJournalServiceData insertSellJournal(dossierId, dossierToken, sellJournalInsertRequest)

Create Sell journal

Accept dossiertoken and insert sell journal request, return journal data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.JournalsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        JournalsApi apiInstance = new JournalsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | Dossiertoken
        SellJournalInsertRequest sellJournalInsertRequest = new SellJournalInsertRequest(); // SellJournalInsertRequest | Sell Journal insert request
        try {
            SellJournalServiceData result = apiInstance.insertSellJournal(dossierId, dossierToken, sellJournalInsertRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling JournalsApi#insertSellJournal");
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
| **sellJournalInsertRequest** | [**SellJournalInsertRequest**](SellJournalInsertRequest.md)| Sell Journal insert request | |

### Return type

[**SellJournalServiceData**](SellJournalServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Journal created |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |

<a id="updateBuyJournal"></a>
# **updateBuyJournal**
> BuyJournalServiceData updateBuyJournal(dossierId, dossierToken, buyJournalUpdateRequest)

Update Buy journal

Accept dossiertoken and update buy journal request, return journal data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.JournalsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        JournalsApi apiInstance = new JournalsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | Dossiertoken
        BuyJournalUpdateRequest buyJournalUpdateRequest = new BuyJournalUpdateRequest(); // BuyJournalUpdateRequest | Buy Journal update request
        try {
            BuyJournalServiceData result = apiInstance.updateBuyJournal(dossierId, dossierToken, buyJournalUpdateRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling JournalsApi#updateBuyJournal");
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
| **buyJournalUpdateRequest** | [**BuyJournalUpdateRequest**](BuyJournalUpdateRequest.md)| Buy Journal update request | |

### Return type

[**BuyJournalServiceData**](BuyJournalServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Journal updated |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **403** | Journal update forbidden |  -  |
| **404** | Journal not found |  -  |

<a id="updateDeliveryJournal"></a>
# **updateDeliveryJournal**
> DeliveryJournalServiceData updateDeliveryJournal(dossierId, dossierToken, deliveryJournalUpdateRequest)

Update Delivery journal

Accept dossiertoken and update delivery journal request, return journal data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.JournalsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        JournalsApi apiInstance = new JournalsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | Dossiertoken
        DeliveryJournalUpdateRequest deliveryJournalUpdateRequest = new DeliveryJournalUpdateRequest(); // DeliveryJournalUpdateRequest | Delivery Journal update request
        try {
            DeliveryJournalServiceData result = apiInstance.updateDeliveryJournal(dossierId, dossierToken, deliveryJournalUpdateRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling JournalsApi#updateDeliveryJournal");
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
| **deliveryJournalUpdateRequest** | [**DeliveryJournalUpdateRequest**](DeliveryJournalUpdateRequest.md)| Delivery Journal update request | |

### Return type

[**DeliveryJournalServiceData**](DeliveryJournalServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Journal updated |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **403** | Journal update forbidden |  -  |
| **404** | Journal not found |  -  |

<a id="updateDiversJournal"></a>
# **updateDiversJournal**
> DiversJournalServiceData updateDiversJournal(dossierId, dossierToken, diversJournalUpdateRequest)

Update Divers journal

Accept dossiertoken and update divers journal request, return journal data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.JournalsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        JournalsApi apiInstance = new JournalsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | Dossiertoken
        DiversJournalUpdateRequest diversJournalUpdateRequest = new DiversJournalUpdateRequest(); // DiversJournalUpdateRequest | Buy Journal update request
        try {
            DiversJournalServiceData result = apiInstance.updateDiversJournal(dossierId, dossierToken, diversJournalUpdateRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling JournalsApi#updateDiversJournal");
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
| **diversJournalUpdateRequest** | [**DiversJournalUpdateRequest**](DiversJournalUpdateRequest.md)| Buy Journal update request | |

### Return type

[**DiversJournalServiceData**](DiversJournalServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Journal updated |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **403** | Journal update forbidden |  -  |
| **404** | Journal not found |  -  |

<a id="updateFinancialJournal"></a>
# **updateFinancialJournal**
> FinancialJournalServiceData updateFinancialJournal(dossierId, dossierToken, financialJournalUpdateRequest)

Update Financial journal

Accept dossiertoken and update financial journal request, return journal data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.JournalsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        JournalsApi apiInstance = new JournalsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | Dossiertoken
        FinancialJournalUpdateRequest financialJournalUpdateRequest = new FinancialJournalUpdateRequest(); // FinancialJournalUpdateRequest | Delivery Journal update request
        try {
            FinancialJournalServiceData result = apiInstance.updateFinancialJournal(dossierId, dossierToken, financialJournalUpdateRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling JournalsApi#updateFinancialJournal");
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
| **financialJournalUpdateRequest** | [**FinancialJournalUpdateRequest**](FinancialJournalUpdateRequest.md)| Delivery Journal update request | |

### Return type

[**FinancialJournalServiceData**](FinancialJournalServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Journal updated |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **403** | Journal update forbidden |  -  |
| **404** | Journal not found |  -  |

<a id="updateSellJournal"></a>
# **updateSellJournal**
> SellJournalServiceData updateSellJournal(dossierId, dossierToken, sellJournalUpdateRequest)

Update Sell journal

Accept dossiertoken and update sell journal request, return journal data.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.JournalsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        JournalsApi apiInstance = new JournalsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | Dossiertoken
        SellJournalUpdateRequest sellJournalUpdateRequest = new SellJournalUpdateRequest(); // SellJournalUpdateRequest | Sell Journal insert request
        try {
            SellJournalServiceData result = apiInstance.updateSellJournal(dossierId, dossierToken, sellJournalUpdateRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling JournalsApi#updateSellJournal");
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
| **sellJournalUpdateRequest** | [**SellJournalUpdateRequest**](SellJournalUpdateRequest.md)| Sell Journal insert request | |

### Return type

[**SellJournalServiceData**](SellJournalServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Journal updated |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **403** | Journal update forbidden |  -  |
| **404** | Journal not found |  -  |

