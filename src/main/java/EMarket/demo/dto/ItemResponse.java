package EMarket.demo.dto;


import java.time.LocalDateTime;


public class ItemResponse {
    private Long id;

    private String name;

    private Double price;

    private String description;

    private LocalDateTime submissionTime;

    private String photoUrl;

    public ItemResponse() {
    }

    public ItemResponse(Long id, String name, Double price,
                        String description, LocalDateTime submissionTime,
                        String photoUrl) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
        this.submissionTime = submissionTime;
        this.photoUrl = photoUrl;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getSubmissionTime() { return submissionTime; }
    public void setSubmissionTime(LocalDateTime submissionTime) { this.submissionTime = submissionTime; }

    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String photoUrl) { this.photoUrl = photoUrl; }
}
