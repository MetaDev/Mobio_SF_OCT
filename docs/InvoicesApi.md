# InvoicesApi

All URIs are relative to *https://service.inaras.be/octopus-rest-api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**bookInvoices**](InvoicesApi.md#bookInvoices) | **POST** /dossiers/{dossierId}/invoices/book | Book through Invoices |
| [**exportInvoice**](InvoicesApi.md#exportInvoice) | **GET** /dossiers/{dossierId}/invoices/export | Export Invoice |
| [**generateInvoice**](InvoicesApi.md#generateInvoice) | **POST** /dossiers/{dossierId}/invoices/generate | Generate Invoice  |
| [**getDeliveryStates**](InvoicesApi.md#getDeliveryStates) | **POST** /dossiers/{dossierId}/invoices/send/report/deliverystate | Get invoice delivery state info |
| [**getInvoice**](InvoicesApi.md#getInvoice) | **GET** /dossiers/{dossierId}/invoices | Get Invoice |
| [**getModifiedInvoices**](InvoicesApi.md#getModifiedInvoices) | **GET** /dossiers/{dossierId}/invoices/modified | Get modified invoices |
| [**insertInvoice**](InvoicesApi.md#insertInvoice) | **POST** /dossiers/{dossierId}/invoices | Create invoice |
| [**sendInvoices**](InvoicesApi.md#sendInvoices) | **POST** /dossiers/{dossierId}/invoices/send | Generate and send Invoices  |
| [**sendTestMail**](InvoicesApi.md#sendTestMail) | **POST** /dossiers/{dossierId}/invoices/send/testmail/{language} | Send test mail |
| [**updateInvoice**](InvoicesApi.md#updateInvoice) | **PUT** /dossiers/{dossierId}/invoices | Update invoice |
| [**uploadInvoiceAttachment**](InvoicesApi.md#uploadInvoiceAttachment) | **POST** /dossiers/{dossierId}/invoices/attachments/upload | Upload invoice attachment |


<a id="bookInvoices"></a>
# **bookInvoices**
> BookThroughResponse bookInvoices(dossierId, dossierToken, bookyearId, journalKey, toDocumentSeqNr, attachUbl)

Book through Invoices

Accept dossier token, bookyear id and journal key and book through invoices.  Return a status list in the BookThroughResponse object.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 24

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.InvoicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        InvoicesApi apiInstance = new InvoicesApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        Integer bookyearId = 56; // Integer | Bookyear ID
        String journalKey = "journalKey_example"; // String | Sell Journal Key (e.g. V1)
        Integer toDocumentSeqNr = 56; // Integer | Document sequence number of the last document that should be booked through, if omitted all available invoices in the requested journal will be processed 
        Boolean attachUbl = true; // Boolean | If true, the eInvoice (ubl with embedded pdf) will be attached to the booking. Please be aware that generating the documents significantly increases process time.If time outs occur, please book in smaller batches or turn off this flag.
        try {
            BookThroughResponse result = apiInstance.bookInvoices(dossierId, dossierToken, bookyearId, journalKey, toDocumentSeqNr, attachUbl);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InvoicesApi#bookInvoices");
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
| **journalKey** | **String**| Sell Journal Key (e.g. V1) | |
| **toDocumentSeqNr** | **Integer**| Document sequence number of the last document that should be booked through, if omitted all available invoices in the requested journal will be processed  | [optional] |
| **attachUbl** | **Boolean**| If true, the eInvoice (ubl with embedded pdf) will be attached to the booking. Please be aware that generating the documents significantly increases process time.If time outs occur, please book in smaller batches or turn off this flag. | [optional] |

### Return type

[**BookThroughResponse**](BookThroughResponse.md)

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
| **403** | System right Book Sell Invoice not granted |  -  |
| **200** | Bookthrough response returned.  Attention: this response code only means the call could be processed successfully.  It does not guarantee that all, or any, invoice was successfully booked through.  The returned object contains the status info for all processed documents.  |  -  |

<a id="exportInvoice"></a>
# **exportInvoice**
> ExportedInvoiceResult exportInvoice(dossierId, dossierToken, bookyearId, journalKey, documentSeqNr, returnInvoice, returnPdfDocument, returnEInvoiceXml)

Export Invoice

Accept dossier token and export Invoice.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.InvoicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        InvoicesApi apiInstance = new InvoicesApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        Integer bookyearId = 56; // Integer | Bookyear ID
        String journalKey = "journalKey_example"; // String | Journal Key
        Integer documentSeqNr = 56; // Integer | Document Nr
        Boolean returnInvoice = true; // Boolean | return Invoice
        Boolean returnPdfDocument = true; // Boolean | return Pdf Document
        Boolean returnEInvoiceXml = true; // Boolean | return eInvoice Xml
        try {
            ExportedInvoiceResult result = apiInstance.exportInvoice(dossierId, dossierToken, bookyearId, journalKey, documentSeqNr, returnInvoice, returnPdfDocument, returnEInvoiceXml);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InvoicesApi#exportInvoice");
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
| **returnInvoice** | **Boolean**| return Invoice | |
| **returnPdfDocument** | **Boolean**| return Pdf Document | |
| **returnEInvoiceXml** | **Boolean**| return eInvoice Xml | |

### Return type

[**ExportedInvoiceResult**](ExportedInvoiceResult.md)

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
| **200** | ExportedInvoice Result object returned |  -  |

<a id="generateInvoice"></a>
# **generateInvoice**
> ExportedInvoiceResult generateInvoice(dossierId, dossierToken, bookyearId, journalKey, documentSeqNr, returnInvoice, publishPdfDocument, publishEInvoice, returnPdfDocument, returnEInvoiceXml)

Generate Invoice 

Generate Invoice in pdf format.  Rendering of the pdf is server-side.&lt;BR&gt;If exact rendering of the pdf is required, publish the pdf in the application and use the Export Invoice method.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.InvoicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        InvoicesApi apiInstance = new InvoicesApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        Integer bookyearId = 56; // Integer | Bookyear ID
        String journalKey = "journalKey_example"; // String | Journal Key
        Integer documentSeqNr = 56; // Integer | Document Nr
        Boolean returnInvoice = true; // Boolean | return Invoice
        Boolean publishPdfDocument = true; // Boolean | publish Pdf Document
        Boolean publishEInvoice = true; // Boolean | publish eInvoice
        Boolean returnPdfDocument = true; // Boolean | return Pdf Document
        Boolean returnEInvoiceXml = true; // Boolean | return eInvoice Xml
        try {
            ExportedInvoiceResult result = apiInstance.generateInvoice(dossierId, dossierToken, bookyearId, journalKey, documentSeqNr, returnInvoice, publishPdfDocument, publishEInvoice, returnPdfDocument, returnEInvoiceXml);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InvoicesApi#generateInvoice");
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
| **returnInvoice** | **Boolean**| return Invoice | |
| **publishPdfDocument** | **Boolean**| publish Pdf Document | |
| **publishEInvoice** | **Boolean**| publish eInvoice | |
| **returnPdfDocument** | **Boolean**| return Pdf Document | |
| **returnEInvoiceXml** | **Boolean**| return eInvoice Xml | |

### Return type

[**ExportedInvoiceResult**](ExportedInvoiceResult.md)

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
| **200** | ExportedInvoice Result object returned |  -  |

<a id="getDeliveryStates"></a>
# **getDeliveryStates**
> List&lt;DocumentDeliveryState&gt; getDeliveryStates(dossierId, dossierToken, documentSelectionData)

Get invoice delivery state info

Get invoice delivery state information.  This can be useful in particular for invoices sent by peppol, since that is an asynchronous process. Be aware that for invoices sent by mail, we can of course not guarantee that a sent mail actually arrives at the intended destination.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.InvoicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        InvoicesApi apiInstance = new InvoicesApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        DocumentSelectionData documentSelectionData = new DocumentSelectionData(); // DocumentSelectionData | Delivery state report request parameters
        try {
            List<DocumentDeliveryState> result = apiInstance.getDeliveryStates(dossierId, dossierToken, documentSelectionData);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InvoicesApi#getDeliveryStates");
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
| **documentSelectionData** | [**DocumentSelectionData**](DocumentSelectionData.md)| Delivery state report request parameters | |

### Return type

[**List&lt;DocumentDeliveryState&gt;**](DocumentDeliveryState.md)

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
| **200** | Report returned |  -  |

<a id="getInvoice"></a>
# **getInvoice**
> InvoiceServiceData getInvoice(dossierId, dossierToken, bookyearId, journalKey, documentSeqNr)

Get Invoice

Accept dossier token and return invoice.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.InvoicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        InvoicesApi apiInstance = new InvoicesApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        Integer bookyearId = 56; // Integer | Bookyear ID
        String journalKey = "journalKey_example"; // String | Journal Key
        Integer documentSeqNr = 56; // Integer | Document Nr
        try {
            InvoiceServiceData result = apiInstance.getInvoice(dossierId, dossierToken, bookyearId, journalKey, documentSeqNr);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InvoicesApi#getInvoice");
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

[**InvoiceServiceData**](InvoiceServiceData.md)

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
| **404** | Invoice not found |  -  |
| **200** | Invoice returned |  -  |

<a id="getModifiedInvoices"></a>
# **getModifiedInvoices**
> List&lt;InvoiceServiceData&gt; getModifiedInvoices(dossierId, dossierToken, bookyearId, modifiedTimeStamp, journalKey)

Get modified invoices

Accept dossier token, bookyear Id, Journal Key and modifiedTimeStamp and return modified invoices.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 48&lt;BR&gt;&lt;BR&gt;This API call returns a detailed report of all modified invoices in the opened dossier.To avoid overloading the web service, it is necessary to request the data in a controlled manner.&lt;BR&gt;If no previous synchronizations have been performed, it is mandatory to first request the data per fiscal year and per journal type.It is not required to synchronize ALL fiscal years. The fiscal years can be easily retrieved with the API call GetBookyears.&lt;BR&gt;&lt;BR&gt;Parameters:&lt;ul&gt;&lt;li&gt;BookyearKey: From the list of fiscal years (keys) via GetBookyears &lt;/li&gt;&lt;li&gt;JournalKey: The journal key as a string, eg. &#39;V1&#39;, &#39;V2&#39; &lt;/li&gt;&lt;li&gt;ModifiedSince: Date since last synchronization &lt;/li&gt;&lt;/ul&gt;&lt;BR&gt;Initial situation: - no data synchronized: ModifiedSince &#x3D; 0&lt;BR&gt;GetBookyears Returns 3 fiscal years (1, 2, 3)&lt;ul&gt;&lt;li&gt;BookyearKey 1  &lt;/li&gt;&lt;ul&gt;&lt;li&gt;GetModifiedBuySellBookings for bookyearkey 1, journal Key V1, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;GetModifiedBuySellBookings for bookyearkey 1, journal Key V2, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;...&lt;/li&gt;&lt;/ul&gt;&lt;li&gt;BookyearKey 2 &lt;/li&gt;&lt;ul&gt;&lt;li&gt;GetModifiedBuySellBookings for bookyearkey 2, journal Key V1, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;GetModifiedBuySellBookings for bookyearkey 2, journal Key V2, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;...&lt;/li&gt;&lt;/ul&gt;&lt;li&gt;BookyearKey 3  &lt;/li&gt;&lt;ul&gt;&lt;li&gt;GetModifiedBuySellBookings for bookyearkey 3, journal Key V1, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;GetModifiedBuySellBookings for bookyearkey 3, journal Key V2, modifiedSince &#x3D; 0  &lt;/li&gt;&lt;li&gt;...&lt;/li&gt;&lt;/ul&gt;&lt;/ul&gt;&lt;BR&gt;So after three times a call per Journal, all data from the three fiscal years has been received.Then one can receive the incremental changes to all fiscal years by executing the call with:&lt;p&gt;BookyearKey: -1 and No JournalKey:   ModifiedSince: 2022-08-01 14:52:45.000 &lt;/p&gt;&lt;BR&gt;This will return only modified invoices since that date.

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.InvoicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        InvoicesApi apiInstance = new InvoicesApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        Integer bookyearId = 56; // Integer | Bookyear ID (can be -1)
        String modifiedTimeStamp = "2019-11-08 14:55:00.000"; // String | Modified Timestamp
        String journalKey = "journalKey_example"; // String | Journal Key
        try {
            List<InvoiceServiceData> result = apiInstance.getModifiedInvoices(dossierId, dossierToken, bookyearId, modifiedTimeStamp, journalKey);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InvoicesApi#getModifiedInvoices");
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

[**List&lt;InvoiceServiceData&gt;**](InvoiceServiceData.md)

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
| **404** | Invoices not found |  -  |
| **200** | Invoice returned |  -  |

<a id="insertInvoice"></a>
# **insertInvoice**
> insertInvoice(dossierId, dossierToken, invoiceServiceData)

Create invoice

Create new sell invoice.  Remark: To create a credit note, the total amount and the lines have to be negative.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.InvoicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        InvoicesApi apiInstance = new InvoicesApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        InvoiceServiceData invoiceServiceData = new InvoiceServiceData(); // InvoiceServiceData | Invoice object
        try {
            apiInstance.insertInvoice(dossierId, dossierToken, invoiceServiceData);
        } catch (ApiException e) {
            System.err.println("Exception when calling InvoicesApi#insertInvoice");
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
| **invoiceServiceData** | [**InvoiceServiceData**](InvoiceServiceData.md)| Invoice object | |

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
| **201** | Invoice created |  -  |

<a id="sendInvoices"></a>
# **sendInvoices**
> SendInvoiceResponse sendInvoices(dossierId, dossierToken, sendInvoiceRequest)

Generate and send Invoices 

Generate Invoices and send them using peppol if possible, by mail otherwise.  Rendering of the pdf is server-side.  Since generating the invoices is time consuming, relatively small batches of invoices should be sent. &lt;BR&gt;&lt;BR&gt;This call will try to send invoices using peppol, but in case the recipient is unknown or can not receive the document type, mail is used.&lt;BR&gt;If mail is used, unless there is a correct SPF record allowing us to send mails on behalf of the given from-address, it will be sent from a no-reply address on our domain with the reply-to address set to the given from-address.  &lt;BR&gt;If the mail recipient is a private individual only a pdf is attached, otherwise a pdf and a xml is attached.&lt;BR&gt;More information on how to create a correct SPF record can be found [here](https://www.octopus.be/nl/portaal-spf-record-aanmaken).&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.InvoicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        InvoicesApi apiInstance = new InvoicesApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        SendInvoiceRequest sendInvoiceRequest = new SendInvoiceRequest(); // SendInvoiceRequest | Send Invoice request parameters
        try {
            SendInvoiceResponse result = apiInstance.sendInvoices(dossierId, dossierToken, sendInvoiceRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InvoicesApi#sendInvoices");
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
| **sendInvoiceRequest** | [**SendInvoiceRequest**](SendInvoiceRequest.md)| Send Invoice request parameters | |

### Return type

[**SendInvoiceResponse**](SendInvoiceResponse.md)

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
| **200** | SendInvoice response returned.  Attention: this response code only means the call could be processed successfully.  It does not guarantee that all, or any, invoice was actually successfully sent.  The returned object contains the status info for all processed documents. Furthermore sending invoices is an asynchrone proces, of which the final result will be saved to the database later.  This status can be queried with the Get Delivery Status call.  (and of course it will be visible in the Octopus desktop application.  |  -  |

<a id="sendTestMail"></a>
# **sendTestMail**
> sendTestMail(dossierId, dossierToken, language, journalKey, fromAddress, toAddress)

Send test mail

Send a test mail to test sender address and mail template settings.  Mail templates can be edited in the Octopus desktop application per journal and per language.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.InvoicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        InvoicesApi apiInstance = new InvoicesApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        Integer language = 56; // Integer | Template language (0= NL, 1 = FR, 2 = EN, 3= DE)
        String journalKey = "journalKey_example"; // String | Template journal (e.g. V1) 
        String fromAddress = "fromAddress_example"; // String | Test sender address
        String toAddress = "toAddress_example"; // String | Test recipient address
        try {
            apiInstance.sendTestMail(dossierId, dossierToken, language, journalKey, fromAddress, toAddress);
        } catch (ApiException e) {
            System.err.println("Exception when calling InvoicesApi#sendTestMail");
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
| **language** | **Integer**| Template language (0&#x3D; NL, 1 &#x3D; FR, 2 &#x3D; EN, 3&#x3D; DE) | |
| **journalKey** | **String**| Template journal (e.g. V1)  | |
| **fromAddress** | **String**| Test sender address | |
| **toAddress** | **String**| Test recipient address | |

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
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **204** | Test mail sent |  -  |

<a id="updateInvoice"></a>
# **updateInvoice**
> updateInvoice(dossierId, dossierToken, invoiceServiceData)

Update invoice

Modify invoice.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 10

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.InvoicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        InvoicesApi apiInstance = new InvoicesApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        InvoiceServiceData invoiceServiceData = new InvoiceServiceData(); // InvoiceServiceData | Invoice object
        try {
            apiInstance.updateInvoice(dossierId, dossierToken, invoiceServiceData);
        } catch (ApiException e) {
            System.err.println("Exception when calling InvoicesApi#updateInvoice");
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
| **invoiceServiceData** | [**InvoiceServiceData**](InvoiceServiceData.md)| Invoice object | |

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
| **204** | Invoice updated |  -  |

<a id="uploadInvoiceAttachment"></a>
# **uploadInvoiceAttachment**
> uploadInvoiceAttachment(dossierId, dossierToken, fileName, bookyearId, journal, documentSeqNr, body)

Upload invoice attachment

Accept dossier token, document key and stream to upload.

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.InvoicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        InvoicesApi apiInstance = new InvoicesApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        String fileName = "fileName_example"; // String | Filename
        Integer bookyearId = 56; // Integer | Bookyear ID
        String journal = "journal_example"; // String | Journal
        Integer documentSeqNr = 56; // Integer | Document Nr
        File body = new File("/path/to/file"); // File | desc
        try {
            apiInstance.uploadInvoiceAttachment(dossierId, dossierToken, fileName, bookyearId, journal, documentSeqNr, body);
        } catch (ApiException e) {
            System.err.println("Exception when calling InvoicesApi#uploadInvoiceAttachment");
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
| **fileName** | **String**| Filename | |
| **bookyearId** | **Integer**| Bookyear ID | |
| **journal** | **String**| Journal | |
| **documentSeqNr** | **Integer**| Document Nr | |
| **body** | **File**| desc | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/octet-stream
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | Document uploaded successfully |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **403** | No DMS access for this dossier.  Document not uploaded |  -  |

