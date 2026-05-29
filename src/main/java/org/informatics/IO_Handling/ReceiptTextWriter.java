package org.informatics.IO_Handling;

import org.informatics.exceptions.ReceiptPersistenceException;

public class ReceiptTextWriter {
        public void writeToTextFile(String content, String fileName) {
            try (java.io.FileWriter writer = new java.io.FileWriter(fileName)) {
                writer.write(content);
            } catch (java.io.IOException e) {
                throw new ReceiptPersistenceException("Failed to write receipt text file: " + fileName, e);
            }
        }
}
