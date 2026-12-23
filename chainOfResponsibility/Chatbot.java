public class Chatbot implements CustomerSupportHandler{
    private CustomerSupportHandler customerSupportHandler;
    public Chatbot(CustomerSupportHandler customerSupportHandler){
        this.customerSupportHandler = customerSupportHandler;
    }
    public void handleRequest(Issue issue){
        if(issue.getPriority().equals("LEVEL1")){
            // CHATBOT LOGIC
            System.out.println("Issue resolved by chatbot");
            issue.setStatus("SUCCESS");
        }else{
            issue.setStatus("PENDING");
            customerSupportHandler.handleRequest(issue);
            
        }

    }
}