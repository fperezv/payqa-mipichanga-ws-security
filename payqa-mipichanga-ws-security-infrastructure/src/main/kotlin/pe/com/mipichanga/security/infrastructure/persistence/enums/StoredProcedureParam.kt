package pe.com.mipichanga.security.infrastructure.persistence.enums

enum class StoredProcedureParam(val key: String) {

    PAGE("_page"),
    SIZE("_size"),
    SORT_ORDER("_sortOrder"),
    SORT_COLUMN("_sortColumn"),
    FILTER("_filter"),
    TOTAL("_total"),
    ID("_id");

}