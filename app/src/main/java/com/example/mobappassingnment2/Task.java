package com.example.mobappassingnment2;

public class Task{
    private String title;
    private String description;
    private String category;
    private String status;

    public Task(String title, String description, String category, String status) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.status = status;
    }

    public String getTitle() {
        return title;
    }
    public String getDescription() {
        return description;
    }
    public String getCategory() {
        return category;
    }
    public String getStatus() {
        return status;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    // Convert to string for SharedPreferences
    public String serialize() {
        return title + "||" + description + "||" + category + "||" + status;
    }

    // Convert from string
    public static Task deserialize(String data) {
        String[] parts = data.split("\\|\\|", 4);
        return new Task(
                parts.length > 0 ? parts[0] : "Untitled",
                parts.length > 1 ? parts[1] : "",
                parts.length > 2 ? parts[2] : "general",
                parts.length > 3 ? parts[3] : "pending"
        );
    }
}
