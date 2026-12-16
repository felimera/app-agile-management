INSERT INTO ctg_type_rol (tr_id, tr_name, tr_description, tr_enable) VALUES
(1, 'PRODUCT_OWNER', 'Responsable de maximizar el valor del producto y gestionar el Product Backlog.', TRUE),
(2, 'SCRUM_MASTER', 'Facilitador del equipo encargado de asegurar la correcta adopción de Scrum y eliminar impedimentos.', TRUE),
(3, 'DEVELOPER', 'Miembro del equipo multidisciplinario encargado de construir y entregar el incremento del producto.', TRUE),
(4, 'OBSERVADOR', 'Usuario con permisos de solo lectura para visualizar el progreso del tablero y métricas del proyecto.', TRUE);

INSERT IGNORE INTO ctg_sprint_statuses (ss_id, ss_name, ss_description) VALUES
(1, 'PLANNED', 'Sprint creado y en fase de planificación antes de iniciar.'),
(2, 'ACTIVE', 'Sprint actualmente en ejecución por el equipo.'),
(3, 'COMPLETED', 'Sprint finalizado tras cumplir su ciclo de tiempo.'),
(4, 'CANCELLED', 'Sprint interrumpido por el Product Owner debido a que su objetivo quedó obsoleto.');

INSERT IGNORE INTO ctg_action_type (at_id, at_name, at_description, at_enable) VALUES
(1, 'CREACION', 'Registro inicial cuando se crea una tarea, historia o elemento de trabajo.', TRUE),
(2, 'MOVIMIENTO_KANBAN', 'Cambio de estado o desplazamiento de una tarjeta entre columnas del tablero Kanban.', TRUE),
(3, 'CAMBIO_SPRINT', 'Asignación, reasignación o retiro de una tarea hacia o desde un Sprint.', TRUE),
(4, 'EDICION', 'Modificación de atributos de la tarea como título, descripción, prioridad, puntos o asignado.', TRUE),
(5, 'ELIMINACION', 'Borrado lógico o físico de un elemento de trabajo o sus componentes asociados.', TRUE);

INSERT INTO tbl_customer (cus_id, cus_name, cus_email, cus_phone, cus_password_hash, cus_enable, cus_rol) VALUES
(1, 'ADMIN', 'admin@test.com', '3000000000', '$2a$10$5hgoltrxYFIP.G3AEqJize7fJ47tT6bNUMa.SnMiS8hYkfby5AUES', TRUE, 'ADMINISTRATOR'),
(2, 'CLIENT', 'client.client@test.com', '3000000000', '$2a$10$5hgoltrxYFIP.G3AEqJize7fJ47tT6bNUMa.SnMiS8hYkfby5AUES', TRUE, 'CLIENT');