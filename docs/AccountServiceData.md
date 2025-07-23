

# AccountServiceData


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**accountKey** | [**AccountKey**](AccountKey.md) |  |  |
|**description** | [**StringServiceData**](StringServiceData.md) |  |  [optional] |
|**vatRecupPercentage** | **Double** | The VAT recuperation percentage of this account |  [optional] |
|**fiscProfessionalPercentage** | **Double** | The fiscal professional percentage of this account |  [optional] |
|**fiscRecupPercentage** | **Double** | The fiscal recuperation percentage of this account |  [optional] |
|**purchaseVatCode** | **String** | Purchase VAT code |  [optional] [readonly] |
|**salesVatCode** | **String** | Sales VAT code |  [optional] [readonly] |
|**costCentreType** | **Integer** | Integer indicating if booking on this account requires a cost centre&lt;ul&gt;&lt;li&gt;Value 0 : No cost centre required&lt;/li&gt;&lt;li&gt;Value 1 : Cost Centre Mandatory&lt;/li&gt;&lt;li&gt;Value 2 : Cost Centre Not Mandatory&lt;/li&gt;&lt;/ul&gt;The value can only be changed through the application |  [optional] [readonly] |
|**defaultCostCentreKey** | [**CostCentreKey**](CostCentreKey.md) |  |  [optional] |



