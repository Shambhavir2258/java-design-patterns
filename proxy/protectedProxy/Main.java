public class Main{
    public static void main(String[] args){
        Database db = new Databaseproxy("ADMI");
        db.delete();
    }
}