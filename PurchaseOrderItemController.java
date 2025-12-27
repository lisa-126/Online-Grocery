package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.service.PurchaseOrderItemService;

@RestController
@RequestMapping("/api/purchase-order-items")
public class PurchaseOrderItemController {

    @Autowired
    private PurchaseOrderItemService service;

    @PostMapping
    public ResponseEntity<PurchaseOrderItem> add(@RequestBody PurchaseOrderItem item) {
        return new ResponseEntity<>(service.addPurchaseOrderItem(item), HttpStatus.CREATED);
    }

    @GetMapping("/order/{id}")
    public ResponseEntity<List<PurchaseOrderItem>> getByOrderId(@PathVariable int id) {
        return ResponseEntity.ok(service.getItemsByOrderId(id));
    }
}
