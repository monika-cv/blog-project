package com.Blog1.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "blog_info") // standardized table name
public class BlogInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "topic")
    private String topic;

    @Column(name = "blog_title")
    private String title;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "blog_date")
    private Date date;

    @Column(name = "blog_content", length = 2000)
    private String content;

    // --- Constructors ---

    // Default constructor
    public BlogInfo() {}

    // Constructor for tests or manual ID setting
    public BlogInfo(Long id, String name, String topic, String title, String content, Date date) {
        this.id = id;
        this.name = name;
        this.topic = topic;
        this.title = title;
        this.content = content;
        this.date = (date != null) ? date : new Date();
    }

    // Constructor without ID (for new blog creation)
    public BlogInfo(String name, String topic, String title, String content, Date date) {
        this.name = name;
        this.topic = topic;
        this.title = title;
        this.content = content;
        this.date = (date != null) ? date : new Date();
    }
    public BlogInfo(Long id, String name, Date date, String topic, String content) {
        this.id = id;
        this.name = name;
        this.topic = topic;
       // this.title = title;
        this.content = content;
        this.date = (date != null) ? date : new Date();
    }
    

    // Constructor with only title and content (for quick tests)
   public BlogInfo(String title, String content) {
        this.title = title;
        this.content = content;
        this.date = new Date();
    }

    // --- Getters & Setters ---
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getTopic() {
        return topic;
    }
    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public Date getDate() {
        return date;
    }
    public void setDate(Date date) {
        this.date = date;
    }

    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }
}
