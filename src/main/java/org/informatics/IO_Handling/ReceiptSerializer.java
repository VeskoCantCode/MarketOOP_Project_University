package org.informatics.IO_Handling;

import org.informatics.data.Receipt;
import org.informatics.exceptions.ReceiptPersistenceException;

import java.io.*;

public class ReceiptSerializer {
    public void serialize(Receipt receipt, String fileName) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(fileName))) {

            oos.writeObject(receipt);

        } catch (IOException e) {
            throw new ReceiptPersistenceException("Failed to serialize receipt to: " + fileName, e);
        }
    }

    public Receipt deserialize(String fileName) {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(fileName))) {

            return (Receipt) ois.readObject();

        } catch (IOException | ClassNotFoundException e) {
            throw new ReceiptPersistenceException("Failed to deserialize receipt from: " + fileName, e);
        }
    }
}
