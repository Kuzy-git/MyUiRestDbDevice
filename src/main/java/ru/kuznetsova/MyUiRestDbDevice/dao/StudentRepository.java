package ru.kuznetsova.MyUiRestDbDevice.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.kuznetsova.MyUiRestDbDevice.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}
