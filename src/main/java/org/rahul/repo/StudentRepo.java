package org.rahul.repo;

import org.rahul.Controller.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepo {
    private JdbcTemplate jdbc;

    public JdbcTemplate getJdbcTemplate() {
        return jdbc;
    }
    @Autowired
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbc = jdbcTemplate;
    }

    public void save(Student student) {
        String insertQuery = "insert into student values(?,?,?)";

            int rows = jdbc.update(insertQuery,student.getRollNo(),student.getAge(),student.getName());
            System.out.println(rows);
    }
    public List<Student> getAll() {

        RowMapper<Student> rowMapper = (rs,rowNum) -> {
                Student student = new Student();
                student.setRollNo(rs.getInt("rollno"));
                student.setAge(rs.getInt("age"));
                student.setName(rs.getString("name"));
                return student;

            };


        String selectQuery = "select * from student";

        return jdbc.query(selectQuery,rowMapper);
    }
}
