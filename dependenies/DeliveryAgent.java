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