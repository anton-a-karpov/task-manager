//package com.karpov.taskmanager.task.repository;
//
//import com.karpov.taskmanager.task.dto.TaskFilter;
//import com.karpov.taskmanager.task.entity.Task;
//import org.springframework.data.jpa.domain.Specification;
//
//public class TaskSpecifications {
//
//    private static Specification<Task> titleContains(String title) {
//        return (root, query, cb) ->
//                cb.like(cb.lower(root.get("title")), "%" + title.toLowerCase() + "%");
//    }
//
//    private static Specification<Task> hasCompleted(Boolean completed) {
//        return ((root, query, cb) ->
//                cb.equal(root.get("completed"), completed));
//    }
//
//    public static Specification<Task> withFilter(TaskFilter filter) {
//        Specification<Task> spec = null;
//
//        if (filter.title() != null && !filter.title().isBlank()) {
//            spec = and(spec, titleContains(filter.title()));
//        }
//
//        if (filter.completed() != null) {
//            spec = and(spec, hasCompleted(filter.completed()));
//        }
//
//        return spec;
//    }
//
//    private static Specification<Task> and(Specification<Task> base, Specification<Task> next) {
//        return base == null ? next : base.and(next);
//    }
//}