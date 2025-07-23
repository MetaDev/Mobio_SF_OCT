# BookingsApi

All URIs are relative to *https://service.inaras.be/octopus-rest-api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**addAttachementToBooking**](BookingsApi.md#addAttachementToBooking) | **POST** /dossiers/{dossierId}/bookyears/{bookyearId}/bookings/attachements | Add Attachement to booking |
| [**getReportModifiedBooking**](BookingsApi.md#getReportModifiedBooking) | **GET** /dossiers/{dossierId}/bookyears/{bookyearId}/bookings/modified | Get modified bookings |


<a id="addAttachementToBooking"></a>
# **addAttachementToBooking**
> addAttachementToBooking(dossierId, bookyearId, dossierToken, journalKey, documentSequennceNr, attachementData)

Add Attachement to booking

Accept dossiertoken, Dossier ID, Bookyear Key, Journal Key, Document sequence Nr. and attachement.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BookingsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BookingsApi apiInstance = new BookingsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        Integer bookyearId = 56; // Integer | Bookyear Id
        String dossierToken = "dossierToken_example"; // String | dossierToken
        String journalKey = "journalKey_example"; // String | Journal Key
        Integer documentSequennceNr = 56; // Integer | Document Sequence Nr
        AttachementData attachementData = new AttachementData(); // AttachementData | Attachement
        try {
            apiInstance.addAttachementToBooking(dossierId, bookyearId, dossierToken, journalKey, documentSequennceNr, attachementData);
        } catch (ApiException e) {
            System.err.println("Exception when calling BookingsApi#addAttachementToBooking");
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
| **bookyearId** | **Integer**| Bookyear Id | |
| **dossierToken** | **String**| dossierToken | |
| **journalKey** | **String**| Journal Key | |
| **documentSequennceNr** | **Integer**| Document Sequence Nr | |
| **attachementData** | [**AttachementData**](AttachementData.md)| Attachement | |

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
| **204** | Attachement added to booking |  -  |

<a id="getReportModifiedBooking"></a>
# **getReportModifiedBooking**
> SyncBookings getReportModifiedBooking(dossierId, dossierToken, bookyearId, journalTypeId, modifiedTimeStamp)

Get modified bookings

Accept dossier token, bookyear Id, Journal Type Id and modifiedTimeStamp and return modified and deleted bookings lists.&lt;BR&gt;&lt;BR&gt;This API call returns a detailed report of all operations that have occurred in the open dossier.To avoid overloading the web service, it is necessary to request the data in a controlled manner.&lt;BR&gt;If no previous synchronizations have been performed, it is mandatory to first request the data per fiscal year and per journal type.It is not required to synchronize ALL fiscal years. The fiscal years can be easily retrieved with the API call GetBookyears.&lt;BR&gt;&lt;BR&gt;Parameters:&lt;ul&gt;&lt;li&gt;BookyearKey: From the list of fiscal years (keys) via GetBookyears &lt;/li&gt;&lt;li&gt;JournalType: 1 &#x3D; Purchases, 2 &#x3D; Sales, 3 &#x3D; Financial, 4 &#x3D; Various operations &lt;/li&gt;&lt;li&gt;ModifiedSince: Date since last synchronization &lt;/li&gt;&lt;/ul&gt;&lt;BR&gt;Initial situation: - no data synchronized: ModifiedSince &#x3D; 0&lt;BR&gt;GetBookyears Returns 3 fiscal years (1, 2, 3)&lt;ul&gt;&lt;li&gt;BookyearKey 1  &lt;/li&gt;&lt;ul&gt;&lt;li&gt;GetReportModifiedBooking for bookyearkey 1, journal type 1, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;GetReportModifiedBooking for bookyearkey 1, journal type 2, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;GetReportModifiedBooking for bookyearkey 1, journal type 3, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;GetReportModifiedBooking for bookyearkey 1, journal type 4, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;/ul&gt;&lt;li&gt;BookyearKey 2 &lt;/li&gt;&lt;ul&gt;&lt;li&gt;GetReportModifiedBooking for bookyearkey 2, journal type 1, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;GetReportModifiedBooking for bookyearkey 2, journal type 2, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;...&lt;/li&gt;&lt;/ul&gt;&lt;li&gt;BookyearKey 3  &lt;/li&gt;&lt;ul&gt;&lt;li&gt;GetReportModifiedBooking for bookyearkey 3, journal type 1, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;GetReportModifiedBooking for bookyearkey 3, journal type 2, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;...&lt;/li&gt;&lt;/ul&gt;&lt;/ul&gt;&lt;BR&gt;So after three times four calls, all data from the three fiscal years has been received.Then one can receive the incremental changes to all fiscal years by executing the call with:&lt;p&gt;BookyearKey: -1  JournalType: -1  ModifiedSince: 2022-08-01 14:52:45.000 &lt;/p&gt;&lt;BR&gt;This will return only modified bookings since that date.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 48

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BookingsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BookingsApi apiInstance = new BookingsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        Integer bookyearId = 56; // Integer | Bookyear ID
        Integer journalTypeId = 56; // Integer | Journal Type ID (1 = Buy, 2 = Sell, 3 = Financial, 4 = Divers)
        String modifiedTimeStamp = "2020-02-08 14:55:00.000"; // String | Modified Timestamp
        try {
            SyncBookings result = apiInstance.getReportModifiedBooking(dossierId, dossierToken, bookyearId, journalTypeId, modifiedTimeStamp);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BookingsApi#getReportModifiedBooking");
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
| **bookyearId** | **Integer**| Bookyear ID | |
| **journalTypeId** | **Integer**| Journal Type ID (1 &#x3D; Buy, 2 &#x3D; Sell, 3 &#x3D; Financial, 4 &#x3D; Divers) | |
| **modifiedTimeStamp** | **String**| Modified Timestamp | |

### Return type

[**SyncBookings**](SyncBookings.md)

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
| **404** | No modified bookings found |  -  |
| **200** | Modified bookings returned |  -  |

