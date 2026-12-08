package com.example.demo.service;

import com.example.demo.model.JobApplication;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class JobApplicationService {

    // JdbcTemplate manages connections
    private final JdbcTemplate jdbcTemplate; //управляет соединением с базой и обрабатывает ошибки


    public JobApplicationService(JdbcTemplate jdbcTemplate) {

        this.jdbcTemplate = jdbcTemplate;
    }

    // SELECT all rows; BeanPropertyRowMapper converts each row to a JobApplication object
    public List<JobApplication> getAllApplications() {
        String sql = "SELECT * FROM job_application";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(JobApplication.class));
    }

    // SELECT one row by id (returns null if nothing is found)
    public JobApplication getApplicationById(int id) {
        String sql = "SELECT * FROM job_application WHERE id = ?";
        List<JobApplication> result =
                jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(JobApplication.class), id);
        return result.isEmpty() ? null : result.get(0);
    }

    // INSERT a new row
    public void addApplication(JobApplication a) {
        String sql = "INSERT INTO job_application (company_name, position, salary, status) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, a.getCompanyName(), a.getPosition(), a.getSalary(), a.getStatus());
    }

    // UPDATE a row; returns false if no row was changed
    public boolean updateApplication(int id, JobApplication a) {
        String sql = "UPDATE job_application SET company_name = ?, position = ?, salary = ?, status = ? WHERE id = ?";
        int rows = jdbcTemplate.update(sql, a.getCompanyName(), a.getPosition(), a.getSalary(), a.getStatus(), id);
        return rows > 0;
    }

    // DELETE a row; returns false if no row was deleted
    public boolean deleteApplication(int id) {
        String sql = "DELETE FROM job_application WHERE id = ?";
        int rows = jdbcTemplate.update(sql, id);
        return rows > 0;
    }

    // Сортировка по зарплате
    public List<JobApplication> getSortedBySalary() {
        String sql = "SELECT * FROM job_application ORDER BY salary DESC";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(JobApplication.class));
    }
}