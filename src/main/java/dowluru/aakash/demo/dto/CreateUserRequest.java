package dowluru.aakash.demo.dto;

public class CreateUserRequest {
    private String name;
    private String animeName;
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getAnimeName() {
        return animeName;
    }
    public void setAnimeName(String animeName) {
        this.animeName = animeName;
    }
}