

# AddFreePaymentRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**relationKey** | [**RelationKey**](RelationKey.md) |  |  |
|**date** | **OffsetDateTime** | Document date |  |
|**payDate** | **OffsetDateTime** | Payment date |  |
|**account** | [**AccountKey**](AccountKey.md) |  |  [optional] |
|**iban** | **String** | IBAN account number |  |
|**bic** | **String** | BIC code |  [optional] |
|**amount** | **Double** | Amount to be paid |  |
|**reference** | **String** | Reference to be added to the payment |  |



