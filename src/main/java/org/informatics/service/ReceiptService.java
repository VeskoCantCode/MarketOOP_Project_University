package org.informatics.service;

import org.informatics.IO_Handling.ReceiptSerializer;
import org.informatics.IO_Handling.ReceiptTextWriter;
import org.informatics.data.Receipt;

public interface ReceiptService {
    void saveAsBinary(Receipt receipt);
    void saveAsText(Receipt receipt);
    void processReceipt(Receipt receipt);
}
