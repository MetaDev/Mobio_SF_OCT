# RelationsApi

All URIs are relative to *https://service.inaras.be/octopus-rest-api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getModifiedRelations**](RelationsApi.md#getModifiedRelations) | **GET** /dossiers/{dossierId}/relations/modified | Get Modified Relations |
| [**getRelations**](RelationsApi.md#getRelations) | **GET** /dossiers/{dossierId}/relations | Get Relations |
| [**insertUpdateRelation**](RelationsApi.md#insertUpdateRelation) | **PUT** /dossiers/{dossierId}/relations | Modify or create Relation |


<a id="getModifiedRelations"></a>
# **getModifiedRelations**
> SyncRelations getModifiedRelations(dossierId, dossierToken, modifiedTimeStamp)

Get Modified Relations

Accept dossier token, modified Timestamp and return modified/deleted Relations (Syncrelations).&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 48

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.RelationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        RelationsApi apiInstance = new RelationsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        String modifiedTimeStamp = "2020-02-08 14:55:00.000"; // String | modifiedTimeStamp
        try {
            SyncRelations result = apiInstance.getModifiedRelations(dossierId, dossierToken, modifiedTimeStamp);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling RelationsApi#getModifiedRelations");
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
| **modifiedTimeStamp** | **String**| modifiedTimeStamp | [optional] |

### Return type

[**SyncRelations**](SyncRelations.md)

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
| **404** | No modified relations found |  -  |
| **200** | Modified/deleted Relation arrays returned |  -  |

<a id="getRelations"></a>
# **getRelations**
> List&lt;RelationServiceData&gt; getRelations(dossierId, dossierToken, relationId, extRelationId, name, vatNr)

Get Relations

Accept dossier token and return active Relations.  If one or more of the optional search parameters are provided, all relations that meet one or more of these conditions will be returned whether they are active or not.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: &lt;li&gt; without search parameters:2&lt;/li&gt;&lt;li&gt; with search parameters:400&lt;/li&gt;

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.RelationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        RelationsApi apiInstance = new RelationsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        Integer relationId = 56; // Integer | relation ID
        Integer extRelationId = 56; // Integer | External relation ID
        String name = "name_example"; // String | relation name
        String vatNr = "vatNr_example"; // String | VAT Nr
        try {
            List<RelationServiceData> result = apiInstance.getRelations(dossierId, dossierToken, relationId, extRelationId, name, vatNr);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling RelationsApi#getRelations");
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
| **relationId** | **Integer**| relation ID | [optional] |
| **extRelationId** | **Integer**| External relation ID | [optional] |
| **name** | **String**| relation name | [optional] |
| **vatNr** | **String**| VAT Nr | [optional] |

### Return type

[**List&lt;RelationServiceData&gt;**](RelationServiceData.md)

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
| **404** | No relations found |  -  |
| **200** | Relation array returned |  -  |

<a id="insertUpdateRelation"></a>
# **insertUpdateRelation**
> RelationServiceData insertUpdateRelation(dossierId, dossierToken, relationServiceData)

Modify or create Relation

Accept dossiertoken and relation object, return status.  Since Octopus is leading for the relation key, RelationKey can be omitted when creating a new relation.  If RelationKey or ExternRelationId is present, the relation will be searched first, and if found the new relation will be merged into the existing one.  If the relation was not found a new one will be created with a new key.&lt;BR&gt;&lt;BR&gt;Maximum allowed calls per day: 400

### Example

```java
// Import classes:

import io.swagger.client.ApiClient;
import io.swagger.client.ApiException;
import io.swagger.client.Configuration;
import api.io.swagger.client.RelationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://service.inaras.be/octopus-rest-api/v1");

        RelationsApi apiInstance = new RelationsApi(defaultClient);
        Integer dossierId = 56; // Integer | Dossier ID
        String dossierToken = "dossierToken_example"; // String | dossierToken
        RelationServiceData relationServiceData = new RelationServiceData(); // RelationServiceData | relation Object
        try {
            RelationServiceData result = apiInstance.insertUpdateRelation(dossierId, dossierToken, relationServiceData);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling RelationsApi#insertUpdateRelation");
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
| **relationServiceData** | [**RelationServiceData**](RelationServiceData.md)| relation Object | |

### Return type

[**RelationServiceData**](RelationServiceData.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Relation created |  -  |
| **204** | Relation updated |  -  |
| **400** | Invalid or missing parameters passed |  -  |
| **401** | Invalid or expired token presented, unauthorized |  -  |

