package com.renhang.iot.project.entity.param;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author zhangpenghui
 * @date 17/12/8 15:43
 * @since v1.0.0
 */
public class QueryParam {

    /**
     * 起始索引
     */
    private Integer start;

    /**
     * 当前页
     */
    private Integer currentPage = 1;

    /**
     * 每页大小
     */
    private int pageSize = 20;

    /**
     * 启用分页(默认不启用)
     */
    private Boolean enablePaging = Boolean.FALSE;

    /**
     * 查询条件
     */
    private Map<String, Object> condition = new HashMap<>();

    /**
     * 排序条件
     */
    private LinkedHashMap<String, String> orderBy = new LinkedHashMap<>();

    /**
     * 查询语句片段
     */
    private String whereSql;

    /**
     * 分组条件
     */
    private String groupBy;

    /**
     * 搜索条件
     */
    private SearchParam search;

    public Integer getCurrentPage() {
        return currentPage;
    }

    public QueryParam setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }

    public Integer getStart() {
        return start == null ? 0 : start;
    }

    public QueryParam setStart(Integer start) {
        this.start = start;
        return this;
    }

    public int getPageSize() {
        return pageSize;
    }

    public QueryParam setPageSize(int pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public Boolean getEnablePaging() {
        return enablePaging;
    }

    public QueryParam setEnablePaging(Boolean enablePaging) {
        this.enablePaging = enablePaging;
        return this;
    }

    public Map<String, Object> getCondition() {
        return condition;
    }

    public void setCondition(Map<String, Object> condition) {
        this.condition = condition;
    }

    public LinkedHashMap<String, String> getOrderBy() {
        return orderBy;
    }

    public QueryParam setOrderBy(LinkedHashMap<String, String> orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getWhereSql() {
        return whereSql;
    }

    public void setWhereSql(String whereSql) {
        this.whereSql = whereSql;
    }

    public String getGroupBy() {
        return groupBy;
    }

    public QueryParam setGroupBy(String groupBy) {
        this.groupBy = groupBy;
        return this;
    }

    public SearchParam getSearch() {
        return search;
    }

    public QueryParam setSearch(SearchParam search) {
        this.search = search;
        return this;
    }


    @Override
    public String toString() {
        return "QueryParam{" +
                "start=" + start +
                ", pageSize=" + pageSize +
                ", enablePaging=" + enablePaging +
                ", condition=" + condition +
                ", orderBy=" + orderBy +
                ", whereSql='" + whereSql + '\'' +
                ", groupBy='" + groupBy + '\'' +
                ", search=" + search +
                '}';
    }

}
