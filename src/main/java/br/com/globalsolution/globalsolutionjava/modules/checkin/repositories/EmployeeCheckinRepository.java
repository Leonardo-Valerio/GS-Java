package br.com.globalsolution.globalsolutionjava.modules.checkin.repositories;

import br.com.globalsolution.globalsolutionjava.modules.checkin.entities.EmployeeCheckin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EmployeeCheckinRepository extends JpaRepository<EmployeeCheckin, UUID> {
}