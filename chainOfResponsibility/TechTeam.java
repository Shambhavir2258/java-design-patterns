public class TechTeam implements CustomerSupportHandler{
    public void handleRequest(Issue issue) {
        if(issue.getPriority().equals("LEVEL3")){
            // Tech team code
            System.out.println("Tech team resolved the issue");
            issue.setStatus("SUCCESS");
        }else{
            System.out.println("Issue could not get resolved");
            issue.setStatus("FAILED");
        }

    }
}