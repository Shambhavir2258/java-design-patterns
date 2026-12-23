public class Main{
    public static void main(String[] args){
        Issue issue = new Issue("LEVEL3", "INITIATED");
        Client client = new Client(new Chatbot(new CustomerExecutive(new TechTeam())));
        client.raiseIssue(issue);
        System.out.println(issue.getStatus());
        System.out.println(issue.getPriority());


        


    }
}