

# InvoicingServiceData

Invoice data defines which fields must be shown on the invoice

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**unitPriceScale** | [**UnitPriceScaleEnum**](#UnitPriceScaleEnum) |  |  [optional] |
|**showProduct** | **Boolean** |  |  [optional] |
|**showDescription** | **Boolean** |  |  [optional] |
|**showCostCentre** | **Boolean** |  |  [optional] |
|**showCount** | **Boolean** |  |  [optional] |
|**showUnit** | **Boolean** |  |  [optional] |
|**showUnitPrice** | **Boolean** |  |  [optional] |
|**showDiscount** | **Boolean** |  |  [optional] |
|**showVatCode** | **Boolean** |  |  [optional] |
|**showTotal** | **Boolean** |  |  [optional] |
|**customFieldInvoiceList** | [**List&lt;CustomFieldKey&gt;**](CustomFieldKey.md) |  |  [optional] |
|**customFieldLineList** | [**List&lt;CustomFieldKey&gt;**](CustomFieldKey.md) |  |  [optional] |



## Enum: UnitPriceScaleEnum

| Name | Value |
|---- | -----|
| TWO | &quot;TWO&quot; |
| FOUR | &quot;FOUR&quot; |



