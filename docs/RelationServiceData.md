

# RelationServiceData


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**relationIdentificationServiceData** | [**RelationIdentificationServiceData**](RelationIdentificationServiceData.md) |  |  |
|**name** | **String** | Relation Name |  [optional] |
|**firstName** | **String** | Relation first name |  [optional] |
|**client** | **Boolean** | boolean indicating if this relation is a client |  [optional] |
|**defaultBookingAccountClient** | **Integer** | Default booking account related to this client |  [optional] |
|**supplier** | **Boolean** | boolean indicating if this relation is a supplier |  [optional] |
|**defaultBookingAccountSupplier** | **Integer** | Default booking account related to this supplier |  [optional] |
|**streetAndNr** | **String** | Street and nr |  [optional] |
|**postalCode** | **String** | Postal Code |  [optional] |
|**city** | **String** | City |  [optional] |
|**country** | **String** | Country Code. Allowable values: BE , NL , DE , GB , .. |  [optional] |
|**deliveryStreetAndNr** | **String** | Delivery Street and nr |  [optional] |
|**deliveryPostalCode** | **String** | Delivery Postal Code |  [optional] |
|**deliveryCity** | **String** | Delivery City |  [optional] |
|**deliveryCountry** | **String** | Delivery Country Code. Allowable values: BE , NL , DE , GB , .. |  [optional] |
|**telephone** | **String** | Telephone |  [optional] |
|**email** | **String** | Email |  [optional] |
|**fax** | **String** | Fax number |  [optional] |
|**mobile** | **String** | Mobile number |  [optional] |
|**url** | **String** | Url |  [optional] |
|**bankAccountNr** | **String** | Bank account nr (National Standard) |  [optional] |
|**ibanAccountNr** | **String** | Bank account nr ( IBAN standard ) |  [optional] |
|**bicCode** | **String** | BIC code |  [optional] |
|**financialDiscount** | **Boolean** | Financial Discount granted |  [optional] |
|**profession** | **String** | Profession |  [optional] |
|**contactPerson** | **String** | Contact person |  [optional] |
|**corporationType** | **Integer** | Corporation Type&lt;ul&gt;&lt;li&gt;0 : NP&lt;/li&gt;&lt;li&gt;1 : NV&lt;/li&gt;&lt;li&gt;2 : BVBA&lt;/li&gt;&lt;li&gt;3 : CVBA&lt;/li&gt;&lt;li&gt;4 : CVOA&lt;/li&gt;&lt;li&gt;5 : Comm. V&lt;/li&gt;&lt;li&gt;6 : Comm. VA&lt;/li&gt;&lt;li&gt;7 : VOF&lt;/li&gt;&lt;li&gt;8 : VZW&lt;/li&gt;&lt;li&gt;9 : BV&lt;/li&gt;&lt;li&gt;10 : AG&lt;/li&gt;&lt;li&gt;11 : GmbH&lt;/li&gt;&lt;li&gt;12 : KG&lt;/li&gt;&lt;li&gt;13 : KGA&lt;/li&gt;&lt;li&gt;14 : OHG&lt;/li&gt;&lt;li&gt;15 : Plc&lt;/li&gt;&lt;li&gt;16 : Ltd&lt;/li&gt;&lt;li&gt;17 : LP&lt;/li&gt;&lt;li&gt;18 : Unlimited&lt;/li&gt;&lt;li&gt;19 : Inc.&lt;/li&gt;&lt;li&gt;20 : SA&lt;/li&gt;&lt;li&gt;21 : SRL&lt;/li&gt;&lt;li&gt;22 : SA&lt;/li&gt;&lt;li&gt;23 : Ltda&lt;/li&gt;&lt;li&gt;24 : FV&lt;/li&gt;&lt;li&gt;25 : PS&lt;/li&gt;&lt;li&gt;26 : LV&lt;/li&gt;&lt;/ul&gt; |  [optional] |
|**currencyCode** | **String** | Currency Code (e.g. EUR) |  |
|**remarks** | **String** | Remarks |  [optional] |
|**vatNr** | **String** | VAT Nr ( In case BE, format should be BE0xxx.xxx.xxx ) |  [optional] |
|**vatType** | **Integer** | Vat Type (Btw plichtigheid):&lt;ul&gt;&lt;li&gt;0 : Onbekend&lt;/li&gt;&lt;li&gt;1 : Belgische BTW-plichtige&lt;/li&gt;&lt;li&gt;4 : Intracommunautaire BTW-plichtige&lt;/li&gt;&lt;li&gt;6 : BTW-plichtige buiten EU&lt;/li&gt;&lt;li&gt;7 : Particulier Belgie&lt;/li&gt;&lt;li&gt;8 : Particulier EU&lt;/li&gt;&lt;li&gt;9 : Particulier niet-EU&lt;/li&gt;&lt;li&gt;10: Niet btw-plichtig&lt;/li&gt;&lt;/ul&gt; |  [optional] |
|**expirationType** | **Integer** | Expiration Type. 1 : End of month, 2 : After invoice date |  [optional] |
|**expirationDays** | **Integer** | Number of days after expiration type |  [optional] |
|**searchField1** | **String** | Search field 1 |  [optional] |
|**searchField2** | **String** | Search field 2 |  [optional] |
|**externCustomerNr** | **String** | Customer number as known by supplier |  [optional] |
|**sddReference** | **String** | Sepa Direct Debit reference |  [optional] |
|**sddSeqtype** | **Integer** | Sepa Direct Debit sequence type:&lt;ul&gt;&lt;li&gt;Value 1 : First&lt;/li&gt;&lt;li&gt;Value 2 : Recurrent&lt;/li&gt;&lt;li&gt;Value 3 : Last&lt;/li&gt;&lt;li&gt;Value 4 : One time&lt;/li&gt;&lt;/ul&gt; |  [optional] |
|**sddMandateType** | **Integer** | Sepa Direct Debit Mandate Type:&lt;ul&gt;&lt;li&gt;Value 1 : Core&lt;/li&gt;&lt;li&gt;Value 2 : B2B&lt;/li&gt;&lt;/ul&gt; |  [optional] |
|**sddSignatureDate** | **LocalDate** | Sepa Direct Debit signature date |  [optional] |
|**sddActive** | **Boolean** | Sepa Direct Debit Active flag |  [optional] |
|**factLanguage** | **Integer** | Invoice language.  0 : Nederlands, 1 : Francais, 2 : English, 3 : Deutsch |  [optional] |
|**active** | **Boolean** | Indication if the relation is active |  [optional] |
|**supplierPaymentMethod** | **Integer** | Type of payment : &lt;ul&gt;&lt;li&gt;Value 0 : Unknown&lt;/li&gt;&lt;li&gt;Value 1 : Bank Transfer&lt;/li&gt;&lt;li&gt;Value 2 : Cash&lt;/li&gt;&lt;li&gt;Value 3 : Creditcard&lt;/li&gt;&lt;li&gt;Value 4 : Domiciliering (Direct Debit)&lt;/li&gt;&lt;li&gt;Value 5 : Online&lt;/li&gt;&lt;li&gt;Value 6 : Private&lt;/li&gt;&lt;li&gt;Value 7 : RC&lt;/li&gt;&lt;li&gt;Value 8 : Debetcard&lt;/li&gt;&lt;li&gt;Value 9 : Visa&lt;/li&gt;&lt;li&gt;Value 10 : Mastercard&lt;/li&gt;&lt;li&gt;Value 11 : For approval&lt;/li&gt;&lt;li&gt;Value 12 : Blocked&lt;/li&gt;&lt;li&gt;Value 13 : Other&lt;/li&gt;&lt;/ul&gt; |  [optional] |



