class OrderSystem {
    static void takeOrder() {
        System.out.println("OrderSystem: Order received.");
        InventoryCheck.validate();
    }
}

class InventoryCheck {
    static void validate() {
        System.out.println("InventoryCheck: Verifying stock levels...");
        WareHouse.fetchFromAisle();
    }
}

class WareHouse {
    static void fetchFromAisle() {
        System.out.println("WareHouse: Item retrieved from Aisle 4B.");
        PackagingUnit.packItem();
    }
}

class PackagingUnit {
    static void packItem() {
        System.out.println("PackagingUnit: Item secured in eco-friendly box.");
        LabelGenerator.printLabel();
    }
}

class LabelGenerator {
    static void printLabel() {
        System.out.println("LabelGenerator: Shipping label generated and attached.");
        CarrierService.pickUpPackage();
    }
}

class CarrierService {
    static void pickUpPackage() {
        System.out.println("CarrierService: Package picked up by courier.");
        HubRouter.sortToZipCode();
    }
}

class HubRouter {
    static void sortToZipCode() {
        System.out.println("HubRouter: Sorting package to regional hub.");
        DispatchVehicle.outForDelivery(); // Corrected 'outOfDelivery' to 'outForDelivery'
    }
}

class DispatchVehicle {
    static void outForDelivery() {
        System.out.println("DispatchVehicle: Package loaded onto delivery van.");
        DeliveryAgent.reachDoorStep();
    }
}

class DeliveryAgent {
    static void reachDoorStep() {
        System.out.println("DeliveryAgent: Agent has arrived at the destination.");
        SignaturePortal.collectESign();
    }
}

class SignaturePortal {
    static void collectESign() {
        System.out.println("SignaturePortal: E-Signature collected. Delivery Complete!");
    }
}