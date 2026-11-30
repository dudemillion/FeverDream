public class Choice {
    private String result;
    private String name;

    public Choice(String result, String name) {
        this.result = result;
        this.name = name;
    }

    public String getResult() {
        return result;
    }

    public String getName() {
        return name;
    }

    public void setResult(String result) {
        if (!result.isEmpty()) {
            this.result = result;
        } else {
            System.out.println("Choice result cannot be empty.");
        }
    }

    public void setName(String name) {
        if (!name.isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Choice name cannot be empty");
        }
    }
}
