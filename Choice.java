public class Choice {
    private String result;
    private String name;
    private int nextSceneID;

    public Choice(String result, String name, int nextSceneID) {
        this.result = result;
        this.name = name;
        this.nextSceneID = nextSceneID;
    }

    public String getResult() {
        return result;
    }

    public String getName() {
        return name;
    }

    public int getNextSceneID() {
        return nextSceneID;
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

    public void setNextSceneID(int sceneID) {
        if (sceneID < 0) {
            System.out.println("Scene ID cannot be negative.");
        } else {
            this.nextSceneID = sceneID;
        }
    }
}
