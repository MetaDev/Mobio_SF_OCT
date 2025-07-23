

# BookyearDetailServiceData


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**bookyearKey** | [**BookyearKey**](BookyearKey.md) |  |  |
|**names** | [**List&lt;LocalizedString&gt;**](LocalizedString.md) | Localized description of the bookyear |  |
|**bookingPeriodType** | [**BookingPeriodTypeEnum**](#BookingPeriodTypeEnum) | Booking period type |  |
|**fromDate** | **LocalDate** | Bookyear start date |  |
|**toDate** | **LocalDate** | Bookyear end date |  |
|**closed** | **Boolean** | Indicates if the bookyear is closed |  |
|**proRataTemporis** | **Boolean** | Indicates if &#39;pro rata temporis&#39; is to be used for depreciations |  |
|**deprecationFullBookyear** | **Boolean** | Indicates if depreciations are calculated over the complete bookyear |  |
|**declarantType** | [**DeclarantTypeEnum**](#DeclarantTypeEnum) | VAT declarant type |  |
|**activateDbaNp** | **Boolean** | Automatically apply allocation of professional fees on purchase entries |  |
|**activateDfbNp** | **Boolean** | Automatically apply the professional share of costs upon entry in financial or various operations journals |  |
|**declarantIntrastatReceiver** | **Boolean** | Intrastat declarant receiver - purchase |  |
|**declarantIntrastatSender** | **Boolean** | Intrastat declarant sender - sales |  |
|**visibleFiscalControl** | **Boolean** | Bookyear is visible on fiscal control listings |  |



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



