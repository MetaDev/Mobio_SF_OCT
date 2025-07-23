

# DeliveryNoteServiceData


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**bookyearKey** | [**BookyearKey**](BookyearKey.md) |  |  |
|**journalKey** | **String** | Key identification of the journal ( L - journals ) |  |
|**documentSequenceNr** | **Integer** | Key identification of the document number |  |
|**bookyearPeriodeNr** | **Integer** | Key identification of  the bookyear period |  |
|**documentDate** | **LocalDate** | Document date |  |
|**expiryDate** | **LocalDate** | Expiry Date |  |
|**currencyCode** | **String** | Currency code |  |
|**exchangeRate** | **Double** | Exchange Rate |  |
|**relationIdentificationServiceData** | [**RelationIdentificationServiceData**](RelationIdentificationServiceData.md) |  |  |
|**comment** | **String** | Comment |  [optional] |
|**reference** | **String** | Reference |  [optional] |
|**financialDiscount** | **Double** | Financial discount amount |  [optional] |
|**customFieldValueList** | [**List&lt;CustomFieldValueServiceData&gt;**](CustomFieldValueServiceData.md) | List of Custom Field Value Data |  [optional] |
|**deliveryNoteLines** | [**List&lt;DeliveryNoteLineServiceData&gt;**](DeliveryNoteLineServiceData.md) | Delivery note lines |  [optional] |



