package HW_7_12_26;

public class Program {
    private String name;
    private int size;

    public Program(String name, int size){
        this.name = name;
        this.size = size;
    }

    public String getName() {return this.name; }
    public void setName(String name){ this.name = name;}

    public int getSize() {return this.size;}
    public int setSize(int size) {return this.size;}

    public void install(){
        System.out.println("Installing program " + name);
    }
    public void run() {
        System.out.println("Running program " + name);
    }
}
