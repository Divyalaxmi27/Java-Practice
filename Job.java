public class Job {
    private int jobId;
    private String jobTitle;
    private String companyName;
    private String location;
    private String description;

    public Job(int jobId, String jobTitle,
               String companyName, String location,
               String description) {

        this.jobId = jobId;
        this.jobTitle = jobTitle;
        this.companyName = companyName;
        this.location = location;
        this.description = description;
    }

    public void displayJob() {
        System.out.println("Job ID: " + jobId);
        System.out.println("Job Title: " + jobTitle);
        System.out.println("Company: " + companyName);
        System.out.println("Location: " + location);
        System.out.println("Description: " + description);
    }

    public static void main(String[] args) {
        Job job = new Job(101, "Java Developer",
                "ABC Technologies", "Chennai",
                "Java Backend Development");

        job.displayJob();
    }
}
