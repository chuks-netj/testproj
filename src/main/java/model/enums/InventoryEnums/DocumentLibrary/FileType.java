package model.enums.InventoryEnums.DocumentLibrary;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum FileType
{
    PDF("PDF"),
    JPG("JPG"),
    JPEG("JPEG");

    private final String fileType;
}