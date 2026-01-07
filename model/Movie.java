package model;

public class Movie {
    private String id;
    private String title;
    private String description;
    private String genre;
    private double rating;
    private String imageUrl;
    private boolean nowShowing;
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getGenre() {
		return genre;
	}
	public void setGenre(String genre) {
		this.genre = genre;
	}
	public double getRating() {
		return rating;
	}
	public void setRating(double rating) {
		this.rating = rating;
	}
	public String getImageUrl() {
		return imageUrl;
	}
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}
	public boolean isNowShowing() {
		return nowShowing;
	}
	public void setNowShowing(boolean nowShowing) {
		this.nowShowing = nowShowing;
	}
    
    
}