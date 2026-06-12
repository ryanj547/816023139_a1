//Ryan Babwah - 816023139
package org.example;
import java.util.ArrayList;

/**
 * The hub that receives packages, packs them into containers,
 * dispatches containers, and produces financial reports.
 */
public class FreightTerminal {

    // DONE M1: These fields are declared but not yet initialised.
    // Your constructor (M2) must initialise them.
    private String terminalName;
    private ArrayList<Package> pendingPackages;
    private ArrayList<Container> activeContainers;
    private ArrayList<Container> dispatchedContainers;

    /**
     * DONE M2: Initialise terminalName and all three ArrayLists.
     */
    public FreightTerminal(String terminalName) {
        // DONE M2
        if (terminalName == null || terminalName.trim().isEmpty()) {
            throw new IllegalArgumentException("Terminal name must not be null or empty");
        }

        this.terminalName = terminalName;
        this.pendingPackages = new ArrayList<>();
        this.activeContainers = new ArrayList<>();
        this.dispatchedContainers = new ArrayList<>();
    }

    /**
     * DONE M4: Add a non-null package to pendingPackages.
     */
    public void receivePackage(Package p) {
        // DONE M4
        if (p != null) {
            this.pendingPackages.add(p);
        }
    }

    /**
     * DONE M4: Return the size of pendingPackages.
     */
    public int getPendingCount() {
        // DONE M4
        return this.pendingPackages.size();
    }

    /**
     * DONE M8: This is the HARD method. Group pending packages by destination.
     *   1. Collect unique destinations in the order they first appear.
     *   2. For each destination, create a new Container (default capacity).
     *   3. Add all pending packages for that destination to the container.
     *   4. Move the container to activeContainers.
     *   5. Clear pendingPackages.
     *   6. Return the number of containers created.
     */
    public int packContainers() {
        ArrayList<String> destinations = new ArrayList<>();
        for (Package p : this.pendingPackages) {
            if (!destinations.contains(p.getDestination())) {
                destinations.add(p.getDestination());
            }
        }

        int containersCreated = 0;

        for (String dest : destinations) {
            Container c = new Container(dest);
            containersCreated++;

            for (Package p : this.pendingPackages) {
                if (p.getDestination().equals(dest)) {
                    c.addPackage(p);
                }
            }

            this.activeContainers.add(c);
        }

        this.pendingPackages.clear();

        return containersCreated;
    }

    /**
     * DONE M9: Move all activeContainers to dispatchedContainers.
     *   Clear activeContainers. Return the count dispatched.
     */
    public int dispatchAll() {
        int countDispatched = this.activeContainers.size();

        this.dispatchedContainers.addAll(this.activeContainers);

        this.activeContainers.clear();

        return countDispatched;
    }

    /**
     * DONE M9: Return the sum of getTotalRevenue() across all
     *   dispatched containers.
     */
    public double getTotalRevenue() {
        double totalRevenue = 0.0;
        for (Container c : this.dispatchedContainers) {
            totalRevenue += c.getTotalRevenue();
        }
        return totalRevenue;
    }

    /**
     * DONE M9: Return the sum of getPackageCount() across all
     *   dispatched containers.
     */
    public int getTotalPackagesShipped() {
        int totalPackages = 0;
        for (Container c : this.dispatchedContainers) {
            totalPackages += c.getPackageCount();
        }
        return totalPackages;
    }

    /**
     * DONE M9: Search pending, active containers, and dispatched
     *   containers for a package with the given tracking ID.
     *   Return the Package or null if not found.
     */
    public Package findPackage(String trackingId) {
        for (Package p : this.pendingPackages) {
            if (p.getTrackingId().equals(trackingId)) {
                return p;
            }
        }

        for (Container c : this.activeContainers) {
            for (Package p : c.getPackages()) {
                if (p.getTrackingId().equals(trackingId)) {
                    return p;
                }
            }
        }

        for (Container c : this.dispatchedContainers) {
            for (Package p : c.getPackages()) {
                if (p.getTrackingId().equals(trackingId)) {
                    return p;
                }
            }
        }

        return null;
    }

    /**
     * Returns the list of active containers (for printing manifests in Driver).
     */
    public ArrayList<Container> getActiveContainers() {
        return activeContainers;
    }

    /**
     * TODO M10: Print the formatted daily report.
     * Format:
     *   === Daily Report: Port of Spain Hub ===
     *   Packages received:  12
     *   Containers packed:  5
     *   Packages shipped:   12
     *   Total revenue:      $3248.50
     *
     *   Revenue by destination:
     *     Trinidad:    $199.50 (3 packages)
     *     Barbados:    $1403.00 (3 packages)
     *     ...
     */
    public void printDailyReport() {
        int packagesShipped = this.getTotalPackagesShipped();
        int containersPacked = this.dispatchedContainers.size() + this.activeContainers.size();

        // Packages received equals everything shipped plus anything currently left in active or pending states
        int packagesReceived = packagesShipped + this.pendingPackages.size();
        for (Container c : this.activeContainers) {
            packagesReceived += c.getPackageCount();
        }

        // 1. Print header and general inventory metrics
        System.out.println("=== Daily Report: " + this.terminalName + " ===");
        System.out.println("Packages received: " + packagesReceived);
        System.out.println("Containers packed: " + containersPacked);
        System.out.println("Packages shipped: " + packagesShipped);

        // 2. Print financial overview rounded cleanly to 2 decimal places
        System.out.printf("Total revenue: $%.2f%n", this.getTotalRevenue());
        System.out.println("Revenue by destination:");

        // 3. Loop through dispatched containers and print the aligned destination breakdown
        for (Container c : this.dispatchedContainers) {
            String destinationLabel = c.getDestination() + ":";
            System.out.printf("  %-12s $%.2f (%d packages)%n",
                    destinationLabel,
                    c.getTotalRevenue(),
                    c.getPackageCount()
            );
        }
    }
}