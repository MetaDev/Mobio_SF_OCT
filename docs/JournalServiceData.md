

# JournalServiceData


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**bookyearKey** | [**BookyearKey**](BookyearKey.md) |  |  |
|**journalKey** | **String** | Key for the journal |  |
|**name** | **String** | Description of the journal |  |
|**closed** | **Boolean** | Check if the journal is closed |  |
|**currencyCode** | **String** | Currency code of the journal |  [optional] |
|**lastBookedDocumentNr** | **Integer** | Last booked document number in this journal |  [optional] |
|**protectedPeriod** | **Integer** | Bookyear period indicating until when this journal is protected |  [optional] |
|**closedPeriod** | **Integer** | Bookyear period from when this journal is closed |  [optional] |
|**insertionType** | **Integer** | Specifies the current type of insertion. This is only relevant for sale journals.&lt;ul&gt;&lt;li&gt; Value 1 : Bookings&lt;/li&gt;&lt;li&gt; Value 2 : Invoices VAT exclusive&lt;/li&gt;&lt;li&gt; Value 3 : Invoices VAT inclusive&lt;/li&gt;&lt;li&gt; Value 4 : Delivery Notes VAT exclusive&lt;/li&gt;&lt;li&gt; Value 5 : Delivery Notes VAT inclusive&lt;/li&gt;&lt;/ul&gt; |  [optional] |
|**customFieldList** | [**List&lt;CustomFieldKey&gt;**](CustomFieldKey.md) |  |  [optional] |
|**customFieldLineList** | [**List&lt;CustomFieldKey&gt;**](CustomFieldKey.md) |  |  [optional] |



