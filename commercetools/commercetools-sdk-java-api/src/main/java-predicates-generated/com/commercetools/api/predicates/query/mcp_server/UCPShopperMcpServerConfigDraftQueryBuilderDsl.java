
package com.commercetools.api.predicates.query.mcp_server;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class UCPShopperMcpServerConfigDraftQueryBuilderDsl {
    public UCPShopperMcpServerConfigDraftQueryBuilderDsl() {
    }

    public static UCPShopperMcpServerConfigDraftQueryBuilderDsl of() {
        return new UCPShopperMcpServerConfigDraftQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<UCPShopperMcpServerConfigDraftQueryBuilderDsl> type() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("type")),
            p -> new CombinationQueryPredicate<>(p, UCPShopperMcpServerConfigDraftQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<UCPShopperMcpServerConfigDraftQueryBuilderDsl> majorVersion() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("majorVersion")),
            p -> new CombinationQueryPredicate<>(p, UCPShopperMcpServerConfigDraftQueryBuilderDsl::of));
    }

    public StringCollectionPredicateBuilder<UCPShopperMcpServerConfigDraftQueryBuilderDsl> tools() {
        return new StringCollectionPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("tools")),
            p -> new CombinationQueryPredicate<>(p, UCPShopperMcpServerConfigDraftQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<UCPShopperMcpServerConfigDraftQueryBuilderDsl> toolCustomizations(
            Function<com.commercetools.api.predicates.query.mcp_server.ToolCustomizationQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.mcp_server.ToolCustomizationQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(
            ContainerQueryPredicate.of()
                    .parent(ConstantQueryPredicate.of().constant("toolCustomizations"))
                    .inner(fn.apply(
                        com.commercetools.api.predicates.query.mcp_server.ToolCustomizationQueryBuilderDsl.of())),
            UCPShopperMcpServerConfigDraftQueryBuilderDsl::of);
    }

    public CollectionPredicateBuilder<UCPShopperMcpServerConfigDraftQueryBuilderDsl> toolCustomizations() {
        return new CollectionPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("toolCustomizations")),
            p -> new CombinationQueryPredicate<>(p, UCPShopperMcpServerConfigDraftQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<UCPShopperMcpServerConfigDraftQueryBuilderDsl> jsonOutputFiltering(
            Function<com.commercetools.api.predicates.query.mcp_server.McpServerJsonOutputFilteringQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.mcp_server.McpServerJsonOutputFilteringQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(ContainerQueryPredicate.of()
                .parent(ConstantQueryPredicate.of().constant("jsonOutputFiltering"))
                .inner(fn.apply(
                    com.commercetools.api.predicates.query.mcp_server.McpServerJsonOutputFilteringQueryBuilderDsl
                            .of())),
            UCPShopperMcpServerConfigDraftQueryBuilderDsl::of);
    }

    public CombinationQueryPredicate<UCPShopperMcpServerConfigDraftQueryBuilderDsl> store(
            Function<com.commercetools.api.predicates.query.store.StoreKeyReferenceQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.store.StoreKeyReferenceQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(ContainerQueryPredicate.of()
                .parent(ConstantQueryPredicate.of().constant("store"))
                .inner(fn.apply(com.commercetools.api.predicates.query.store.StoreKeyReferenceQueryBuilderDsl.of())),
            UCPShopperMcpServerConfigDraftQueryBuilderDsl::of);
    }

    public StringComparisonPredicateBuilder<UCPShopperMcpServerConfigDraftQueryBuilderDsl> country() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("country")),
            p -> new CombinationQueryPredicate<>(p, UCPShopperMcpServerConfigDraftQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<UCPShopperMcpServerConfigDraftQueryBuilderDsl> locale() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("locale")),
            p -> new CombinationQueryPredicate<>(p, UCPShopperMcpServerConfigDraftQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<UCPShopperMcpServerConfigDraftQueryBuilderDsl> distributionChannel(
            Function<com.commercetools.api.predicates.query.channel.ChannelReferenceQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.channel.ChannelReferenceQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(ContainerQueryPredicate.of()
                .parent(ConstantQueryPredicate.of().constant("distributionChannel"))
                .inner(fn.apply(com.commercetools.api.predicates.query.channel.ChannelReferenceQueryBuilderDsl.of())),
            UCPShopperMcpServerConfigDraftQueryBuilderDsl::of);
    }

    public CombinationQueryPredicate<UCPShopperMcpServerConfigDraftQueryBuilderDsl> supplyChannel(
            Function<com.commercetools.api.predicates.query.channel.ChannelReferenceQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.channel.ChannelReferenceQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(ContainerQueryPredicate.of()
                .parent(ConstantQueryPredicate.of().constant("supplyChannel"))
                .inner(fn.apply(com.commercetools.api.predicates.query.channel.ChannelReferenceQueryBuilderDsl.of())),
            UCPShopperMcpServerConfigDraftQueryBuilderDsl::of);
    }

    public StringComparisonPredicateBuilder<UCPShopperMcpServerConfigDraftQueryBuilderDsl> currencyCode() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("currencyCode")),
            p -> new CombinationQueryPredicate<>(p, UCPShopperMcpServerConfigDraftQueryBuilderDsl::of));
    }

    public BooleanComparisonPredicateBuilder<UCPShopperMcpServerConfigDraftQueryBuilderDsl> requireStockForChannel() {
        return new BooleanComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("requireStockForChannel")),
            p -> new CombinationQueryPredicate<>(p, UCPShopperMcpServerConfigDraftQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<UCPShopperMcpServerConfigDraftQueryBuilderDsl> inventoryMode() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("inventoryMode")),
            p -> new CombinationQueryPredicate<>(p, UCPShopperMcpServerConfigDraftQueryBuilderDsl::of));
    }

}
