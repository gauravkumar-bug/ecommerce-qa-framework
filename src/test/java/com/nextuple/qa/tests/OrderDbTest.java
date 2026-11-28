package com.nextuple.qa.tests;

import com.nextuple.qa.utils.DbHelper;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class OrderDbTest {
    private DbHelper db;

    @BeforeMethod(alwaysRun = true)
    public void init() throws Exception { db = new DbHelper(); }

    @AfterMethod(alwaysRun = true)
    public void close() throws Exception { db.close(); }

    @Test(groups = "db", description = "TC_DB_01 order is created and stock reduces")
    public void placeOrderReducesStock() throws Exception {
        int orderId = db.placeOrder(1, 4);
        Assert.assertEquals(db.getOrderStatus(orderId), "CREATED");
        Assert.assertEquals(db.getStock(1), 6);
    }

    @Test(groups = "db", expectedExceptions = IllegalStateException.class,
          description = "TC_DB_02 cannot order more than stock")
    public void outOfStock() throws Exception {
        db.placeOrder(2, 99);
    }

    @Test(groups = "db", description = "TC_DB_03 cancel restores stock")
    public void cancelRestoresStock() throws Exception {
        int orderId = db.placeOrder(1, 3);
        db.cancelOrder(orderId);
        Assert.assertEquals(db.getOrderStatus(orderId), "CANCELLED");
        Assert.assertEquals(db.getStock(1), 10);
    }

    @Test(groups = "db", expectedExceptions = IllegalStateException.class,
          description = "TC_DB_04 cannot cancel after shipment")
    public void cancelAfterShipmentFails() throws Exception {
        int orderId = db.placeOrder(1, 1);
        db.updateStatus(orderId, "SHIPPED");
        db.cancelOrder(orderId);
    }

    @Test(groups = "db", description = "TC_DB_05 status flow CREATED to SHIPPED to DELIVERED")
    public void statusFlow() throws Exception {
        int orderId = db.placeOrder(1, 1);
        db.updateStatus(orderId, "SHIPPED");
        Assert.assertEquals(db.getOrderStatus(orderId), "SHIPPED");
        db.updateStatus(orderId, "DELIVERED");
        Assert.assertEquals(db.getOrderStatus(orderId), "DELIVERED");
    }
}
