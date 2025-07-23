

# InvoiceServiceData


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**bookyearKey** | [**BookyearKey**](BookyearKey.md) |  |  |
|**journalKey** | **String** | Identification of the journal ( V - journals )  |  |
|**documentSequenceNr** | **Integer** | Identification of the document number |  |
|**bookyearPeriodeNr** | **Integer** | Identification of the bookyear period |  |
|**documentDate** | **LocalDate** | Document date |  |
|**expiryDate** | **LocalDate** | Expiry Date |  |
|**currencyCode** | **String** | Currency code |  |
|**exchangeRate** | **Double** | Exchange Rate |  |
|**relationIdentificationServiceData** | [**RelationIdentificationServiceData**](RelationIdentificationServiceData.md) |  |  |
|**comment** | **String** | comment |  [optional] |
|**orderReference** | **String** | order reference |  [optional] |
|**reference** | **String** | Reference |  [optional] |
|**financialDiscount** | **Double** | Financial discount amount |  [optional] |
|**customFieldValueList** | [**List&lt;CustomFieldValueServiceData&gt;**](CustomFieldValueServiceData.md) | List of Custom Field Value Data |  [optional] |
|**invoiceLines** | [**List&lt;InvoiceLineServiceData&gt;**](InvoiceLineServiceData.md) | Invoice lines |  [optional] |



