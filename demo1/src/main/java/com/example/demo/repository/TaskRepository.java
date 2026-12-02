package com.example.demo.repository;

import com.example.demo.entity.Task.TaskEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
//Это репозиторий: интерфейс для работы с таблицей задач в БД.
// Реализацию писать не нужно, Spring Data JPA сгенерирует её сам.
public interface TaskRepository extends JpaRepository<TaskEntity, Integer>,
        JpaSpecificationExecutor<TaskEntity>

    //JpaRepository<TaskEntity, Integer>: даёт готовые методы save,
        // findById, findAll, deleteById, count и т.д.
        // TaskEntity это с какой сущностью работаем, Integer это тип её id.

{
    boolean existsByTitleIgnoreCase(String title);
    //Spring разбирает название метода и сам строит SQL-запрос.
    boolean existsByTitleIgnoreCaseAndIdNot(String title, Integer id);
    //Есть ли задача с таким заголовком, без учёта регистра
    // ("Fix bug" и "fix BUG" считаются одинаковыми).
    // Возвращает true/false. Нужен, чтобы запретить дубликаты при создании.

    @EntityGraph(attributePaths = {"createdBy", "assignee"})
            //решает проблему N+1
    ///Представьте заказ в магазине:
    /// Без графа: вам принесли задачу, а за автором и исполнителем нужно бегать отдельно каждый раз.
    /// С графом: вам сразу принесли задачу вместе с автором и исполнителем.
    Optional<TaskEntity> findByIdAndStatusTrue(int id);
    //Это метод поиска одной задачи по id, но только если она не удалена.
    // Реализацию писать не нужно: Spring Data JPA сам построит запрос из названия метода.
    //
    //Как Spring читает название
    //Часть	Что значит
    //find	найти
    //By	дальше идут условия
    //Id	поле id равно переданному параметру
    //And	и ещё
    //Status	поле status
    //True	равно true
    //SELECT * FROM tasks WHERE id = ? AND status = true



   //  findByTitleAndStatusTrue(String title)
    //SELECT * FROM tasks WHERE title = ? AND status = true


    //findByAssigneeIdAndStatusTrue(Integer id)
    //SELECT t.* FROM tasks t
    //JOIN users u ON t.assignee = u.id
    //WHERE u.id = ? AND t.status = true

    @EntityGraph(attributePaths = {"createdBy", "assignee"})
    Page<TaskEntity> findAll(Specification<TaskEntity> specification, Pageable pageable);
    //Specification → фильтры. Например: "только не удалённые" или "только со статусом TODO".
    //Pageable → какую страницу показать. Например: "первая страница, 10 штук".
}