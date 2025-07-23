

# FinancialDiversBookingLineServiceData

Financial booking lines

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | **String** | Type of the booking line ( \&quot;A\&quot; &#x3D; Account , \&quot;C\&quot; &#x3D; Client , \&quot;S\&quot; &#x3D; Supplier |  |
|**accountKey** | **Integer** | In case type is account, identification of the account |  [optional] |
|**externalRelationId** | **Integer** | In case type is client or supplier, identification of the relation using external Relation Id |  [optional] |
|**relationId** | **Integer** | In case type is client or supplier, identification of the relation using Relation Id |  [optional] |
|**reference** | **String** | Reference |  [optional] |
|**amount** | **Double** | Amount |  |
|**costCentreKey** | [**CostCentreKey**](CostCentreKey.md) |  |  [optional] |
|**codaInfo** | [**CodaLineServiceData**](CodaLineServiceData.md) |  |  [optional] |



