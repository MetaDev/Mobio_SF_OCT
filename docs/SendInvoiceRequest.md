

# SendInvoiceRequest

Send sell invoice request data

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**bookyearKey** | [**BookyearKey**](BookyearKey.md) |  |  |
|**journal** | **String** | Journal Identification |  |
|**documentSequenceNr** | **Integer** | (From) Document sequence Nr |  |
|**toDocumentSequenceNr** | **Integer** | To document sequence Nr |  |
|**fromMailAddress** | **String** | The sender mail address.  Attention: if no valid SPF record is found for the sender&#39;s domain, the invoice will be sent from noreply@octopus.be and the from address will be used as reply-to address. A valid SPF record includes _spf.octopus.be. Be aware: no duplicate records are allowed !  If a duplicate record exists, the SPF will be considered invalid. |  |
|**ccMailAddress** | **String** |  |  [optional] |
|**bccMailAddress** | **String** |  |  [optional] |
|**excludeOctopusPdf** | **Boolean** | If this boolean is set Octopus will not generate a pdf of the invoice.  If used in combination with invoice attachments a custom invoice layout can be used : if a pdf attachment exists, it wil be embedded in the ubl. |  [optional] |



