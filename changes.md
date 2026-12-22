**Api changes**

<details>
<summary>Added Resource(s)</summary>

- added resource `/{projectKey}/extensions/validate`
</details>


<details>
<summary>Added Type(s)</summary>

- added type `AgentCustomFieldLabels`
- added type `AgentCustomFieldsMisconfiguredWarning`
- added type `AgentCustomFieldsNotExtractedWarning`
- added type `AgentMissingCurrencyError`
- added type `AgentProductsNotAvailableError`
- added type `AgentProductsNotAvailableWarning`
- added type `AgentRequiredCustomFieldsMissingWarning`
- added type `AgentShoppingListUnresolvedError`
- added type `AgentUnavailableProduct`
- added type `AgentUnresolvedProduct`
- added type `AgentUnresolvedProductReason`
- added type `GraphQLAgentMissingCurrencyError`
- added type `GraphQLAgentShoppingListUnresolvedError`
- added type `CartDiscountSetParticipateInBestDealSelectionAction`
- added type `TaxBasis`
- added type `LanguageNotConfiguredError`
- added type `SearchFeatureNotEnabledError`
- added type `GraphQLLanguageNotConfiguredError`
- added type `GraphQLSearchFeatureNotEnabledError`
- added type `UCPShopperMcpServerConfig`
- added type `UCPShopperMcpServerConfigDraft`
- added type `McpServerSetCountryAction`
- added type `McpServerSetCurrencyCodeAction`
- added type `McpServerSetDistributionChannelAction`
- added type `McpServerSetInventoryModeAction`
- added type `McpServerSetLocaleAction`
- added type `McpServerSetRequireStockForChannelAction`
- added type `McpServerSetStoreAction`
- added type `McpServerSetSupplyChannelAction`
- added type `StandalonePriceTaxBasisSetMessage`
- added type `StandalonePriceTaxBasisSetMessagePayload`
- added type `ProductDiscountValueFixed`
- added type `ProductDiscountValueFixedDraft`
- added type `ProductDiscountSetCustomFieldAction`
- added type `ProductDiscountSetCustomTypeAction`
- added type `ProductSearchUserQuery`
- added type `ProductSearchUserQueryMode`
- added type `ProductSetProductVariantTaxClassAction`
- added type `ProductSetTaxClassAction`
- added type `ExternalIdpSettings`
- added type `IdpClientCredentials`
- added type `IdpClientSecretBasic`
- added type `IdpClientSecretPost`
- added type `ProjectSetExternalIdpSettingsAction`
- added type `StandalonePriceSetTaxBasisAction`
- added type `ManagedTaxRateDraft`
- added type `ManagedTaxRates`
- added type `ManagedTaxRatesDraft`
- added type `TaxClassRate`
- added type `TaxClassRates`
- added type `TaxClassRatesDraft`
- added type `TaxCategoryAddManagedTaxRateAction`
- added type `TaxCategoryAddTaxClassAction`
- added type `TaxCategoryChangeManagedTaxRateAction`
- added type `TaxCategoryRemoveManagedTaxRateAction`
- added type `TaxCategoryRemoveTaxClassAction`
- added type `TaxCategoryRemoveTaxClassRateAction`
- added type `TaxCategorySetTaxClassRateAction`
- added type `VariantSetTaxClassAction`
</details>


<details>
<summary>Required Property(s)</summary>

- changed property `prompt` of type `AgentResponsesRequest` to be optional
</details>


<details>
<summary>Added Property(s)</summary>

- added property `unresolvedProducts` to type `AgentProductsNotFoundError`
- added property `unresolvedProducts` to type `AgentProductsNotFoundWarning`
- added property `shoppingList` to type `AgentResponsesPayload`
- added property `shoppingList` to type `AgentResponsesRequest`
- added property `participateInBestDealSelection` to type `CartDiscount`
- added property `participateInBestDealSelection` to type `CartDiscountDraft`
- added property `taxBasis` to type `Price`
- added property `taxBasis` to type `PriceDraft`
- added property `taxBasis` to type `ScopedPrice`
- added property `oldBusinessUnit` to type `OrderBusinessUnitSetMessage`
- added property `oldBusinessUnit` to type `OrderBusinessUnitSetMessagePayload`
- added property `priceMode` to type `LineItemImportDraft`
- added property `totalPrice` to type `LineItemImportDraft`
- added property `custom` to type `ProductDiscount`
- added property `custom` to type `ProductDiscountDraft`
- added property `userQuery` to type `ProductSearchRequest`
- added property `taxClass` to type `Product`
- added property `taxClass` to type `ProductDraft`
- added property `taxClass` to type `ProductProjection`
- added property `taxClass` to type `ProductVariant`
- added property `taxClass` to type `ProductVariantDraft`
- added property `taxClass` to type `ProductAddVariantAction`
- added property `externalIdpSettings` to type `Project`
- added property `taxBasis` to type `StandalonePrice`
- added property `taxBasis` to type `StandalonePriceDraft`
- added property `classRates` to type `TaxCategory`
- added property `managedRates` to type `TaxCategory`
- added property `managedRates` to type `TaxCategoryDraft`
- added property `classRates` to type `TaxCategoryDraft`
- added property `taxClass` to type `VariantData`
- added property `taxClass` to type `VariantDraft`
</details>


<details>
<summary>Changed Property(s)</summary>

- :warning: changed property `count` of type `ReviewRatingStatistics` from type `integer` to `number`
</details>


<details>
<summary>Removed Property(s)</summary>

- :warning: removed property `oldbusinessUnit` from type `OrderBusinessUnitSetMessage`
- :warning: removed property `oldbusinessUnit` from type `OrderBusinessUnitSetMessagePayload`
</details>


<details>
<summary>Deprecated Property(s)</summary>

- property `AgentProductsNotFoundWarning::products` is removed
</details>


<details>
<summary>Removed Enum(s)</summary>

- :warning: removed enum `product-tailoring` from type `ResourceTypeId`
- :warning: removed enum `reservation` from type `ResourceTypeId`
</details>


<details>
<summary>Added Enum(s)</summary>

- added enum `BuyerIdentity` to type `McpServerAuthenticationMode`
- added enum `search_catalog` to type `McpServerTool`
- added enum `lookup_catalog` to type `McpServerTool`
- added enum `get_product` to type `McpServerTool`
- added enum `create_cart` to type `McpServerTool`
- added enum `get_cart` to type `McpServerTool`
- added enum `update_cart` to type `McpServerTool`
- added enum `cancel_cart` to type `McpServerTool`
- added enum `get_order` to type `McpServerTool`
- added enum `product-discount` to type `ResourceTypeId`
</details>


<details>
<summary>Added Method(s)</summary>

- added method `apiRoot.withProjectKey().extensions().validate().post()`
</details>

**Import changes**

<details>
<summary>Added Property(s)</summary>

- added property `stores` to type `CategoryImport`
</details>

**History changes**

<details>
<summary>Added Type(s)</summary>

- added type `Attribution`
- added type `AttributionSource`
</details>


<details>
<summary>Added Property(s)</summary>

- added property `externalUserId` to type `ModifiedBy`
- added property `attributedTo` to type `ModifiedBy`
</details>


<details>
<summary>Added Enum(s)</summary>

- added enum `Import` to type `Source`
- added enum `Export` to type `Source`
- added enum `IntakeAgent` to type `Source`
- added enum `PromotionsAgent` to type `Source`
- added enum `ManagedCommerceMCP` to type `Source`
- added enum `ProductEnrichmentAgent` to type `Source`
</details>

**Checkout changes**

<details>
<summary>Added Type(s)</summary>

- added type `CartInvalidStateError`
</details>


<details>
<summary>Added Property(s)</summary>

- added property `refundReason` to type `PaymentIntentRefundAction`
</details>

