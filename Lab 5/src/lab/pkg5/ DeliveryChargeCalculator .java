class DeliveryChargeCalculator {

    // 1. base only
    double calculateCharge(double baseCharge) {
        return baseCharge;
    }

    // 2. base + distance
    double calculateCharge(double baseCharge, double distanceKm) {
        return baseCharge + (distanceKm * 100.0);
    }

    // 3. base + distance + weight
    double calculateCharge(double baseCharge, double distanceKm, double weightKg) {
        return baseCharge + (distanceKm * 100.0) + (weightKg * 50.0);
    }

    // 4. base + express
    double calculateCharge(double baseCharge, boolean expressDelivery) {
        if (expressDelivery) {
            return baseCharge + 500.0;
        }
        return baseCharge;
    }
}

