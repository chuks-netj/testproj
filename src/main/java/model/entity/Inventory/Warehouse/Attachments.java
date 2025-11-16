package model.entity.Inventory.Warehouse;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class Attachments
{
    private byte[] pdpPOVersion;
    private byte[] buyerDocuments;

    private String fileName;
    private String fileType;
    private String fileSize;
}
