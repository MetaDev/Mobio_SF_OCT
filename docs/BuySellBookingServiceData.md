

# BuySellBookingServiceData


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**bookyearKey** | [**BookyearKey**](BookyearKey.md) |  |  |
|**journalKey** | **String** | Journal Identification |  |
|**documentSequenceNr** | **Integer** | Document number identification |  |
|**relationIdentificationServiceData** | [**RelationIdentificationServiceData**](RelationIdentificationServiceData.md) |  |  |
|**bookyearPeriodeNr** | **Integer** | Bookyear Period identification |  |
|**documentDate** | **LocalDate** | Document Date |  |
|**expiryDate** | **LocalDate** | Expiry Date |  |
|**comment** | **String** | Comment |  [optional] |
|**orderReference** | **String** | Order Reference |  [optional] |
|**reference** | **String** | Reference |  [optional] |
|**amount** | **Double** | Total booking amount |  |
|**currencyCode** | **String** | Currency Code |  |
|**exchangeRate** | **Double** | Exchange Rate |  |
|**bookingLines** | [**List&lt;BuySellBookingLineServiceData&gt;**](BuySellBookingLineServiceData.md) | Booking Lines |  [optional] |
|**paymentMethod** | **Integer** | Type of payment : &lt;ul&gt;&lt;li&gt;Value 0 : Unknown&lt;/li&gt;&lt;li&gt;Value 1 : Bank Transfer&lt;/li&gt;&lt;li&gt;Value 2 : Cash&lt;/li&gt;&lt;li&gt;Value 3 : Creditcard&lt;/li&gt;&lt;li&gt;Value 4 : Domiciliering (Direct Debit)&lt;/li&gt;&lt;li&gt;Value 5 : Online&lt;/li&gt;&lt;li&gt;Value 6 : Private&lt;/li&gt;&lt;li&gt;Value 7 : RC&lt;/li&gt;&lt;li&gt;Value 8 : Debetcard&lt;/li&gt;&lt;li&gt;Value 9 : Visa&lt;/li&gt;&lt;li&gt;Value 10 : Mastercard&lt;/li&gt;&lt;li&gt;Value 11 : For approval&lt;/li&gt;&lt;li&gt;Value 12 : Blocked&lt;/li&gt;&lt;li&gt;Value 13 : Other&lt;/li&gt;&lt;/ul&gt; |  [optional] |



