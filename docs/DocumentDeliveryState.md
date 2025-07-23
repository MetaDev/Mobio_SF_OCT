

# DocumentDeliveryState


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**documentKey** | [**DocumentKeyServiceData**](DocumentKeyServiceData.md) |  |  [optional] |
|**deliveryState** | [**DeliveryStateEnum**](#DeliveryStateEnum) |  |  [optional] |
|**comment** | **String** |  |  [optional] |
|**deliveryDateTime** | **OffsetDateTime** |  |  [optional] |



## Enum: DeliveryStateEnum

| Name | Value |
|---- | -----|
| NONE | &quot;NONE&quot; |
| ERROR | &quot;ERROR&quot; |
| EXPORTED | &quot;EXPORTED&quot; |
| PRINTED | &quot;PRINTED&quot; |
| EMAILED | &quot;EMAILED&quot; |
| PRINTED_AND_EMAILED | &quot;PRINTED_AND_EMAILED&quot; |
| PUBLISHED | &quot;PUBLISHED&quot; |
| PEPPOL_SENDING_IN_PROGRESS | &quot;PEPPOL_SENDING_IN_PROGRESS&quot; |
| PEPPOL_SEND_OK | &quot;PEPPOL_SEND_OK&quot; |
| PEPPOL_SEND_FAILED | &quot;PEPPOL_SEND_FAILED&quot; |



