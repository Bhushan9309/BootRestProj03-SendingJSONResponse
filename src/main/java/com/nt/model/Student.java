package com.nt.model;

import java.util.List;
import java.util.Map;
import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student {
        private Integer sno;
        private String sname;
        private String sadd;
        private Double avg;
        private Integer[] marks;
        private List<String> friends;
        private Set<Long> phones;
        private Map<String,Object> idDetails;
        private Course course;
}
