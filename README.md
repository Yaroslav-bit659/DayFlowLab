# Занятие 07.12.2026

- [Файлы](app/src/main/java/ru/vsu/dayflowlab/files) — запись и чтение `note.txt` во внутреннем хранилище приложения.
- [Room](app/src/main/java/ru/vsu/dayflowlab/room) — три таблицы: `tasks`, `tags`, `task_tags`. У задачи может быть несколько подзадач (`tasks.parentId`). Задачи и теги связаны через `task_tags` по принципу «многие ко многим».
- [Камера](app/src/main/java/ru/vsu/dayflowlab/camera) — съёмка через системную камеру и просмотр фотографии в приложении.
