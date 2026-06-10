package src.main.java.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import src.main.java.entity.TimeStampEntity;

public interface ITimeStampRepo extends JpaRepository<TimeStampEntity,Integer>{

}
