package com.crediario.bugs.crediario.finaciero.bugs.repository;

import com.crediario.bugs.crediario.finaciero.bugs.entity.Bug;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface BugRepository extends JpaRepository<Bug, Long> {

}
