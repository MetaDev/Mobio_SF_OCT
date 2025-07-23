

# BookyearUpdateRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**bookyearKey** | [**BookyearKey**](BookyearKey.md) |  |  |
|**names** | [**List&lt;LocalizedString&gt;**](LocalizedString.md) | Localized description of the bookyear |  [optional] |
|**bookingPeriodType** | [**BookingPeriodTypeEnum**](#BookingPeriodTypeEnum) | Booking period type |  [optional] |
|**fromDate** | **LocalDate** | Bookyear start date (Can only be changed for the first year |  [optional] |
|**toDate** | **LocalDate** | Bookyear end date (can only be changed for the last year |  [optional] |
|**proRataTemporis** | **Boolean** | Indicates if &#39;pro rata temporis&#39; is to be used for depreciations |  [optional] |
|**deprecationFullBookyear** | **Boolean** | Indicates if depreciations are calculated over the complete bookyear |  [optional] |
|**declarantType** | [**DeclarantTypeEnum**](#DeclarantTypeEnum) | VAT declarant type (allowed values: MONTHLY, QUARTERLY, YEARLY) |  [optional] |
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



