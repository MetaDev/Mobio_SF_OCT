

# BookyearInsertRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**names** | [**List&lt;LocalizedString&gt;**](LocalizedString.md) | Localized description of the bookyear |  |
|**bookingPeriodType** | [**BookingPeriodTypeEnum**](#BookingPeriodTypeEnum) | Booking period type |  |
|**fromDate** | **LocalDate** | Bookyear start date |  |
|**toDate** | **LocalDate** | Bookyear end date |  |
|**proRataTemporis** | **Boolean** | Indicates if &#39;pro rata temporis&#39; is to be used for depreciations |  |
|**deprecationFullBookyear** | **Boolean** | Indicates if depreciations are calculated over the complete bookyear |  [optional] |
|**declarantType** | [**DeclarantTypeEnum**](#DeclarantTypeEnum) | VAT declarant type (allowed values: MONTHLY, QUARTERLY, YEARLY) |  |
|**activateDbaNp** | **Boolean** | Automatically apply allocation of professional fees on purchase entries |  [optional] |
|**activateDfbNp** | **Boolean** | Automatically apply the professional share of costs upon entry in financial or various operations journals |  [optional] |
|**declarantIntrastatReceiver** | **Boolean** | Intrastat declarant receiver - purchase |  [optional] |
|**declarantIntrastatSender** | **Boolean** | Intrastat declarant sender - sales |  [optional] |
|**visibleFiscalControl** | **Boolean** | Bookyear is visible on fiscal control listings |  [optional] |



## Enum: BookingPeriodTypeEnum

| Name | Value |
|---- | -----|
| MONTH | &quot;MONTH&quot; |
| QUARTER | &quot;QUARTER&quot; |
| YEAR | &quot;YEAR&quot; |



## Enum: DeclarantTypeEnum

| Name | Value |
|---- | -----|
| UNKNOWN | &quot;UNKNOWN&quot; |
| MONTHLY | &quot;MONTHLY&quot; |
| QUARTERLY | &quot;QUARTERLY&quot; |
| YEARLY | &quot;YEARLY&quot; |



