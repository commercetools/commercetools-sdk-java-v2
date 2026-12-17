
package com.commercetools.api.models.product_search;

import java.util.*;
import java.util.function.Function;

import javax.annotation.Nullable;

import io.vrap.rmf.base.client.Builder;
import io.vrap.rmf.base.client.utils.Generated;

/**
 * ProductSearchRequestBuilder
 * <hr>
 * Example to create an instance using the builder pattern
 * <div class=code-example>
 * <pre><code class='java'>
 *     ProductSearchRequest productSearchRequest = ProductSearchRequest.builder()
 *             .build()
 * </code></pre>
 * </div>
 */
@Generated(value = "io.vrap.rmf.codegen.rendering.CoreCodeGenerator", comments = "https://github.com/commercetools/rmf-codegen")
public class ProductSearchRequestBuilder implements Builder<ProductSearchRequest> {

    @Nullable
    private com.commercetools.api.models.search.SearchQuery query;

    @Nullable
    private com.commercetools.api.models.product_search.ProductSearchUserQuery userQuery;

    @Nullable
    private java.util.List<com.commercetools.api.models.search.SearchSorting> sort;

    @Nullable
    private Integer limit;

    @Nullable
    private Integer offset;

    @Nullable
    private Boolean markMatchingVariants;

    @Deprecated
    @Nullable
    private com.commercetools.api.models.product_search.ProductSearchProjectionParams productProjectionParameters;

    @Nullable
    private java.util.List<com.commercetools.api.models.product_search.ProductSearchFacetExpression> facets;

    @Nullable
    private com.commercetools.api.models.search.SearchQuery postFilter;

    /**
     *  <p>The search query against <span>searchable Product fields</span>.</p>
     * @param builder function to build the query value
     * @return Builder
     */

    public ProductSearchRequestBuilder query(
            Function<com.commercetools.api.models.search.SearchQueryBuilder, com.commercetools.api.models.search.SearchQueryBuilder> builder) {
        this.query = builder.apply(com.commercetools.api.models.search.SearchQueryBuilder.of()).build();
        return this;
    }

    /**
     *  <p>The search query against <span>searchable Product fields</span>.</p>
     * @param builder function to build the query value
     * @return Builder
     */

    public ProductSearchRequestBuilder withQuery(
            Function<com.commercetools.api.models.search.SearchQueryBuilder, com.commercetools.api.models.search.SearchQuery> builder) {
        this.query = builder.apply(com.commercetools.api.models.search.SearchQueryBuilder.of());
        return this;
    }

    /**
     *  <p>The search query against <span>searchable Product fields</span>.</p>
     * @param query value to be set
     * @return Builder
     */

    public ProductSearchRequestBuilder query(@Nullable final com.commercetools.api.models.search.SearchQuery query) {
        this.query = query;
        return this;
    }

    /**
     *  <p>Search text entered by a shopper, matched using the selected <a href="https://docs.commercetools.com/apis/ctp:api:type:ProductSearchUserQueryMode" rel="nofollow">search mode</a>. The <code>semantic</code> and <code>hybrid</code> modes require the <span>AI Product Search Add-On</span>. The <code>lexical</code> mode works on every Project by default. You can combine <code>userQuery</code> with <code>query</code>, <code>postFilter</code>, <code>facets</code>, <code>sort</code>, and pagination. If <code>sort</code> is not set, the results are sorted by <code>userQuery</code> relevance.</p>
     * @param builder function to build the userQuery value
     * @return Builder
     */

    public ProductSearchRequestBuilder userQuery(
            Function<com.commercetools.api.models.product_search.ProductSearchUserQueryBuilder, com.commercetools.api.models.product_search.ProductSearchUserQueryBuilder> builder) {
        this.userQuery = builder.apply(com.commercetools.api.models.product_search.ProductSearchUserQueryBuilder.of())
                .build();
        return this;
    }

    /**
     *  <p>Search text entered by a shopper, matched using the selected <a href="https://docs.commercetools.com/apis/ctp:api:type:ProductSearchUserQueryMode" rel="nofollow">search mode</a>. The <code>semantic</code> and <code>hybrid</code> modes require the <span>AI Product Search Add-On</span>. The <code>lexical</code> mode works on every Project by default. You can combine <code>userQuery</code> with <code>query</code>, <code>postFilter</code>, <code>facets</code>, <code>sort</code>, and pagination. If <code>sort</code> is not set, the results are sorted by <code>userQuery</code> relevance.</p>
     * @param builder function to build the userQuery value
     * @return Builder
     */

    public ProductSearchRequestBuilder withUserQuery(
            Function<com.commercetools.api.models.product_search.ProductSearchUserQueryBuilder, com.commercetools.api.models.product_search.ProductSearchUserQuery> builder) {
        this.userQuery = builder.apply(com.commercetools.api.models.product_search.ProductSearchUserQueryBuilder.of());
        return this;
    }

    /**
     *  <p>Search text entered by a shopper, matched using the selected <a href="https://docs.commercetools.com/apis/ctp:api:type:ProductSearchUserQueryMode" rel="nofollow">search mode</a>. The <code>semantic</code> and <code>hybrid</code> modes require the <span>AI Product Search Add-On</span>. The <code>lexical</code> mode works on every Project by default. You can combine <code>userQuery</code> with <code>query</code>, <code>postFilter</code>, <code>facets</code>, <code>sort</code>, and pagination. If <code>sort</code> is not set, the results are sorted by <code>userQuery</code> relevance.</p>
     * @param userQuery value to be set
     * @return Builder
     */

    public ProductSearchRequestBuilder userQuery(
            @Nullable final com.commercetools.api.models.product_search.ProductSearchUserQuery userQuery) {
        this.userQuery = userQuery;
        return this;
    }

    /**
     *  <p>Controls how results to your query are <span>sorted</span>. If not provided, the results are sorted by relevance score in descending order.</p>
     * @param sort value to be set
     * @return Builder
     */

    public ProductSearchRequestBuilder sort(@Nullable final com.commercetools.api.models.search.SearchSorting... sort) {
        this.sort = new ArrayList<>(Arrays.asList(sort));
        return this;
    }

    /**
     *  <p>Controls how results to your query are <span>sorted</span>. If not provided, the results are sorted by relevance score in descending order.</p>
     * @param sort value to be set
     * @return Builder
     */

    public ProductSearchRequestBuilder sort(
            @Nullable final java.util.List<com.commercetools.api.models.search.SearchSorting> sort) {
        this.sort = sort;
        return this;
    }

    /**
     *  <p>Controls how results to your query are <span>sorted</span>. If not provided, the results are sorted by relevance score in descending order.</p>
     * @param sort value to be set
     * @return Builder
     */

    public ProductSearchRequestBuilder plusSort(
            @Nullable final com.commercetools.api.models.search.SearchSorting... sort) {
        if (this.sort == null) {
            this.sort = new ArrayList<>();
        }
        this.sort.addAll(Arrays.asList(sort));
        return this;
    }

    /**
     *  <p>Controls how results to your query are <span>sorted</span>. If not provided, the results are sorted by relevance score in descending order.</p>
     * @param builder function to build the sort value
     * @return Builder
     */

    public ProductSearchRequestBuilder plusSort(
            Function<com.commercetools.api.models.search.SearchSortingBuilder, com.commercetools.api.models.search.SearchSortingBuilder> builder) {
        if (this.sort == null) {
            this.sort = new ArrayList<>();
        }
        this.sort.add(builder.apply(com.commercetools.api.models.search.SearchSortingBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Controls how results to your query are <span>sorted</span>. If not provided, the results are sorted by relevance score in descending order.</p>
     * @param builder function to build the sort value
     * @return Builder
     */

    public ProductSearchRequestBuilder withSort(
            Function<com.commercetools.api.models.search.SearchSortingBuilder, com.commercetools.api.models.search.SearchSortingBuilder> builder) {
        this.sort = new ArrayList<>();
        this.sort.add(builder.apply(com.commercetools.api.models.search.SearchSortingBuilder.of()).build());
        return this;
    }

    /**
     *  <p>Controls how results to your query are <span>sorted</span>. If not provided, the results are sorted by relevance score in descending order.</p>
     * @param builder function to build the sort value
     * @return Builder
     */

    public ProductSearchRequestBuilder addSort(
            Function<com.commercetools.api.models.search.SearchSortingBuilder, com.commercetools.api.models.search.SearchSorting> builder) {
        return plusSort(builder.apply(com.commercetools.api.models.search.SearchSortingBuilder.of()));
    }

    /**
     *  <p>Controls how results to your query are <span>sorted</span>. If not provided, the results are sorted by relevance score in descending order.</p>
     * @param builder function to build the sort value
     * @return Builder
     */

    public ProductSearchRequestBuilder setSort(
            Function<com.commercetools.api.models.search.SearchSortingBuilder, com.commercetools.api.models.search.SearchSorting> builder) {
        return sort(builder.apply(com.commercetools.api.models.search.SearchSortingBuilder.of()));
    }

    /**
     *  <p>The maximum number of search results to be returned in one <span>page</span>.</p>
     * @param limit value to be set
     * @return Builder
     */

    public ProductSearchRequestBuilder limit(@Nullable final Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     *  <p>The number of search results to be skipped in the response for <span>pagination</span>.</p>
     * @param offset value to be set
     * @return Builder
     */

    public ProductSearchRequestBuilder offset(@Nullable final Integer offset) {
        this.offset = offset;
        return this;
    }

    /**
     *  <p>If <code>query</code> specifies an expression for a Product Variant field, set this to <code>true</code> to get additional information for each returned Product about which Product Variants match the search query. For details, see <span>matching variants</span>.</p>
     * @param markMatchingVariants value to be set
     * @return Builder
     */

    public ProductSearchRequestBuilder markMatchingVariants(@Nullable final Boolean markMatchingVariants) {
        this.markMatchingVariants = markMatchingVariants;
        return this;
    }

    /**
     *  <p>Controls deprecated data integration <span>with Product Projection parameters</span>. If not set, the result does not include the Product Projection.</p>
     * @param builder function to build the productProjectionParameters value
     * @return Builder
     */
    @Deprecated
    public ProductSearchRequestBuilder productProjectionParameters(
            Function<com.commercetools.api.models.product_search.ProductSearchProjectionParamsBuilder, com.commercetools.api.models.product_search.ProductSearchProjectionParamsBuilder> builder) {
        this.productProjectionParameters = builder
                .apply(com.commercetools.api.models.product_search.ProductSearchProjectionParamsBuilder.of())
                .build();
        return this;
    }

    /**
     *  <p>Controls deprecated data integration <span>with Product Projection parameters</span>. If not set, the result does not include the Product Projection.</p>
     * @param builder function to build the productProjectionParameters value
     * @return Builder
     */
    @Deprecated
    public ProductSearchRequestBuilder withProductProjectionParameters(
            Function<com.commercetools.api.models.product_search.ProductSearchProjectionParamsBuilder, com.commercetools.api.models.product_search.ProductSearchProjectionParams> builder) {
        this.productProjectionParameters = builder
                .apply(com.commercetools.api.models.product_search.ProductSearchProjectionParamsBuilder.of());
        return this;
    }

    /**
     *  <p>Controls deprecated data integration <span>with Product Projection parameters</span>. If not set, the result does not include the Product Projection.</p>
     * @param productProjectionParameters value to be set
     * @return Builder
     */
    @Deprecated
    public ProductSearchRequestBuilder productProjectionParameters(
            @Nullable final com.commercetools.api.models.product_search.ProductSearchProjectionParams productProjectionParameters) {
        this.productProjectionParameters = productProjectionParameters;
        return this;
    }

    /**
     *  <p>Set this field to request <span>facets</span>.</p>
     * @param facets value to be set
     * @return Builder
     */

    public ProductSearchRequestBuilder facets(
            @Nullable final com.commercetools.api.models.product_search.ProductSearchFacetExpression... facets) {
        this.facets = new ArrayList<>(Arrays.asList(facets));
        return this;
    }

    /**
     *  <p>Set this field to request <span>facets</span>.</p>
     * @param facets value to be set
     * @return Builder
     */

    public ProductSearchRequestBuilder facets(
            @Nullable final java.util.List<com.commercetools.api.models.product_search.ProductSearchFacetExpression> facets) {
        this.facets = facets;
        return this;
    }

    /**
     *  <p>Set this field to request <span>facets</span>.</p>
     * @param facets value to be set
     * @return Builder
     */

    public ProductSearchRequestBuilder plusFacets(
            @Nullable final com.commercetools.api.models.product_search.ProductSearchFacetExpression... facets) {
        if (this.facets == null) {
            this.facets = new ArrayList<>();
        }
        this.facets.addAll(Arrays.asList(facets));
        return this;
    }

    /**
     *  <p>Set this field to request <span>facets</span>.</p>
     * @param builder function to build the facets value
     * @return Builder
     */

    public ProductSearchRequestBuilder plusFacets(
            Function<com.commercetools.api.models.product_search.ProductSearchFacetExpressionBuilder, com.commercetools.api.models.product_search.ProductSearchFacetExpressionBuilder> builder) {
        if (this.facets == null) {
            this.facets = new ArrayList<>();
        }
        this.facets
                .add(builder.apply(com.commercetools.api.models.product_search.ProductSearchFacetExpressionBuilder.of())
                        .build());
        return this;
    }

    /**
     *  <p>Set this field to request <span>facets</span>.</p>
     * @param builder function to build the facets value
     * @return Builder
     */

    public ProductSearchRequestBuilder withFacets(
            Function<com.commercetools.api.models.product_search.ProductSearchFacetExpressionBuilder, com.commercetools.api.models.product_search.ProductSearchFacetExpressionBuilder> builder) {
        this.facets = new ArrayList<>();
        this.facets
                .add(builder.apply(com.commercetools.api.models.product_search.ProductSearchFacetExpressionBuilder.of())
                        .build());
        return this;
    }

    /**
     *  <p>Set this field to request <span>facets</span>.</p>
     * @param builder function to build the facets value
     * @return Builder
     */

    public ProductSearchRequestBuilder addFacets(
            Function<com.commercetools.api.models.product_search.ProductSearchFacetExpressionBuilder, com.commercetools.api.models.product_search.ProductSearchFacetExpression> builder) {
        return plusFacets(
            builder.apply(com.commercetools.api.models.product_search.ProductSearchFacetExpressionBuilder.of()));
    }

    /**
     *  <p>Set this field to request <span>facets</span>.</p>
     * @param builder function to build the facets value
     * @return Builder
     */

    public ProductSearchRequestBuilder setFacets(
            Function<com.commercetools.api.models.product_search.ProductSearchFacetExpressionBuilder, com.commercetools.api.models.product_search.ProductSearchFacetExpression> builder) {
        return facets(
            builder.apply(com.commercetools.api.models.product_search.ProductSearchFacetExpressionBuilder.of()));
    }

    /**
     *  <p>Specify an additional filter on the result of the <code>query</code> after the API calculated <code>facets</code>. This feature assists you in implementing faceted search.</p>
     * @param builder function to build the postFilter value
     * @return Builder
     */

    public ProductSearchRequestBuilder postFilter(
            Function<com.commercetools.api.models.search.SearchQueryBuilder, com.commercetools.api.models.search.SearchQueryBuilder> builder) {
        this.postFilter = builder.apply(com.commercetools.api.models.search.SearchQueryBuilder.of()).build();
        return this;
    }

    /**
     *  <p>Specify an additional filter on the result of the <code>query</code> after the API calculated <code>facets</code>. This feature assists you in implementing faceted search.</p>
     * @param builder function to build the postFilter value
     * @return Builder
     */

    public ProductSearchRequestBuilder withPostFilter(
            Function<com.commercetools.api.models.search.SearchQueryBuilder, com.commercetools.api.models.search.SearchQuery> builder) {
        this.postFilter = builder.apply(com.commercetools.api.models.search.SearchQueryBuilder.of());
        return this;
    }

    /**
     *  <p>Specify an additional filter on the result of the <code>query</code> after the API calculated <code>facets</code>. This feature assists you in implementing faceted search.</p>
     * @param postFilter value to be set
     * @return Builder
     */

    public ProductSearchRequestBuilder postFilter(
            @Nullable final com.commercetools.api.models.search.SearchQuery postFilter) {
        this.postFilter = postFilter;
        return this;
    }

    /**
     *  <p>The search query against <span>searchable Product fields</span>.</p>
     * @return query
     */

    @Nullable
    public com.commercetools.api.models.search.SearchQuery getQuery() {
        return this.query;
    }

    /**
     *  <p>Search text entered by a shopper, matched using the selected <a href="https://docs.commercetools.com/apis/ctp:api:type:ProductSearchUserQueryMode" rel="nofollow">search mode</a>. The <code>semantic</code> and <code>hybrid</code> modes require the <span>AI Product Search Add-On</span>. The <code>lexical</code> mode works on every Project by default. You can combine <code>userQuery</code> with <code>query</code>, <code>postFilter</code>, <code>facets</code>, <code>sort</code>, and pagination. If <code>sort</code> is not set, the results are sorted by <code>userQuery</code> relevance.</p>
     * @return userQuery
     */

    @Nullable
    public com.commercetools.api.models.product_search.ProductSearchUserQuery getUserQuery() {
        return this.userQuery;
    }

    /**
     *  <p>Controls how results to your query are <span>sorted</span>. If not provided, the results are sorted by relevance score in descending order.</p>
     * @return sort
     */

    @Nullable
    public java.util.List<com.commercetools.api.models.search.SearchSorting> getSort() {
        return this.sort;
    }

    /**
     *  <p>The maximum number of search results to be returned in one <span>page</span>.</p>
     * @return limit
     */

    @Nullable
    public Integer getLimit() {
        return this.limit;
    }

    /**
     *  <p>The number of search results to be skipped in the response for <span>pagination</span>.</p>
     * @return offset
     */

    @Nullable
    public Integer getOffset() {
        return this.offset;
    }

    /**
     *  <p>If <code>query</code> specifies an expression for a Product Variant field, set this to <code>true</code> to get additional information for each returned Product about which Product Variants match the search query. For details, see <span>matching variants</span>.</p>
     * @return markMatchingVariants
     */

    @Nullable
    public Boolean getMarkMatchingVariants() {
        return this.markMatchingVariants;
    }

    /**
     *  <p>Controls deprecated data integration <span>with Product Projection parameters</span>. If not set, the result does not include the Product Projection.</p>
     * @return productProjectionParameters
     */
    @Deprecated
    @Nullable
    public com.commercetools.api.models.product_search.ProductSearchProjectionParams getProductProjectionParameters() {
        return this.productProjectionParameters;
    }

    /**
     *  <p>Set this field to request <span>facets</span>.</p>
     * @return facets
     */

    @Nullable
    public java.util.List<com.commercetools.api.models.product_search.ProductSearchFacetExpression> getFacets() {
        return this.facets;
    }

    /**
     *  <p>Specify an additional filter on the result of the <code>query</code> after the API calculated <code>facets</code>. This feature assists you in implementing faceted search.</p>
     * @return postFilter
     */

    @Nullable
    public com.commercetools.api.models.search.SearchQuery getPostFilter() {
        return this.postFilter;
    }

    /**
     * builds ProductSearchRequest with checking for non-null required values
     * @return ProductSearchRequest
     */
    public ProductSearchRequest build() {
        return new ProductSearchRequestImpl(query, userQuery, sort, limit, offset, markMatchingVariants,
            productProjectionParameters, facets, postFilter);
    }

    /**
     * builds ProductSearchRequest without checking for non-null required values
     * @return ProductSearchRequest
     */
    public ProductSearchRequest buildUnchecked() {
        return new ProductSearchRequestImpl(query, userQuery, sort, limit, offset, markMatchingVariants,
            productProjectionParameters, facets, postFilter);
    }

    /**
     * factory method for an instance of ProductSearchRequestBuilder
     * @return builder
     */
    public static ProductSearchRequestBuilder of() {
        return new ProductSearchRequestBuilder();
    }

    /**
     * create builder for ProductSearchRequest instance
     * @param template instance with prefilled values for the builder
     * @return builder
     */
    public static ProductSearchRequestBuilder of(final ProductSearchRequest template) {
        ProductSearchRequestBuilder builder = new ProductSearchRequestBuilder();
        builder.query = template.getQuery();
        builder.userQuery = template.getUserQuery();
        builder.sort = template.getSort();
        builder.limit = template.getLimit();
        builder.offset = template.getOffset();
        builder.markMatchingVariants = template.getMarkMatchingVariants();
        builder.productProjectionParameters = template.getProductProjectionParameters();
        builder.facets = template.getFacets();
        builder.postFilter = template.getPostFilter();
        return builder;
    }

}
