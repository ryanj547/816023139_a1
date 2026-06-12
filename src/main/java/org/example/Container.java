//Ryan Babwah - 816023139
package org.example;
import java.util.ArrayList;

/**
 * Represents a shipping container bound for a single destination.
 * Holds packages and enforces a maximum weight capacity.
 */
public class Container {

    // DONE M1: Initialise this static counter to 1.
    private static int nextContainerId = 1;

    // DONE M1: These fields are declared but not yet assigned.
    // Your constructors (M2, M3) must assign them.
    private String containerId;
    private String destination;
    private double maxWeightKg;
    private ArrayList<Package> packages;

    /**
     * Full constructor with destination and max weight.
     * DONE M2: Implement this constructor.
     *   - Validate: destination non-null, maxWeightKg > 0
     *   - Auto-assign containerId using String.format("CNT-%03d", nextContainerId)
     *   - Increment nextContainerId
     *   - Initialise the packages ArrayList
     */
    public Container(String destination, double maxWeightKg) {
        // DONE M2
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("Destination must not be null or empty");
        }

        if (maxWeightKg <= 0) {
            throw new IllegalArgumentException("Maximum weight capacity must be greater than zero");
        }

        this.containerId = String.format("CNT-%03d", nextContainerId);

        nextContainerId++;

        this.destination = destination;
        this.maxWeightKg = maxWeightKg;
        this.packages = new ArrayList<>();
    }

    /**
     * Convenience constructor: default capacity of 500 kg.
     * DONE M3: Chain to the 2-param constructor using this(...)
     */
    public Container(String destination) {
        // DONE M3: Write the this(...) call here
        this(destination, 500.0);
    }

    // --- Getters ---
    // DONE M4: Write getters for containerId, destination, maxWeightKg
    public String getContainerId() {
        return this.containerId;
    }

    public String getDestination() {
        return this.destination;
    }

    public double getMaxWeightKg() {
        return this.maxWeightKg;
    }

    /**
     * DONE M8: Add a package to this container.
     *   Return false if: p is null, p's destination does not match, or
     *   adding p would exceed maxWeightKg.
     *   Return true on success.
     */
    public boolean addPackage(Package p) {
        if (p == null) {
            return false;
        }

        if (!p.getDestination().equals(this.destination)) {
            return false;
        }

        if (this.getCurrentWeightKg() + p.getWeightKg() > this.maxWeightKg) {
            return false;
        }

        this.packages.add(p);
        return true;
    }

    /**
     * DONE M8: Return the sum of all packages' weightKg.
     */
    public double getCurrentWeightKg() {
        double totalWeight = 0.0;
        for (Package p : this.packages) {
            totalWeight += p.getWeightKg();
        }
        return totalWeight;
    }

    /**
     * DONE M8: Return maxWeightKg - getCurrentWeightKg()
     */
    public double getRemainingCapacityKg() {
        return this.maxWeightKg - this.getCurrentWeightKg();
    }

    /**
     * DONE M8: Return the number of packages in this container.
     */
    public int getPackageCount() {
        return this.packages.size();
    }

    /**
     * DONE M8: Return the sum of all packages' getShippingCost().
     */
    public double getTotalRevenue() {
        double totalRevenue = 0.0;

        for (Package p : this.packages) {
            totalRevenue += p.getShippingCost();
        }

        return totalRevenue;
    }

    /**
     * DONE M9: Build and return the multi-line manifest string.
     * Format:
     *   === CNT-001 -> Trinidad (3 packages, 17.00 / 500.00 kg) ===
     *     PKG-0001  Alice -> Bob  Trinidad  5.00 kg  $40.00
     *     PKG-0005  Ivy -> Jack  Trinidad  8.00 kg  $95.00  [FRAGILE]
     *     ...
     *     Container revenue: $199.50
     * Each package line is indented with 2 spaces.
     * Use StringBuilder and String.format.
     */
    public String getManifest() {
        StringBuilder sb = new StringBuilder();

        sb.append(String.format("=== %s -> %s (%d packages, %.2f / %.2f kg) ===\n",
                this.containerId,
                this.destination,
                this.packages.size(),
                this.getCurrentWeightKg(),
                this.maxWeightKg
        ));

        for (Package p : this.packages) {
            sb.append("  ").append(p.toString()).append("\n");
        }

        sb.append(String.format("  Container revenue: $%.2f\n", this.getTotalRevenue()));

        return sb.toString();
    }

    /**
     * Returns the list of packages (needed by FreightTerminal.findPackage).
     */
    public ArrayList<Package> getPackages() {
        return this.packages;
    }

    /**
     * DONE M9: Return a one-line summary:
     *   "CNT-001 -> Trinidad [3 packages, 17.00 / 500.00 kg]"
     */
    @Override
    public String toString() {
        return String.format("%s -> %s [%d packages, %.2f / %.2f kg]",
                this.containerId,
                this.destination,
                this.packages.size(),
                this.getCurrentWeightKg(),
                this.maxWeightKg
        );
    }
}