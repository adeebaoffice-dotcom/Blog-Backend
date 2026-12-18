/*package com.BlogApplication.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Generated;

@Entity
@Data
public class post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private  String title;
    @Column(length = 5000)
    private String content;
    private String author;

    public static String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}*/

package com.BlogApplication.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 5000)
    private String content;

    private String author;
}

