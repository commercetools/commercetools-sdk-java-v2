
package com.commercetools.api.models.mcp_server;

import java.util.Collections;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class UCPShopperMcpServerConfigTest {

    @ParameterizedTest(name = "#{index} with {0}")
    @MethodSource("objectBuilder")
    public void buildUnchecked(String name, UCPShopperMcpServerConfigBuilder builder) {
        UCPShopperMcpServerConfig uCPShopperMcpServerConfig = builder.buildUnchecked();
        Assertions.assertThat(uCPShopperMcpServerConfig).isInstanceOf(UCPShopperMcpServerConfig.class);
    }

    public static Object[][] objectBuilder() {
        return new Object[][] {
                new Object[] { "majorVersion", UCPShopperMcpServerConfig.builder().majorVersion("majorVersion") },
                new Object[] { "url", UCPShopperMcpServerConfig.builder().url("url") },
                new Object[] { "tools",
                        UCPShopperMcpServerConfig.builder()
                                .tools(Collections.singletonList(
                                    com.commercetools.api.models.mcp_server.McpServerTool.findEnum("all"))) },
                new Object[] { "toolCustomizations",
                        UCPShopperMcpServerConfig.builder()
                                .toolCustomizations(Collections.singletonList(
                                    new com.commercetools.api.models.mcp_server.ToolCustomizationImpl())) },
                new Object[] { "jsonOutputFiltering",
                        UCPShopperMcpServerConfig.builder()
                                .jsonOutputFiltering(
                                    new com.commercetools.api.models.mcp_server.McpServerJsonOutputFilteringImpl()) },
                new Object[] { "store",
                        UCPShopperMcpServerConfig.builder()
                                .store(new com.commercetools.api.models.store.StoreKeyReferenceImpl()) },
                new Object[] { "country", UCPShopperMcpServerConfig.builder().country("country") },
                new Object[] { "locale", UCPShopperMcpServerConfig.builder().locale("locale") },
                new Object[] { "distributionChannel",
                        UCPShopperMcpServerConfig.builder()
                                .distributionChannel(new com.commercetools.api.models.channel.ChannelReferenceImpl()) },
                new Object[] { "supplyChannel",
                        UCPShopperMcpServerConfig.builder()
                                .supplyChannel(new com.commercetools.api.models.channel.ChannelReferenceImpl()) },
                new Object[] { "currencyCode", UCPShopperMcpServerConfig.builder().currencyCode("currencyCode") },
                new Object[] { "requireStockForChannel",
                        UCPShopperMcpServerConfig.builder().requireStockForChannel(true) },
                new Object[] { "inventoryMode", UCPShopperMcpServerConfig.builder()
                        .inventoryMode(com.commercetools.api.models.cart.InventoryMode.findEnum("None")) } };
    }

    @Test
    public void majorVersion() {
        UCPShopperMcpServerConfig value = UCPShopperMcpServerConfig.of();
        value.setMajorVersion("majorVersion");
        Assertions.assertThat(value.getMajorVersion()).isEqualTo("majorVersion");
    }

    @Test
    public void url() {
        UCPShopperMcpServerConfig value = UCPShopperMcpServerConfig.of();
        value.setUrl("url");
        Assertions.assertThat(value.getUrl()).isEqualTo("url");
    }

    @Test
    public void tools() {
        UCPShopperMcpServerConfig value = UCPShopperMcpServerConfig.of();
        value.setTools(
            Collections.singletonList(com.commercetools.api.models.mcp_server.McpServerTool.findEnum("all")));
        Assertions.assertThat(value.getTools())
                .isEqualTo(
                    Collections.singletonList(com.commercetools.api.models.mcp_server.McpServerTool.findEnum("all")));
    }

    @Test
    public void toolCustomizations() {
        UCPShopperMcpServerConfig value = UCPShopperMcpServerConfig.of();
        value.setToolCustomizations(
            Collections.singletonList(new com.commercetools.api.models.mcp_server.ToolCustomizationImpl()));
        Assertions.assertThat(value.getToolCustomizations())
                .isEqualTo(
                    Collections.singletonList(new com.commercetools.api.models.mcp_server.ToolCustomizationImpl()));
    }

    @Test
    public void jsonOutputFiltering() {
        UCPShopperMcpServerConfig value = UCPShopperMcpServerConfig.of();
        value.setJsonOutputFiltering(new com.commercetools.api.models.mcp_server.McpServerJsonOutputFilteringImpl());
        Assertions.assertThat(value.getJsonOutputFiltering())
                .isEqualTo(new com.commercetools.api.models.mcp_server.McpServerJsonOutputFilteringImpl());
    }

    @Test
    public void store() {
        UCPShopperMcpServerConfig value = UCPShopperMcpServerConfig.of();
        value.setStore(new com.commercetools.api.models.store.StoreKeyReferenceImpl());
        Assertions.assertThat(value.getStore())
                .isEqualTo(new com.commercetools.api.models.store.StoreKeyReferenceImpl());
    }

    @Test
    public void country() {
        UCPShopperMcpServerConfig value = UCPShopperMcpServerConfig.of();
        value.setCountry("country");
        Assertions.assertThat(value.getCountry()).isEqualTo("country");
    }

    @Test
    public void locale() {
        UCPShopperMcpServerConfig value = UCPShopperMcpServerConfig.of();
        value.setLocale("locale");
        Assertions.assertThat(value.getLocale()).isEqualTo("locale");
    }

    @Test
    public void distributionChannel() {
        UCPShopperMcpServerConfig value = UCPShopperMcpServerConfig.of();
        value.setDistributionChannel(new com.commercetools.api.models.channel.ChannelReferenceImpl());
        Assertions.assertThat(value.getDistributionChannel())
                .isEqualTo(new com.commercetools.api.models.channel.ChannelReferenceImpl());
    }

    @Test
    public void supplyChannel() {
        UCPShopperMcpServerConfig value = UCPShopperMcpServerConfig.of();
        value.setSupplyChannel(new com.commercetools.api.models.channel.ChannelReferenceImpl());
        Assertions.assertThat(value.getSupplyChannel())
                .isEqualTo(new com.commercetools.api.models.channel.ChannelReferenceImpl());
    }

    @Test
    public void currencyCode() {
        UCPShopperMcpServerConfig value = UCPShopperMcpServerConfig.of();
        value.setCurrencyCode("currencyCode");
        Assertions.assertThat(value.getCurrencyCode()).isEqualTo("currencyCode");
    }

    @Test
    public void requireStockForChannel() {
        UCPShopperMcpServerConfig value = UCPShopperMcpServerConfig.of();
        value.setRequireStockForChannel(true);
        Assertions.assertThat(value.getRequireStockForChannel()).isEqualTo(true);
    }

    @Test
    public void inventoryMode() {
        UCPShopperMcpServerConfig value = UCPShopperMcpServerConfig.of();
        value.setInventoryMode(com.commercetools.api.models.cart.InventoryMode.findEnum("None"));
        Assertions.assertThat(value.getInventoryMode())
                .isEqualTo(com.commercetools.api.models.cart.InventoryMode.findEnum("None"));
    }
}
