package com.systemdesign.Amazon.Locker.Service;

import com.systemdesign.Amazon.Locker.Service.enums.LockerSize;
import com.systemdesign.Amazon.Locker.Service.enums.NotificationType;
import com.systemdesign.Amazon.Locker.Service.model.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class AmazonLockerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AmazonLockerServiceApplication.class, args);
    }

    public static void driver(String[] args) {


        // 1. Create Locker Service
        LockerService lockerService = new LockerService();

        // 2. Create Locker Location + Lockers
        LockerLocation loc1 = new LockerLocation(
                "LOC001",
                "DLF Cyber Hub, Gurgaon",
                "28.4944,77.0883",
                "9AM-11PM"
        );

        Locker l1 = new Locker("L001", LockerSize.M, loc1);
        Locker l2 = new Locker("L002", LockerSize.L, loc1);

        loc1.addLocker(l1);
        loc1.addLocker(l2);

        lockerService.addLocation(loc1);

        // 3. Create Customer
        Customer customer = new Customer(
                "C001",
                "Aman Shah",
                "9876543210",
                "aman@example.com"
        );

        // 4. Create Items for Order
        List<Item> items = List.of(
                new Item("I001", "Bluetooth Earbuds", 1),
                new Item("I002", "Charging Cable", 2)
        );

        // 5. Customer places Order
        Order order = customer.placeOrder(items, loc1);
        System.out.println("Order placed with ID: " + order.getOrderId());

        // 6. Delivery Person assigned
        DeliveryPerson dp = new DeliveryPerson("DP001");

        // 7. Create LockerPackage for the Order
        LockerPackage lockerPackage = new LockerPackage(
                "PKG001",
                LockerSize.M,
                order,
                false,
                loc1.getLocationId(),
                dp
        );

        // 8. Assign package to a locker (LockerService)
        Locker assignedLocker = lockerService.assignPackageToLocker(lockerPackage);

        if (assignedLocker != null) {
            System.out.println("Package assigned to locker: " + assignedLocker.getLockerId());
        } else {
            System.out.println("No available locker of required size.");
            return;
        }

        // 9. Send Notification: Package delivered
        Notification deliveryNotification = new Notification(
                NotificationType.DELIVERY,
                "Your package is delivered. Use code: " + lockerPackage.getAccessCode(),
                order,
                assignedLocker,
                customer
        );

        lockerService.sendNotification(deliveryNotification);

        // 10. Customer retrieves package (simulated)
        System.out.println("\nCustomer attempting pickup...");
        if (lockerPackage.isAccessCodeValid()) {
            System.out.println("Access code valid. Package retrieved!");
            assignedLocker.clearPackage();
        } else {
            System.out.println("Access code expired!");
        }

        // 11. Customer requests return
        System.out.println("\nCustomer requesting return...");
        customer.requestReturn(order);

        System.out.println("Return Requested: " + order.isReturnRequested());

        // 12. Delivery person picks up return package
        LockerPackage returnPackage = new LockerPackage(
                "PKG002",
                LockerSize.M,
                order,
                true,
                loc1.getLocationId(),
                dp
        );

        Locker returnLocker = lockerService.assignPackageToLocker(returnPackage);
        if (returnLocker != null) {
            System.out.println("Return package placed in locker: " + returnLocker.getLockerId());
        }

        // Simulate DP picking up return
        System.out.println("\nDelivery person picking up return...");
        dp.pickUpReturn(returnPackage, returnLocker);

        System.out.println("Return package picked up successfully.");
    }

}
