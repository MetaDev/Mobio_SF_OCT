# DeliveryNotesApi

All URIs are relative to *https://service.inaras.be/octopus-rest-api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**exportDeliveryNote**](DeliveryNotesApi.md#exportDeliveryNote) | **GET** /dossiers/{dossierId}/deliverynotes/export | Export Delivery Note |
| [**generateDeliveryNote**](DeliveryNotesApi.md#generateDeliveryNote) | **POST** /dossiers/{dossierId}/deliverynotes/generate | Generate Delivery Note |
| [**getDeliveryNote**](DeliveryNotesApi.md#getDeliveryNote) | **GET** /dossiers/{dossierId}/deliverynotes | Get Delivery Note |
| [**getModifiedDeliveryNotes**](DeliveryNotesApi.md#getModifiedDeliveryNotes) | **GET** /dossiers/{dossierId}/deliverynotes/modified | Get modified Delivery Notes |
| [**insertDeliveryNote**](DeliveryNotesApi.md#insertDeliveryNote) | **POST** /dossiers/{dossierId}/deliverynotes | Create Delivery Note |
| [**updateDeliveryNote**](DeliveryNotesApi.md#updateDeliveryNote) | **PUT** /dossiers/{dossierId}/deliverynotes | Update Delivery Note |


<a id="exportDeliveryNote"></a>
# **exportDeliveryNote**
> ExportedDeliveryNoteResult exportDeliveryNote(dossierId, dossierToken, bookyearId, journalKey, documentSeqNr, returnDeliveryNote, returnPdfDocument)

Export Delivery Note

Accept dossier token and export Delivery Note.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.DeliveryNotesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        DeliveryNotesApi apiInstance = new DeliveryNotesApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        Integer bookyearId = 56; // Integer | Bookyear ID
        String journalKey = "journalKey_example"; // String | Journal Key
        Integer documentSeqNr = 56; // Integer | Document Nr
        Boolean returnDeliveryNote = true; // Boolean | return Delivery Note
        Boolean returnPdfDocument = true; // Boolean | return Pdf Document
        try {
            ExportedDeliveryNoteResult result = apiInstance.exportDeliveryNote(dossierId, dossierToken, bookyearId, journalKey, documentSeqNr, returnDeliveryNote, returnPdfDocument);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DeliveryNotesApi#exportDeliveryNote");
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
| **returnDeliveryNote** | **Boolean**| return Delivery Note | |
| **returnPdfDocument** | **Boolean**| return Pdf Document | |

### Return type

[**ExportedDeliveryNoteResult**](ExportedDeliveryNoteResult.md)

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
| **404** | Document not found |  -  |
| **200** | ExportedDeliveryNoteResult object returned |  -  |

<a id="generateDeliveryNote"></a>
# **generateDeliveryNote**
> ExportedDeliveryNoteResult generateDeliveryNote(dossierId, dossierToken, bookyearId, journalKey, documentSeqNr, publishPdfDocument, returnDeliveryNote, returnPdfDocument)

Generate Delivery Note

Generate Delivery Note in pdf format.  Rendering of the pdf is server-side.&lt;BR&gt;If exact rendering of the pdf is required, publish the pdf in the application and use the Export Delivery Note method.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.DeliveryNotesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        DeliveryNotesApi apiInstance = new DeliveryNotesApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        Integer bookyearId = 56; // Integer | Bookyear ID
        String journalKey = "journalKey_example"; // String | Journal Key
        Integer documentSeqNr = 56; // Integer | Document Nr
        Boolean publishPdfDocument = true; // Boolean | publish Pdf Document
        Boolean returnDeliveryNote = true; // Boolean | return Delivery Note
        Boolean returnPdfDocument = true; // Boolean | return Pdf Document
        try {
            ExportedDeliveryNoteResult result = apiInstance.generateDeliveryNote(dossierId, dossierToken, bookyearId, journalKey, documentSeqNr, publishPdfDocument, returnDeliveryNote, returnPdfDocument);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DeliveryNotesApi#generateDeliveryNote");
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
| **publishPdfDocument** | **Boolean**| publish Pdf Document | |
| **returnDeliveryNote** | **Boolean**| return Delivery Note | |
| **returnPdfDocument** | **Boolean**| return Pdf Document | |

### Return type

[**ExportedDeliveryNoteResult**](ExportedDeliveryNoteResult.md)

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
| **404** | Document not found |  -  |
| **200** | ExportedDeliveryNoteResult object returned |  -  |

<a id="getDeliveryNote"></a>
# **getDeliveryNote**
> DeliveryNoteServiceData getDeliveryNote(dossierId, dossierToken, bookyearId, journalKey, documentSeqNr)

Get Delivery Note

Accept dossier token and return Delivery Note.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.DeliveryNotesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        DeliveryNotesApi apiInstance = new DeliveryNotesApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        Integer bookyearId = 56; // Integer | Bookyear ID
        String journalKey = "journalKey_example"; // String | Journal Key
        Integer documentSeqNr = 56; // Integer | Document Nr
        try {
            DeliveryNoteServiceData result = apiInstance.getDeliveryNote(dossierId, dossierToken, bookyearId, journalKey, documentSeqNr);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DeliveryNotesApi#getDeliveryNote");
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

[**DeliveryNoteServiceData**](DeliveryNoteServiceData.md)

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
| **404** | Delivery Note not found |  -  |
| **200** | Delivery Note returned |  -  |

<a id="getModifiedDeliveryNotes"></a>
# **getModifiedDeliveryNotes**
> List&lt;DeliveryNoteServiceData&gt; getModifiedDeliveryNotes(dossierId, dossierToken, bookyearId, modifiedTimeStamp, journalKey)

Get modified Delivery Notes

Accept dossier token, bookyear Id, Journal Key and modifiedTimeStamp and return modified delivery notes.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 48&lt;BR&gt;&lt;BR&gt;This API call returns a detailed report of all modified delivery notes in the opened dossier.To avoid overloading the web service, it is necessary to request the data in a controlled manner.&lt;BR&gt;If no previous synchronizations have been performed, it is mandatory to first request the data per fiscal year and per journal type.It is not required to synchronize ALL fiscal years. The fiscal years can be easily retrieved with the API call GetBookyears.&lt;BR&gt;&lt;BR&gt;Parameters:&lt;ul&gt;&lt;li&gt;BookyearKey: From the list of fiscal years (keys) via GetBookyears &lt;/li&gt;&lt;li&gt;JournalKey: The journal key as a string, eg. &#39;L1&#39;, &#39;L2&#39; &lt;/li&gt;&lt;li&gt;ModifiedSince: Date since last synchronization &lt;/li&gt;&lt;/ul&gt;&lt;BR&gt;Initial situation: - no data synchronized: ModifiedSince &#x3D; 0&lt;BR&gt;GetBookyears Returns 3 fiscal years (1, 2, 3)&lt;ul&gt;&lt;li&gt;BookyearKey 1  &lt;/li&gt;&lt;ul&gt;&lt;li&gt;GetModifiedBuySellBookings for bookyearkey 1, journal Key L1, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;GetModifiedBuySellBookings for bookyearkey 1, journal Key L2, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;...&lt;/li&gt;&lt;/ul&gt;&lt;li&gt;BookyearKey 2 &lt;/li&gt;&lt;ul&gt;&lt;li&gt;GetModifiedBuySellBookings for bookyearkey 2, journal Key L1, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;GetModifiedBuySellBookings for bookyearkey 2, journal Key L2, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;...&lt;/li&gt;&lt;/ul&gt;&lt;li&gt;BookyearKey 3  &lt;/li&gt;&lt;ul&gt;&lt;li&gt;GetModifiedBuySellBookings for bookyearkey 3, journal Key L1, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;GetModifiedBuySellBookings for bookyearkey 3, journal Key L2, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;...&lt;/li&gt;&lt;/ul&gt;&lt;/ul&gt;&lt;BR&gt;So after three times a call per Journal, all data from the three fiscal years has been received.Then one can receive the incremental changes to all fiscal years by executing the call with:&lt;p&gt;BookyearKey: -1 and No JournalKey:   ModifiedSince: 2022-08-01 14:52:45.000 &lt;/p&gt;&lt;BR&gt;This will return only modified delivery notes since that date.

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.DeliveryNotesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        DeliveryNotesApi apiInstance = new DeliveryNotesApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        Integer bookyearId = 56; // Integer | Bookyear ID (can be -1)
        String modifiedTimeStamp = "2020-02-08 14:55:00.000"; // String | Modified Timestamp
        String journalKey = "journalKey_example"; // String | Journal Key
        try {
            List<DeliveryNoteServiceData> result = apiInstance.getModifiedDeliveryNotes(dossierId, dossierToken, bookyearId, modifiedTimeStamp, journalKey);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DeliveryNotesApi#getModifiedDeliveryNotes");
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

[**List&lt;DeliveryNoteServiceData&gt;**](DeliveryNoteServiceData.md)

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
| **404** | Delivery Notes not found |  -  |
| **200** | Delivery Notes returned |  -  |

<a id="insertDeliveryNote"></a>
# **insertDeliveryNote**
> insertDeliveryNote(dossierId, dossierToken, deliveryNoteServiceData)

Create Delivery Note

Create new Delivery Note.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.DeliveryNotesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        DeliveryNotesApi apiInstance = new DeliveryNotesApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        DeliveryNoteServiceData deliveryNoteServiceData = new DeliveryNoteServiceData(); // DeliveryNoteServiceData | DeliveryNote object
        try {
            apiInstance.insertDeliveryNote(dossierId, dossierToken, deliveryNoteServiceData);
        } catch (ApiException e) {
            System.err.println("Exception when calling DeliveryNotesApi#insertDeliveryNote");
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
| **deliveryNoteServiceData** | [**DeliveryNoteServiceData**](DeliveryNoteServiceData.md)| DeliveryNote object | |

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
| **403** | Journal either closed or open by other user |  -  |
| **201** | Delivery Note created |  -  |

<a id="updateDeliveryNote"></a>
# **updateDeliveryNote**
> updateDeliveryNote(dossierId, dossierToken, deliveryNoteServiceData)

Update Delivery Note

Modify Delivery Note.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 10

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.DeliveryNotesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        DeliveryNotesApi apiInstance = new DeliveryNotesApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        DeliveryNoteServiceData deliveryNoteServiceData = new DeliveryNoteServiceData(); // DeliveryNoteServiceData | DeliveryNote object
        try {
            apiInstance.updateDeliveryNote(dossierId, dossierToken, deliveryNoteServiceData);
        } catch (ApiException e) {
            System.err.println("Exception when calling DeliveryNotesApi#updateDeliveryNote");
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
| **deliveryNoteServiceData** | [**DeliveryNoteServiceData**](DeliveryNoteServiceData.md)| DeliveryNote object | |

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
| **403** | Journal either closed or open by other user |  -  |
| **204** | Delivery Note updated |  -  |

