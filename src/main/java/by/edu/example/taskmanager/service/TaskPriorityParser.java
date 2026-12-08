package by.edu.example.taskmanager.service;

import by.edu.example.taskmanager.exception.InvalidTaskPriorityException;
import by.edu.example.taskmanager.model.TaskPriority;
import org.springframework.stereotype.Component;

import java.util.Locale;

/**
 * Разбирает текстовое значение приоритета задачи.
 *
 * <p>Разбор не зависит от регистра и локали среды выполнения. Некорректное значение
 * не подменяется приоритетом по умолчанию: вызывающий код получает доменное исключение
 * с сохранённой исходной причиной.</p>
 */
@Component
public class TaskPriorityParser {

    /**
     * Преобразует строку в приоритет.
     *
     * @param rawValue текст из параметра запроса; {@code null} означает отсутствие параметра
     * @return найденный приоритет или {@code null}, если параметр не передан
     * @throws InvalidTaskPriorityException если значение не соответствует ни одному приоритету
     */
    public TaskPriority parse(String rawValue) {
        if (rawValue == null) {
            return null;
        }
        try {
            return TaskPriority.valueOf(rawValue.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException cause) {
            throw new InvalidTaskPriorityException(rawValue, cause);
        }
    }
}
