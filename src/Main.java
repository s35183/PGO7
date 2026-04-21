public class Main {
    public static void main(String[] args) {
        MembershipPlan myGymPlan = new GymMembershipPlan(
                "GYM-001", "Illia", 6, 100.0, true, 12, true
        );

        System.out.println(myGymPlan.toString());
        myGymPlan.printSummary();

        if (myGymPlan instanceof Freezable f) {
            System.out.println("can tis plan be freezed? " + f.canFreeze());
        }
    }
}