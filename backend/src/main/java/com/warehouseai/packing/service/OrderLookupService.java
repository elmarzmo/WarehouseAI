
package com.warehouseai.packing.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.warehouseai.packing.document.PackingItem;

@Service
public class OrderLookupService {

    public List<PackingItem> findItemsByToteBarcode(String toteBarcode) {

        List<PackingItem> items = new ArrayList<>();

        if ("TOTE-001".equals(toteBarcode)) {

            PackingItem item1 = new PackingItem();
            item1.setProductId("PROD-001");
            item1.setProductName("Shampoo 250ml");
            item1.setExpectedQuantity(2);

            PackingItem item2 = new PackingItem();
            item2.setProductId("PROD-002");
            item2.setProductName("Conditioner 250ml");
            item2.setExpectedQuantity(1);

            items.add(item1);
            items.add(item2);

        } else {
            throw new IllegalArgumentException(
                    "No order found for tote barcode: " + toteBarcode);
        }

        return items;
    }
}
