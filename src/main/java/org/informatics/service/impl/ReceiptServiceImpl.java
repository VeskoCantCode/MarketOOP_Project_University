package org.informatics.service.impl;

import org.informatics.IO_Handling.ReceiptSerializer;
import org.informatics.IO_Handling.ReceiptTextWriter;
import org.informatics.data.Receipt;


public class ReceiptServiceImpl implements org.informatics.service.ReceiptService {
    private final ReceiptSerializer serializer;
    private final ReceiptTextWriter textWriter;

    public ReceiptServiceImpl(ReceiptSerializer serializer, ReceiptTextWriter textWriter) {
        this.serializer = serializer;
        this.textWriter = textWriter;
    }

    public ReceiptServiceImpl() {
        this(new ReceiptSerializer(), new ReceiptTextWriter());
    }

    @Override
    public void processReceipt(Receipt receipt) {
        saveAsBinary(receipt);
        saveAsText(receipt);
    }

    @Override
    public void saveAsText(Receipt receipt) {
        textWriter.writeToTextFile(receipt.toString(),
                "receipt_" + receipt.getReceiptNumber() + ".txt");
    }

    @Override
    public void saveAsBinary(Receipt receipt) {
        serializer.serialize(receipt,
                "receipt_" + receipt.getReceiptNumber() + ".ser");
    }
}
