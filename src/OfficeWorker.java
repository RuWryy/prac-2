public class OfficeWorker {
    private static int count;
    private final String department;
    private static int nextId = 1;
    private int id;
    private String name;
    private String position;
    public OfficeWorker(){
        count++;
        this.id = nextId++;
        this.name = "";
        this.position = "";
        this.department = "Interns";
    }
    public OfficeWorker( String name, String position, String department){
        count++;
        this.id = nextId++;
        this.name = name;
        this.position = position;
        this.department = department;
    }
    public String getDepartment(){
        return department;
    }
    public String getName() {
        return name;
    }
    public String getPosition() {
        return position;
    }
    public int getIdinc(){
        return id;
    }
    public static int getCount(){
        return count;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setPosition(String position) {
        this.position = position;
    }
}
