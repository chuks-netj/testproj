package model.enums.InventoryEnums.DocumentLibrary;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum DocumentLibraryFilter
{
    ALL("ALL"),
    FILE_NAME("FILE_NAME"),
    DATE_CREATED("DATE_CREATED"),
    FILE_TYPE("FILE_TYPE"),
    TAGS("TAGS");

    private final String documentLibraryFilter;
}
