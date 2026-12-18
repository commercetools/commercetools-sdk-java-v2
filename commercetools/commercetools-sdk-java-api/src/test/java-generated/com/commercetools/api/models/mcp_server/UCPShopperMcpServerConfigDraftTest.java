
package com.commercetools.api.models.mcp_server;

import java.util.Collections;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class UCPShopperMcpServerConfigDraftTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, UCPShopperMcpServerConfigDraftBuilder builder) {
        UCPShopperMcpServerConfigDraft uCPShopperMcpServerConfigDraft = builder.buildUnchecked();
        Assertions.assertThat(uCPShopperMcpServerConfigDraft).isInstanceOf(UCPShopperMcpServerConfigDraft.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] {
                new Object[] { "majorVersion", UCPShopperMcpServerConfigDraft.builder().majorVersion("majorVersion") },
                new Object[] { "tools",
                        UCPShopperMcpServerConfigDraft.builder()
                                .tools(Collections.singletonList(
                                    com.commercetools.api.models.mcp_server.McpServerTool.findEnum("all"))) },
                new Object[] { "toolCustomizations",
                        UCPShopperMcpServerConfigDraft.builder()
                                .toolCustomizations(Collections.singletonList(
                                    new com.commercetools.api.models.mcp_server.ToolCustomizationImpl())) },
                new Object[] { "jsonOutputFiltering",
                        UCPShopperMcpServerConfigDraft.builder()
                                .jsonOutputFiltering(
                                    new com.commercetools.api.models.mcp_server.McpServerJsonOutputFilteringImpl()) },
                new Object[] { "store",
                        UCPShopperMcpServerConfigDraft.builder()
                                .store(new com.commercetools.api.models.store.StoreKeyReferenceImpl()) },
                new Object[] { "country", UCPShopperMcpServerConfigDraft.builder().country("country") },
                new Object[] { "locale", UCPShopperMcpServerConfigDraft.builder().locale("locale") },
                new Object[] { "distributionChannel",
                        UCPShopperMcpServerConfigDraft.builder()
                                .distributionChannel(new com.commercetools.api.models.channel.ChannelReferenceImpl()) },
                new Object[] { "supplyChannel",
                        UCPShopperMcpServerConfigDraft.builder()
                                .supplyChannel(new com.commercetools.api.models.channel.ChannelReferenceImpl()) },
                new Object[] { "currencyCode", UCPShopperMcpServerConfigDraft.builder().currencyCode("currencyCode") },
                new Object[] { "requireStockForChannel",
                        UCPShopperMcpServerConfigDraft.builder().requireStockForChannel(true) },
                new Object[] { "inventoryMode", UCPShopperMcpServerConfigDraft.builder()
                        .inventoryMode(com.commercetools.api.models.cart.InventoryMode.findEnum("None")) } };
    }

    @Test
    public void majorVersion() {
        UCPShopperMcpServerConfigDraft value = UCPShopperMcpServerConfigDraft.of();
        value.setMajorVersion("majorVersion");
        Assertions.assertThat(value.getMajorVersion()).isEqualTo("majorVersion");
    }

    @Test
    public void tools() {
        UCPShopperMcpServerConfigDraft value = UCPShopperMcpServerConfigDraft.of();
        value.setTools(
            Collections.singletonList(com.commercetools.api.models.mcp_server.McpServerTool.findEnum("all")));
        Assertions.assertThat(value.getTools())
                .isEqualTo(
                    Collections.singletonList(com.commercetools.api.models.mcp_server.McpServerTool.findEnum("all")));
    }

    @Test
    public void toolCustomizations() {
        UCPShopperMcpServerConfigDraft value = UCPShopperMcpServerConfigDraft.of();
        value.setToolCustomizations(
            Collections.singletonList(new com.commercetools.api.models.mcp_server.ToolCustomizationImpl()));
        Assertions.assertThat(value.getToolCustomizations())
                .isEqualTo(
                    Collections.singletonList(new com.commercetools.api.models.mcp_server.ToolCustomizationImpl()));
    }

    @Test
    public void jsonOutputFiltering() {
        UCPShopperMcpServerConfigDraft value = UCPShopperMcpServerConfigDraft.of();
        value.setJsonOutputFiltering(new com.commercetools.api.models.mcp_server.McpServerJsonOutputFilteringImpl());
        Assertions.assertThat(value.getJsonOutputFiltering())
                .isEqualTo(new com.commercetools.api.models.mcp_server.McpServerJsonOutputFilteringImpl());
    }

    @Test
    public void store() {
        UCPShopperMcpServerConfigDraft value = UCPShopperMcpServerConfigDraft.of();
        value.setStore(new com.commercetools.api.models.store.StoreKeyReferenceImpl());
        Assertions.assertThat(value.getStore())
                .isEqualTo(new com.commercetools.api.models.store.StoreKeyReferenceImpl());
    }

    @Test
    public void country() {
        UCPShopperMcpServerConfigDraft value = UCPShopperMcpServerConfigDraft.of();
        value.setCountry("country");
        Assertions.assertThat(value.getCountry()).isEqualTo("country");
    }

    @Test
    public void locale() {
        UCPShopperMcpServerConfigDraft value = UCPShopperMcpServerConfigDraft.of();
        value.setLocale("locale");
        Assertions.assertThat(value.getLocale()).isEqualTo("locale");
    }

    @Test
    public void distributionChannel() {
        UCPShopperMcpServerConfigDraft value = UCPShopperMcpServerConfigDraft.of();
        value.setDistributionChannel(new com.commercetools.api.models.channel.ChannelReferenceImpl());
        Assertions.assertThat(value.getDistributionChannel())
                .isEqualTo(new com.commercetools.api.models.channel.ChannelReferenceImpl());
    }

    @Test
    public void supplyChannel() {
        UCPShopperMcpServerConfigDraft value = UCPShopperMcpServerConfigDraft.of();
        value.setSupplyChannel(new com.commercetools.api.models.channel.ChannelReferenceImpl());
        Assertions.assertThat(value.getSupplyChannel())
                .isEqualTo(new com.commercetools.api.models.channel.ChannelReferenceImpl());
    }

    @Test
    public void currencyCode() {
        UCPShopperMcpServerConfigDraft value = UCPShopperMcpServerConfigDraft.of();
        value.setCurrencyCode("currencyCode");
        Assertions.assertThat(value.getCurrencyCode()).isEqualTo("currencyCode");
    }

    @Test
    public void requireStockForChannel() {
        UCPShopperMcpServerConfigDraft value = UCPShopperMcpServerConfigDraft.of();
        value.setRequireStockForChannel(true);
        Assertions.assertThat(value.getRequireStockForChannel()).isEqualTo(true);
    }

    @Test
    public void inventoryMode() {
        UCPShopperMcpServerConfigDraft value = UCPShopperMcpServerConfigDraft.of();
        value.setInventoryMode(com.commercetools.api.models.cart.InventoryMode.findEnum("None"));
        Assertions.assertThat(value.getInventoryMode())
                .isEqualTo(com.commercetools.api.models.cart.InventoryMode.findEnum("None"));
    }
}
