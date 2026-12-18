
package com.commercetools.api.predicates.query.mcp_server;

import java.util.function.Function;

import com.commercetools.api.predicates.query.*;

public class UCPShopperMcpServerConfigQueryBuilderDsl {
    public UCPShopperMcpServerConfigQueryBuilderDsl() {
    }

    public static UCPShopperMcpServerConfigQueryBuilderDsl of() {
        return new UCPShopperMcpServerConfigQueryBuilderDsl();
    }

    public StringComparisonPredicateBuilder<UCPShopperMcpServerConfigQueryBuilderDsl> type() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("type")),
            p -> new CombinationQueryPredicate<>(p, UCPShopperMcpServerConfigQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<UCPShopperMcpServerConfigQueryBuilderDsl> majorVersion() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("majorVersion")),
            p -> new CombinationQueryPredicate<>(p, UCPShopperMcpServerConfigQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<UCPShopperMcpServerConfigQueryBuilderDsl> url() {
        return new StringComparisonPredicateBuilder<>(BinaryQueryPredicate.of().left(new ConstantQueryPredicate("url")),
            p -> new CombinationQueryPredicate<>(p, UCPShopperMcpServerConfigQueryBuilderDsl::of));
    }

    public StringCollectionPredicateBuilder<UCPShopperMcpServerConfigQueryBuilderDsl> tools() {
        return new StringCollectionPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("tools")),
            p -> new CombinationQueryPredicate<>(p, UCPShopperMcpServerConfigQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<UCPShopperMcpServerConfigQueryBuilderDsl> toolCustomizations(
            Function<com.commercetools.api.predicates.query.mcp_server.ToolCustomizationQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.mcp_server.ToolCustomizationQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(
            ContainerQueryPredicate.of()
                    .parent(ConstantQueryPredicate.of().constant("toolCustomizations"))
                    .inner(fn.apply(
                        com.commercetools.api.predicates.query.mcp_server.ToolCustomizationQueryBuilderDsl.of())),
            UCPShopperMcpServerConfigQueryBuilderDsl::of);
    }

    public CollectionPredicateBuilder<UCPShopperMcpServerConfigQueryBuilderDsl> toolCustomizations() {
        return new CollectionPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("toolCustomizations")),
            p -> new CombinationQueryPredicate<>(p, UCPShopperMcpServerConfigQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<UCPShopperMcpServerConfigQueryBuilderDsl> jsonOutputFiltering(
            Function<com.commercetools.api.predicates.query.mcp_server.McpServerJsonOutputFilteringQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.mcp_server.McpServerJsonOutputFilteringQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(ContainerQueryPredicate.of()
                .parent(ConstantQueryPredicate.of().constant("jsonOutputFiltering"))
                .inner(fn.apply(
                    com.commercetools.api.predicates.query.mcp_server.McpServerJsonOutputFilteringQueryBuilderDsl
                            .of())),
            UCPShopperMcpServerConfigQueryBuilderDsl::of);
    }

    public CombinationQueryPredicate<UCPShopperMcpServerConfigQueryBuilderDsl> store(
            Function<com.commercetools.api.predicates.query.store.StoreKeyReferenceQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.store.StoreKeyReferenceQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(ContainerQueryPredicate.of()
                .parent(ConstantQueryPredicate.of().constant("store"))
                .inner(fn.apply(com.commercetools.api.predicates.query.store.StoreKeyReferenceQueryBuilderDsl.of())),
            UCPShopperMcpServerConfigQueryBuilderDsl::of);
    }

    public StringComparisonPredicateBuilder<UCPShopperMcpServerConfigQueryBuilderDsl> country() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("country")),
            p -> new CombinationQueryPredicate<>(p, UCPShopperMcpServerConfigQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<UCPShopperMcpServerConfigQueryBuilderDsl> locale() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("locale")),
            p -> new CombinationQueryPredicate<>(p, UCPShopperMcpServerConfigQueryBuilderDsl::of));
    }

    public CombinationQueryPredicate<UCPShopperMcpServerConfigQueryBuilderDsl> distributionChannel(
            Function<com.commercetools.api.predicates.query.channel.ChannelReferenceQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.channel.ChannelReferenceQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(ContainerQueryPredicate.of()
                .parent(ConstantQueryPredicate.of().constant("distributionChannel"))
                .inner(fn.apply(com.commercetools.api.predicates.query.channel.ChannelReferenceQueryBuilderDsl.of())),
            UCPShopperMcpServerConfigQueryBuilderDsl::of);
    }

    public CombinationQueryPredicate<UCPShopperMcpServerConfigQueryBuilderDsl> supplyChannel(
            Function<com.commercetools.api.predicates.query.channel.ChannelReferenceQueryBuilderDsl, CombinationQueryPredicate<com.commercetools.api.predicates.query.channel.ChannelReferenceQueryBuilderDsl>> fn) {
        return new CombinationQueryPredicate<>(ContainerQueryPredicate.of()
                .parent(ConstantQueryPredicate.of().constant("supplyChannel"))
                .inner(fn.apply(com.commercetools.api.predicates.query.channel.ChannelReferenceQueryBuilderDsl.of())),
            UCPShopperMcpServerConfigQueryBuilderDsl::of);
    }

    public StringComparisonPredicateBuilder<UCPShopperMcpServerConfigQueryBuilderDsl> currencyCode() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("currencyCode")),
            p -> new CombinationQueryPredicate<>(p, UCPShopperMcpServerConfigQueryBuilderDsl::of));
    }

    public BooleanComparisonPredicateBuilder<UCPShopperMcpServerConfigQueryBuilderDsl> requireStockForChannel() {
        return new BooleanComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("requireStockForChannel")),
            p -> new CombinationQueryPredicate<>(p, UCPShopperMcpServerConfigQueryBuilderDsl::of));
    }

    public StringComparisonPredicateBuilder<UCPShopperMcpServerConfigQueryBuilderDsl> inventoryMode() {
        return new StringComparisonPredicateBuilder<>(
            BinaryQueryPredicate.of().left(new ConstantQueryPredicate("inventoryMode")),
            p -> new CombinationQueryPredicate<>(p, UCPShopperMcpServerConfigQueryBuilderDsl::of));
    }

}
