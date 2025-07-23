# BankApi

All URIs are relative to *https://service.inaras.be/octopus-rest-api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**addFreePaymentToPaymentList**](BankApi.md#addFreePaymentToPaymentList) | **POST** /dossiers/{dossierId}/bank/paymentlist/freepayment | Add a free payment to the payment list |
| [**addInvoiceToPaymentList**](BankApi.md#addInvoiceToPaymentList) | **POST** /dossiers/{dossierId}/bank/paymentlist | Add an invoice to the payment list |
| [**addPaymentToEnveloppe**](BankApi.md#addPaymentToEnveloppe) | **POST** /dossiers/{dossierId}/bank/enveloppes/{enveloppeKeyId}/add | Add a payment to an existing envelope |
| [**exportEnveloppe**](BankApi.md#exportEnveloppe) | **POST** /dossiers/{dossierId}/bank/enveloppes/{enveloppeKeyId}/export | Export payments from an existing envelope |
| [**getEnveloppeContent**](BankApi.md#getEnveloppeContent) | **GET** /dossiers/{dossierId}/bank/enveloppes/{enveloppeKeyId} | Retrieve the content of an envelope |
| [**getEnveloppes**](BankApi.md#getEnveloppes) | **GET** /dossiers/{dossierId}/bank/enveloppes | Retrieve all envelopes |
| [**getPaymentList**](BankApi.md#getPaymentList) | **GET** /dossiers/{dossierId}/bank/paymentlist | Retrieve the payment list |
| [**getUnbalancedInvoices**](BankApi.md#getUnbalancedInvoices) | **GET** /dossiers/{dossierId}/bank/invoices | Retrieve a list of unbalanced invoices |
| [**insertEnveloppe**](BankApi.md#insertEnveloppe) | **POST** /dossiers/{dossierId}/bank/enveloppes | Create a new envelope |
| [**removeEnveloppe**](BankApi.md#removeEnveloppe) | **DELETE** /dossiers/{dossierId}/bank/enveloppes/{enveloppeKeyId} | Remove an existing envelope |
| [**removePaymentFromEnveloppe**](BankApi.md#removePaymentFromEnveloppe) | **POST** /dossiers/{dossierId}/bank/enveloppes/{enveloppeKeyId}/remove | Remove a payment from an existing envelope |
| [**removePaymentFromPaymentList**](BankApi.md#removePaymentFromPaymentList) | **DELETE** /dossiers/{dossierId}/bank/paymentlist/{paymentListKeyId} | Remove a payment from the payment list.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400 |
| [**updateEnveloppe**](BankApi.md#updateEnveloppe) | **PUT** /dossiers/{dossierId}/bank/enveloppes/{enveloppeKeyId} | Update an existing envelope |


<a id="addFreePaymentToPaymentList"></a>
# **addFreePaymentToPaymentList**
> BankPaymentServiceData addFreePaymentToPaymentList(dossierId, dossierToken, addFreePaymentRequest)

Add a free payment to the payment list

Create a new entry in the payment list based on data provided by the user.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BankApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BankApi apiInstance = new BankApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        AddFreePaymentRequest addFreePaymentRequest = new AddFreePaymentRequest(); // AddFreePaymentRequest | Payment to add to payment list
        try {
            BankPaymentServiceData result = apiInstance.addFreePaymentToPaymentList(dossierId, dossierToken, addFreePaymentRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BankApi#addFreePaymentToPaymentList");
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
| **addFreePaymentRequest** | [**AddFreePaymentRequest**](AddFreePaymentRequest.md)| Payment to add to payment list | |

### Return type

[**BankPaymentServiceData**](BankPaymentServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **200** | Newly added payment |  -  |

<a id="addInvoiceToPaymentList"></a>
# **addInvoiceToPaymentList**
> BankPaymentServiceData addInvoiceToPaymentList(dossierId, dossierToken, bankDocumentServiceData, amount, reference, iban, bic)

Add an invoice to the payment list

Create a new entry in the payment list based on an unbalanced invoice. The amount can differ from the invoice amount, but should be smaller than the open invoice amount. It is also possible to define a different reference.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BankApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BankApi apiInstance = new BankApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        BankDocumentServiceData bankDocumentServiceData = new BankDocumentServiceData(); // BankDocumentServiceData | Invoice to add to payment list (only used to identify the invoice)
        Double amount = 3.4D; // Double | Payable amount (must be positive and smaller than or equal to the invoice amount)
        String reference = "reference_example"; // String | Reference
        String iban = "iban_example"; // String | IBAN
        String bic = "bic_example"; // String | BIC (only used if IBAN is provided)
        try {
            BankPaymentServiceData result = apiInstance.addInvoiceToPaymentList(dossierId, dossierToken, bankDocumentServiceData, amount, reference, iban, bic);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BankApi#addInvoiceToPaymentList");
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
| **bankDocumentServiceData** | [**BankDocumentServiceData**](BankDocumentServiceData.md)| Invoice to add to payment list (only used to identify the invoice) | |
| **amount** | **Double**| Payable amount (must be positive and smaller than or equal to the invoice amount) | [optional] |
| **reference** | **String**| Reference | [optional] |
| **iban** | **String**| IBAN | [optional] |
| **bic** | **String**| BIC (only used if IBAN is provided) | [optional] |

### Return type

[**BankPaymentServiceData**](BankPaymentServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **200** | Newly added payment |  -  |

<a id="addPaymentToEnveloppe"></a>
# **addPaymentToEnveloppe**
> EnveloppeServiceData addPaymentToEnveloppe(dossierId, dossierToken, enveloppeKeyId, bankPaymentServiceData)

Add a payment to an existing envelope

Accept dossier token. Add payment to an envelope.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BankApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BankApi apiInstance = new BankApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        Integer enveloppeKeyId = 56; // Integer | Enveloppe Key ID
        BankPaymentServiceData bankPaymentServiceData = new BankPaymentServiceData(); // BankPaymentServiceData | Payment
        try {
            EnveloppeServiceData result = apiInstance.addPaymentToEnveloppe(dossierId, dossierToken, enveloppeKeyId, bankPaymentServiceData);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BankApi#addPaymentToEnveloppe");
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
| **enveloppeKeyId** | **Integer**| Enveloppe Key ID | |
| **bankPaymentServiceData** | [**BankPaymentServiceData**](BankPaymentServiceData.md)| Payment | |

### Return type

[**EnveloppeServiceData**](EnveloppeServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **200** | Updated envelope |  -  |

<a id="exportEnveloppe"></a>
# **exportEnveloppe**
> File exportEnveloppe(dossierId, dossierToken, enveloppeKeyId, exportEnveloppeRequest)

Export payments from an existing envelope

Accept dossier token. Export payments from an envelope to xml file

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BankApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BankApi apiInstance = new BankApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        Integer enveloppeKeyId = 56; // Integer | Enveloppe Key ID
        ExportEnveloppeRequest exportEnveloppeRequest = new ExportEnveloppeRequest(); // ExportEnveloppeRequest | Export Request
        try {
            File result = apiInstance.exportEnveloppe(dossierId, dossierToken, enveloppeKeyId, exportEnveloppeRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BankApi#exportEnveloppe");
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
| **enveloppeKeyId** | **Integer**| Enveloppe Key ID | |
| **exportEnveloppeRequest** | [**ExportEnveloppeRequest**](ExportEnveloppeRequest.md)| Export Request | |

### Return type

[**File**](File.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/octet-stream

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **200** | Payment file |  -  |

<a id="getEnveloppeContent"></a>
# **getEnveloppeContent**
> List&lt;BankPaymentServiceData&gt; getEnveloppeContent(dossierId, dossierToken, enveloppeKeyId)

Retrieve the content of an envelope

Accept dossier token and envelope key and return the payments contained in the envelope.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 48

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BankApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BankApi apiInstance = new BankApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        Integer enveloppeKeyId = 56; // Integer | Enveloppe Key ID
        try {
            List<BankPaymentServiceData> result = apiInstance.getEnveloppeContent(dossierId, dossierToken, enveloppeKeyId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BankApi#getEnveloppeContent");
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
| **enveloppeKeyId** | **Integer**| Enveloppe Key ID | |

### Return type

[**List&lt;BankPaymentServiceData&gt;**](BankPaymentServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **200** | Payments |  -  |

<a id="getEnveloppes"></a>
# **getEnveloppes**
> List&lt;EnveloppeServiceData&gt; getEnveloppes(dossierId, dossierToken)

Retrieve all envelopes

Accept dossier token and return list of envelopes.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 48

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BankApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BankApi apiInstance = new BankApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        try {
            List<EnveloppeServiceData> result = apiInstance.getEnveloppes(dossierId, dossierToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BankApi#getEnveloppes");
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

[**List&lt;EnveloppeServiceData&gt;**](EnveloppeServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **200** | Envelopes |  -  |

<a id="getPaymentList"></a>
# **getPaymentList**
> List&lt;BankPaymentServiceData&gt; getPaymentList(dossierId, dossierToken)

Retrieve the payment list

Accept dossier token and return payment list.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 48

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BankApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BankApi apiInstance = new BankApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        try {
            List<BankPaymentServiceData> result = apiInstance.getPaymentList(dossierId, dossierToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BankApi#getPaymentList");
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

[**List&lt;BankPaymentServiceData&gt;**](BankPaymentServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **200** | Payment list |  -  |

<a id="getUnbalancedInvoices"></a>
# **getUnbalancedInvoices**
> List&lt;BankDocumentServiceData&gt; getUnbalancedInvoices(dossierId, dossierToken)

Retrieve a list of unbalanced invoices

Accept dossier token and return unbalanced invoices.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 48

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BankApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BankApi apiInstance = new BankApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        try {
            List<BankDocumentServiceData> result = apiInstance.getUnbalancedInvoices(dossierId, dossierToken);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BankApi#getUnbalancedInvoices");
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

[**List&lt;BankDocumentServiceData&gt;**](BankDocumentServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **200** | Unbalanced invoices array returned |  -  |

<a id="insertEnveloppe"></a>
# **insertEnveloppe**
> EnveloppeServiceData insertEnveloppe(dossierId, dossierToken, newEnveloppeRequest)

Create a new envelope

Accept dossier token and create a new envelope.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BankApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BankApi apiInstance = new BankApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        NewEnveloppeRequest newEnveloppeRequest = new NewEnveloppeRequest(); // NewEnveloppeRequest | Request data for the new enveloppe
        try {
            EnveloppeServiceData result = apiInstance.insertEnveloppe(dossierId, dossierToken, newEnveloppeRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BankApi#insertEnveloppe");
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
| **newEnveloppeRequest** | [**NewEnveloppeRequest**](NewEnveloppeRequest.md)| Request data for the new enveloppe | |

### Return type

[**EnveloppeServiceData**](EnveloppeServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **200** | Enveloppe |  -  |

<a id="removeEnveloppe"></a>
# **removeEnveloppe**
> removeEnveloppe(dossierId, dossierToken, enveloppeKeyId)

Remove an existing envelope

Accept dossier token and remove an existing envelope.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BankApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BankApi apiInstance = new BankApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        Integer enveloppeKeyId = 56; // Integer | Enveloppe Key ID
        try {
            apiInstance.removeEnveloppe(dossierId, dossierToken, enveloppeKeyId);
        } catch (ApiException e) {
            System.err.println("Exception when calling BankApi#removeEnveloppe");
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
| **enveloppeKeyId** | **Integer**| Enveloppe Key ID | |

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
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **204** | Envelope deleted successfully |  -  |

<a id="removePaymentFromEnveloppe"></a>
# **removePaymentFromEnveloppe**
> EnveloppeServiceData removePaymentFromEnveloppe(dossierId, dossierToken, enveloppeKeyId, bankPaymentServiceData)

Remove a payment from an existing envelope

Accept dossier token. Remove payment from an envelope.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BankApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BankApi apiInstance = new BankApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        Integer enveloppeKeyId = 56; // Integer | Enveloppe Key ID
        BankPaymentServiceData bankPaymentServiceData = new BankPaymentServiceData(); // BankPaymentServiceData | Payment
        try {
            EnveloppeServiceData result = apiInstance.removePaymentFromEnveloppe(dossierId, dossierToken, enveloppeKeyId, bankPaymentServiceData);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BankApi#removePaymentFromEnveloppe");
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
| **enveloppeKeyId** | **Integer**| Enveloppe Key ID | |
| **bankPaymentServiceData** | [**BankPaymentServiceData**](BankPaymentServiceData.md)| Payment | |

### Return type

[**EnveloppeServiceData**](EnveloppeServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **200** | Updated envelope |  -  |

<a id="removePaymentFromPaymentList"></a>
# **removePaymentFromPaymentList**
> removePaymentFromPaymentList(dossierId, dossierToken, paymentListKeyId)

Remove a payment from the payment list.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BankApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BankApi apiInstance = new BankApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        Integer paymentListKeyId = 56; // Integer | Payment list key
        try {
            apiInstance.removePaymentFromPaymentList(dossierId, dossierToken, paymentListKeyId);
        } catch (ApiException e) {
            System.err.println("Exception when calling BankApi#removePaymentFromPaymentList");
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
| **paymentListKeyId** | **Integer**| Payment list key | |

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
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **204** | Payment deleted successfully |  -  |

<a id="updateEnveloppe"></a>
# **updateEnveloppe**
> EnveloppeServiceData updateEnveloppe(dossierId, dossierToken, enveloppeKeyId, updateEnveloppeRequest)

Update an existing envelope

Accept dossier token and update an existing envelope.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.BankApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        BankApi apiInstance = new BankApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        Integer enveloppeKeyId = 56; // Integer | Enveloppe Key ID
        UpdateEnveloppeRequest updateEnveloppeRequest = new UpdateEnveloppeRequest(); // UpdateEnveloppeRequest | Data to update in the enveloppe
        try {
            EnveloppeServiceData result = apiInstance.updateEnveloppe(dossierId, dossierToken, enveloppeKeyId, updateEnveloppeRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BankApi#updateEnveloppe");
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
| **enveloppeKeyId** | **Integer**| Enveloppe Key ID | |
| **updateEnveloppeRequest** | [**UpdateEnveloppeRequest**](UpdateEnveloppeRequest.md)| Data to update in the enveloppe | |

### Return type

[**EnveloppeServiceData**](EnveloppeServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **401** | Invalid or expired token presented, unauthorized |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **200** | Updated envelope |  -  |

