package FitnessClub.club.app;

import FitnessClub.club.model.*;

public class Main {

    public static void main(String[] args) {

        Membership[] members = new Membership[4];

        members[0] = new BasicMembership("Asha", 3);
        members[1] = new BasicMembership("Ravi");
        members[2] = new PremiumMembership("Meera", 6);
        members[3] = new PremiumMembership("Karan", 12);

        for (Membership m : members) {
            System.out.println("Created: " + m.receipt());
        }

        try {
            Membership tina = new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        Membership m = members[2];

        if (m instanceof Freezable) {
            try {
                ((Freezable) m).freeze(20);
                System.out.println(m.getName() + ": frozen "
                        + ((Freezable) m).getFrozenDays() + " day(s)");
            } catch (FreezeLimitException e) {
                System.out.println(m.getName() + ": " + e.getMessage());
            }
        }

        m = members[2];

        if (m instanceof Freezable) {
            try {
                ((Freezable) m).freeze(15);
                System.out.println(m.getName() + ": frozen "
                        + ((Freezable) m).getFrozenDays() + " day(s)");
            } catch (FreezeLimitException e) {
                System.out.println(m.getName() + ": " + e.getMessage());
            }
        }

        m = members[3];

        if (m instanceof Freezable) {
            try {
                ((Freezable) m).freeze(30);
                System.out.println(m.getName() + ": frozen "
                        + ((Freezable) m).getFrozenDays() + " day(s)");
            } catch (FreezeLimitException e) {
                System.out.println(m.getName() + ": " + e.getMessage());
            }
        }

        m = members[0];

        if (m instanceof Freezable) {
            try {
                ((Freezable) m).freeze(10);
            } catch (FreezeLimitException e) {
                System.out.println(m.getName() + ": " + e.getMessage());
            }
        } else {
            System.out.println(m.getName()
                    + ": freezing not available for " + m.type());
        }

        double total = 0;

        for (Membership member : members) {
            total += member.totalFee();
        }

        System.out.println("Memberships created: "
                + Membership.getCreated());

        System.out.println("Total fees: Rs. "
                + String.format("%.2f", total));
    }
}
