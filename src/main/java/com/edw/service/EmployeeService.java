package com.edw.service;

import com.edw.model.Employee;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <pre>
 *  com.edw.service.EmployeeService
 * </pre>
 *
 * @author Muhammad Edwin < edwin at redhat dot com >
 * 09 Jan 2026 14:25
 */
@Service
@Transactional(timeout=5)
public class EmployeeService {

    private final EntityManager entityManager;

    public EmployeeService(@Autowired EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public List<Employee> findEmployees() {
        // sleep for a while
        entityManager.createNativeQuery("select sleep(10)").getSingleResult();

        return entityManager.createQuery(" select e from Employee e")
                .setFirstResult(0)
                .setMaxResults(5)
                .getResultList();
    }

}
