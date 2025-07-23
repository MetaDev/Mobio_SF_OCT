# BuySellBookingsApi

All URIs are relative to *https://service.inaras.be/octopus-rest-api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getBuySellBooking**](BuySellBookingsApi.md#getBuySellBooking) | **GET** /dossiers/{dossierId}/buysellbookings | Get Buy Sell Booking |
| [**getModifiedBuySellBookings**](BuySellBookingsApi.md#getModifiedBuySellBookings) | **GET** /dossiers/{dossierId}/buysellbookings/modified | Get modified Buy/Sell Bookings |
| [**insertBuySellBooking**](BuySellBookingsApi.md#insertBuySellBooking) | **POST** /dossiers/{dossierId}/buysellbookings | Create Buy Sell Booking |
| [**updateBuySellBooking**](BuySellBookingsApi.md#updateBuySellBooking) | **PUT** /dossiers/{dossierId}/buysellbookings | Update Booking |


<a id="getBuySellBooking"></a>
# **getBuySellBooking**
> BuySellBookingServiceData getBuySellBooking(dossierId, dossierToken, bookyearId, journalKey, documentSeqNr)

Get Buy Sell Booking

Accept Dossier ID, Dossier token, Bookyear Id, Journal ID, Document Nr and return Buy/Sell Booking.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 10

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BuySellBookingsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BuySellBookingsApi apiInstance = new BuySellBookingsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        Integer bookyearId = 56; // Integer | Bookyear ID
        String journalKey = "journalKey_example"; // String | Journal Key
        Integer documentSeqNr = 56; // Integer | Document Nr
        try {
            BuySellBookingServiceData result = apiInstance.getBuySellBooking(dossierId, dossierToken, bookyearId, journalKey, documentSeqNr);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BuySellBookingsApi#getBuySellBooking");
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
| **journalKey** | **String**| Journal Key | |
| **documentSeqNr** | **Integer**| Document Nr | |

### Return type

[**BuySellBookingServiceData**](BuySellBookingServiceData.md)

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
| **404** | Booking not found |  -  |
| **200** | Booking returned |  -  |

<a id="getModifiedBuySellBookings"></a>
# **getModifiedBuySellBookings**
> List&lt;BuySellBookingServiceData&gt; getModifiedBuySellBookings(dossierId, dossierToken, bookyearId, modifiedTimeStamp, journalKey)

Get modified Buy/Sell Bookings

Accept dossier token, bookyear Id, Journal Key and modifiedTimeStamp and return modified buy sell bookings.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 48&lt;BR&gt;&lt;BR&gt;This API call returns a detailed report of all modified buy/sell bookings in the opened dossier.To avoid overloading the web service, it is necessary to request the data in a controlled manner.&lt;BR&gt;If no previous synchronizations have been performed, it is mandatory to first request the data per fiscal year and per journal type.It is not required to synchronize ALL fiscal years. The fiscal years can be easily retrieved with the API call GetBookyears.&lt;BR&gt;&lt;BR&gt;Parameters:&lt;ul&gt;&lt;li&gt;BookyearKey: From the list of fiscal years (keys) via GetBookyears &lt;/li&gt;&lt;li&gt;JournalKey: The journal key as a string, eg. &#39;V1&#39;, &#39;A1&#39; &lt;/li&gt;&lt;li&gt;ModifiedSince: Date since last synchronization &lt;/li&gt;&lt;/ul&gt;&lt;BR&gt;Initial situation: - no data synchronized: ModifiedSince &#x3D; 0&lt;BR&gt;GetBookyears Returns 3 fiscal years (1, 2, 3)&lt;ul&gt;&lt;li&gt;BookyearKey 1  &lt;/li&gt;&lt;ul&gt;&lt;li&gt;GetModifiedBuySellBookings for bookyearkey 1, journal Key V1, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;GetModifiedBuySellBookings for bookyearkey 1, journal Key A1, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;...&lt;/li&gt;&lt;/ul&gt;&lt;li&gt;BookyearKey 2 &lt;/li&gt;&lt;ul&gt;&lt;li&gt;GetModifiedBuySellBookings for bookyearkey 2, journal Key V1, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;GetModifiedBuySellBookings for bookyearkey 2, journal Key A1, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;...&lt;/li&gt;&lt;/ul&gt;&lt;li&gt;BookyearKey 3  &lt;/li&gt;&lt;ul&gt;&lt;li&gt;GetModifiedBuySellBookings for bookyearkey 3, journal Key V1, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;GetModifiedBuySellBookings for bookyearkey 3, journal Key A1, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;...&lt;/li&gt;&lt;/ul&gt;&lt;/ul&gt;&lt;BR&gt;So after three times a call per Journal, all data from the three fiscal years has been received.Then one can receive the incremental changes to all fiscal years by executing the call with:&lt;p&gt;BookyearKey: -1 and No JournalKey:   ModifiedSince: 2022-08-01 14:52:45.000 &lt;/p&gt;&lt;BR&gt;This will return only modified bookings since that date.

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BuySellBookingsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BuySellBookingsApi apiInstance = new BuySellBookingsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        Integer bookyearId = 56; // Integer | Bookyear ID (can be -1)
        String modifiedTimeStamp = "2020-02-08 14:55:00.000"; // String | Modified Timestamp
        String journalKey = "journalKey_example"; // String | Journal Key
        try {
            List<BuySellBookingServiceData> result = apiInstance.getModifiedBuySellBookings(dossierId, dossierToken, bookyearId, modifiedTimeStamp, journalKey);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BuySellBookingsApi#getModifiedBuySellBookings");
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
| **bookyearId** | **Integer**| Bookyear ID (can be -1) | |
| **modifiedTimeStamp** | **String**| Modified Timestamp | |
| **journalKey** | **String**| Journal Key | [optional] |

### Return type

[**List&lt;BuySellBookingServiceData&gt;**](BuySellBookingServiceData.md)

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
| **404** | No bookings found |  -  |
| **200** | Bookings returned |  -  |

<a id="insertBuySellBooking"></a>
# **insertBuySellBooking**
> insertBuySellBooking(dossierId, dossierToken, buySellBookingAndAttachmentRequest)

Create Buy Sell Booking

Create Buy Sell Booking, with or without attachements. Remark: To book a credit note, the total amount should be negative, whilst the line amounts that &#39;contribute to&#39; the credit note have to be positive.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BuySellBookingsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BuySellBookingsApi apiInstance = new BuySellBookingsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        BuySellBookingAndAttachmentRequest buySellBookingAndAttachmentRequest = new BuySellBookingAndAttachmentRequest(); // BuySellBookingAndAttachmentRequest | Buy/Sell Booking object and attachment list
        try {
            apiInstance.insertBuySellBooking(dossierId, dossierToken, buySellBookingAndAttachmentRequest);
        } catch (ApiException e) {
            System.err.println("Exception when calling BuySellBookingsApi#insertBuySellBooking");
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
| **buySellBookingAndAttachmentRequest** | [**BuySellBookingAndAttachmentRequest**](BuySellBookingAndAttachmentRequest.md)| Buy/Sell Booking object and attachment list | |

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
| **500** | Invalid elements in the passed object (eg. wrong date format) |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **403** | Journal either closed or open by other user |  -  |
| **201** | Buy/Sell booking created |  -  |

<a id="updateBuySellBooking"></a>
# **updateBuySellBooking**
> updateBuySellBooking(dossierId, dossierToken, buySellBookingServiceData)

Update Booking

Modify Buy/Sell Booking.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 10

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BuySellBookingsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BuySellBookingsApi apiInstance = new BuySellBookingsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        BuySellBookingServiceData buySellBookingServiceData = new BuySellBookingServiceData(); // BuySellBookingServiceData | Buy/Sell Booking object
        try {
            apiInstance.updateBuySellBooking(dossierId, dossierToken, buySellBookingServiceData);
        } catch (ApiException e) {
            System.err.println("Exception when calling BuySellBookingsApi#updateBuySellBooking");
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
| **buySellBookingServiceData** | [**BuySellBookingServiceData**](BuySellBookingServiceData.md)| Buy/Sell Booking object | |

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
| **500** | Invalid elements in the passed object (eg. wrong date format) |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **403** | Journal either closed or open by other user |  -  |
| **204** | Buy/Sell booking updated |  -  |

