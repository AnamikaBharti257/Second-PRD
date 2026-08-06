package PlacementReadinessEvaluator.src;

public class Main {

    public static void main(String[] args) {
        String studentName = "Anamika Bharti";
        double academicPercentage = 80;
        double attendancePercentage = 75;
        int activeBacklogs = 0;
        boolean projectCompleted = true;
        int communicationScore = 85;
        int aptitudeScore = 90;

        boolean academicEligible = academicPercentage >= 60;
        boolean attendanceEligible = attendancePercentage >= 75;
        boolean backlogEligible = activeBacklogs == 0;
        boolean projectEligible = projectCompleted;
        boolean communicationEligible = communicationScore >= 60;
        boolean aptitudeEligible = aptitudeScore >= 60;

        boolean placementReady = academicEligible && attendanceEligible
                && backlogEligible && projectEligible
                && communicationEligible && aptitudeEligible;

        System.out.println("PLACEMENT READINESS REPORT");
        System.out.println();

        System.out.println("Student Name: " + studentName);
        System.out.println("Academic Status: " + (academicEligible ? "Eligible" : "Not Eligible"));
        System.out.println("Attendance Status: " + (attendanceEligible ? "Eligible" : "Not Eligible"));
        System.out.println("Backlog Status: " + (backlogEligible ? "Eligible" : "Not Eligible"));
        System.out.println("Project Status: " + (projectCompleted ? "Completed" : "Not Completed"));
        System.out.println("Communication Status: " + (communicationEligible ? "Eligible" : "Needs Improvement"));
        System.out.println("Aptitude Status: " + (aptitudeEligible ? "Eligible" : "Needs Improvement"));

        System.out.println();

        if (placementReady) {
            System.out.println("Final Result: PLACEMENT READY");
            System.out.println("Message: All placement requirements are satisfied.");
        } else {
            System.out.println("Final Result: NOT PLACEMENT READY");
            System.out.println();
            System.out.println("Areas to Improve:");

            if (!academicEligible) {
                System.out.println("Academic Percentage");
            }
            if (!attendanceEligible) {
                System.out.println("Attendance");
            }
            if (!backlogEligible) {
                System.out.println("Backlogs");
            }
            if (!projectCompleted) {
                System.out.println("Project Completion");
            }
            if (!communicationEligible) {
                System.out.println("Communication Score");
            }
            if (!aptitudeEligible) {
                System.out.println("Aptitude Score");
            }
        }

    }
}
