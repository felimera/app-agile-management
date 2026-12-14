DROP TABLE IF EXISTS tbl_time_record;
DROP TABLE IF EXISTS tbl_assignment_comment;
DROP TABLE IF EXISTS tbl_member_project;
DROP TABLE IF EXISTS tbl_change_history;
DROP TABLE IF EXISTS tbl_task;
DROP TABLE IF EXISTS tbl_sprint;
DROP TABLE IF EXISTS tbl_kanban;
DROP TABLE IF EXISTS tbl_project;
DROP TABLE IF EXISTS tbl_customer;
DROP TABLE IF EXISTS ctg_type_rol;
DROP TABLE IF EXISTS ctg_sprint_statuses;
DROP TABLE IF EXISTS ctg_action_type;


CREATE TABLE IF NOT EXISTS ctg_type_rol (
    tr_id INT AUTO_INCREMENT PRIMARY KEY COMMENT 'Identificador unico del tipo de rol',
    tr_name VARCHAR(50) NOT NULL UNIQUE COMMENT 'Nombre unico del tipo de rol',
    tr_description VARCHAR(150) NULL COMMENT 'Descripción del tipo de rol',
    tr_enable BOOLEAN NOT NULL DEFAULT TRUE COMMENT 'Habilitar o inhabilitar el registro de tipo de rol'
) ENGINE=InnoDB COMMENT='Catálogo de los tipos de rol que manejar la metodología.';

CREATE TABLE IF NOT EXISTS ctg_sprint_statuses (
    ss_id INT AUTO_INCREMENT PRIMARY KEY COMMENT 'Identificador unico de los estados del sprint',
    ss_name VARCHAR(50) NOT NULL UNIQUE COMMENT 'Nombre unico de los estados del sprint',
    ss_description VARCHAR(255) COMMENT 'Descripción de los estados del sprint',
    ss_enable BOOLEAN NOT NULL DEFAULT TRUE COMMENT 'Habilitado o inhabilitado el registro.'
) ENGINE=InnoDB COMMENT='Catálogo de los estatus del sprint.';

CREATE TABLE IF NOT EXISTS ctg_action_type (
    at_id INT AUTO_INCREMENT PRIMARY KEY COMMENT 'Identificador unico para los tipos de acción',
    at_name VARCHAR(50) NOT NULL UNIQUE COMMENT 'Nombre unico para los tipos de acción',
    at_description VARCHAR(255) COMMENT 'Descripciónpara los tipos de acción',
    at_enable BOOLEAN NOT NULL DEFAULT TRUE COMMENT 'Habilitar o inhabilitar el registro.'
) ENGINE=InnoDB COMMENT='Catálogo de los tipos de acción';

CREATE TABLE IF NOT EXISTS tbl_customer (
    cus_id INT AUTO_INCREMENT PRIMARY KEY COMMENT 'Identificador unico del cliente',
    cus_name VARCHAR(100) NOT NULL COMMENT 'Nombre completo del cliente',
    cus_email VARCHAR(150) NOT NULL UNIQUE COMMENT 'Correo electronico unico para login',
    cus_phone VARCHAR(13) NOT NULL COMMENT 'Numero telefónico para login',
    cus_password_hash VARCHAR(255) NOT NULL COMMENT 'Hash seguro de la contraseña',
    cus_creation_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Fecha y hora de registro en el sistema'
) ENGINE=InnoDB COMMENT='Cliente del sistema';

CREATE TABLE IF NOT EXISTS tbl_project (
    pro_id INT AUTO_INCREMENT PRIMARY KEY COMMENT 'Identificador unico del proyecto',
    pro_name VARCHAR(150) NOT NULL COMMENT 'Nombre descriptivo del proyecto',
    pro_password_project VARCHAR(10) NOT NULL UNIQUE COMMENT 'Prefijo corto unico para identificar tareas (ej. PROJ)',
    pro_type_methodology ENUM('SCRUM', 'KANBAN', 'HIBRIDO') NOT NULL DEFAULT 'HIBRIDO' COMMENT 'Marco de trabajo agíl aplicado',
    pro_description TEXT COMMENT 'Descripcion general y alcance del proyecto',
    pro_start_date DATE NOT NULL COMMENT 'Fecha oficial de inicio del proyecto'
) ENGINE=InnoDB COMMENT='Proyectos gestionados';

CREATE TABLE IF NOT EXISTS tbl_member_project (
    mp_id INT AUTO_INCREMENT PRIMARY KEY COMMENT 'Identificador unico de la membresia',
    mp_id_project INT NOT NULL COMMENT 'FK al proyecto asociado',
    mp_id_customer INT NOT NULL COMMENT 'FK al usuario participante',
    mp_id_type_rol INT NOT NULL COMMENT 'FK el tipo de rol',
    UNIQUE KEY uk_proyecto_usuario (mp_id_project, mp_id_customer),
    CONSTRAINT fk_customer_member FOREIGN KEY (mp_id_customer) REFERENCES tbl_customer(cus_id) ON DELETE CASCADE,
    CONSTRAINT fk_project_member FOREIGN KEY (mp_id_project) REFERENCES tbl_project(pro_id) ON DELETE CASCADE
) ENGINE=InnoDB COMMENT='Asignacion de usuarios y roles por proyecto';

CREATE TABLE IF NOT EXISTS tbl_sprint (
    spr_id INT AUTO_INCREMENT PRIMARY KEY COMMENT 'Identificador unico del Sprint',
    spr_id_project INT NOT NULL COMMENT 'FK al proyecto al que pertenece el Sprint',
    spr_name VARCHAR(100) NOT NULL COMMENT 'Nombre o numero del ciclo (ej. Sprint 01)',
    spr_objective TEXT COMMENT 'Meta principal definida en el Sprint Planning',
    spr_start_date DATE NOT NULL COMMENT 'Fecha de inicio del ciclo',
    spr_end_date DATE NOT NULL COMMENT 'Fecha de cierre fijo del ciclo',
    spr_id_sprint_statuses INT NOT NULL COMMENT 'FK de estado actual del ciclo Scrum',
    CONSTRAINT fk_project_sprint FOREIGN KEY (spr_id_project) REFERENCES tbl_project(pro_id) ON DELETE CASCADE,
    CONSTRAINT fk_statuses_sprint FOREIGN KEY (spr_id_sprint_statuses) REFERENCES ctg_sprint_statuses(ss_id) ON DELETE CASCADE
) ENGINE=InnoDB COMMENT='Ciclos de tiempo fijo para metodologia Scrum';

CREATE TABLE IF NOT EXISTS tbl_kanban (
    kan_id INT AUTO_INCREMENT PRIMARY KEY COMMENT 'Identificador unico de la columna',
    kan_id_proyecto INT NOT NULL COMMENT 'FK al proyecto dueno del tablero',
    kan_name VARCHAR(80) NOT NULL COMMENT 'Nombre visible de la etapa (ej. Por hacer, En progreso)',
    kan_position_order INT NOT NULL COMMENT 'Orden visual de izquierda a derecha en el tablero',
    kan_limite_wip INT NULL COMMENT 'Limite maximo de tareas permitidas simultaneamente (NULL = sin limite)',
    CONSTRAINT fk_project_column FOREIGN KEY (kan_id_proyecto) REFERENCES tbl_project(pro_id) ON DELETE CASCADE
) ENGINE=InnoDB COMMENT='Estados del tablero Kanban y control de limites WIP';

CREATE TABLE IF NOT EXISTS tbl_task (
    tas_id INT AUTO_INCREMENT PRIMARY KEY COMMENT 'Identificador unico de la tarea o historia',
    tas_id_project INT NOT NULL COMMENT 'FK al proyecto al que pertenece',
    tas_id_sprint INT NULL COMMENT 'FK al Sprint asignado (NULL si esta en Backlog o es Kanban puro)',
    tas_id_columna INT NOT NULL COMMENT 'FK a la columna Kanban actual donde se ubica',
    tas_id_parent_task INT NULL COMMENT 'FK recursiva para vincular subtareas o agrupar en Epicas',
    tas_id_assigned INT NULL COMMENT 'FK al usuario responsable de ejecutar la tarea',
    tas_id_creator INT NOT NULL COMMENT 'FK al usuario que creo el registro',
    tas_type ENUM('EPICA', 'HISTORIA', 'TAREA', 'BUG') NOT NULL DEFAULT 'TAREA' COMMENT 'Naturaleza del item de trabajo',
    tas_title VARCHAR(200) NOT NULL COMMENT 'Titulo breve y descriptivo',
    tas_description TEXT COMMENT 'Detalle tecnico y criterios de aceptacion',
    tas_history_points INT NULL COMMENT 'Estimacion de esfuerzo relativo (ej. Fibonacci)',
    tas_priority ENUM('BAJA', 'MEDIA', 'ALTA', 'CRITICA') NOT NULL DEFAULT 'MEDIA' COMMENT 'Nivel de urgencia o valor de negocio',
    tas_creation_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Fecha y hora de creacion',
    CONSTRAINT fk_sprint_task FOREIGN KEY (tas_id_sprint) REFERENCES tbl_sprint(spr_id) ON DELETE SET NULL,
    CONSTRAINT fk_project_task FOREIGN KEY (tas_id_project) REFERENCES tbl_project(pro_id) ON DELETE CASCADE,
    CONSTRAINT fk_column_task FOREIGN KEY (tas_id_columna) REFERENCES tbl_kanban(kan_id),
    CONSTRAINT fk_parent_task FOREIGN KEY (tas_id_parent_task) REFERENCES tbl_task(tas_id) ON DELETE SET NULL,
    CONSTRAINT fk_assigned_task FOREIGN KEY (tas_id_assigned) REFERENCES tbl_customer(cus_id) ON DELETE SET NULL,
    CONSTRAINT fk_creator_task FOREIGN KEY (tas_id_creator) REFERENCES tbl_customer(cus_id)
) ENGINE=InnoDB COMMENT='Elementos de trabajo del proyecto (Backlog, Historias, Bugs)';

CREATE TABLE IF NOT EXISTS tbl_assignment_comment (
    ac_id INT AUTO_INCREMENT PRIMARY KEY COMMENT 'Identificador unico del comentario',
    ac_id_task INT NOT NULL COMMENT 'FK a la tarea comentada',
    ac_id_customer INT NOT NULL COMMENT 'FK al autor del comentario',
    ac_content TEXT NOT NULL COMMENT 'Cuerpo del mensaje o discusion',
    ac_creation_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Fecha y hora de publicacion',
    ac_edition_date DATETIME NULL ON UPDATE CURRENT_TIMESTAMP COMMENT 'Fecha de ultima modificacion si fue editado',
    CONSTRAINT fk_assignment_comment FOREIGN KEY (ac_id_task) REFERENCES tbl_task(tas_id) ON DELETE CASCADE,
    CONSTRAINT fk_customer_comment FOREIGN KEY (ac_id_customer) REFERENCES tbl_customer(cus_id)
) ENGINE=InnoDB COMMENT='Hilo de comentarios y colaboracion por tarea';

CREATE TABLE IF NOT EXISTS tbl_time_record (
    tr_id INT AUTO_INCREMENT PRIMARY KEY COMMENT 'Identificador unico del registro de horas',
    tr_id_task INT NOT NULL COMMENT 'FK a la tarea en la que se invirtio el tiempo',
    tr_id_customer INT NOT NULL COMMENT 'FK al usuario que realizo el trabajo',
    tr_hours_worked DECIMAL(5,2) NOT NULL COMMENT 'Cantidad de horas invertidas (ej. 1.50 = 1h 30m)',
    tr_work_date DATE NOT NULL COMMENT 'Fecha calendario en que se ejecuto la labor',
    tr_job_description VARCHAR(255) NULL COMMENT 'Resumen breve de la actividad realizada',
    tr_registration_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Fecha y hora en que se reporto el tiempo',
    CONSTRAINT fk_task_time FOREIGN KEY (tr_id_task) REFERENCES tbl_task(tas_id) ON DELETE CASCADE,
    CONSTRAINT fk_customer_time FOREIGN KEY (tr_id_customer) REFERENCES tbl_customer(cus_id)
) ENGINE=InnoDB COMMENT='Bitacora de horas trabajadas (Worklogs) por tarea';

CREATE TABLE IF NOT EXISTS tbl_change_history (
    ch_id INT AUTO_INCREMENT PRIMARY KEY COMMENT 'Identificador unico del evento de auditoria',
    ch_id_project INT NOT NULL COMMENT 'FK al proyecto donde ocurrio el cambio',
    ch_id_task INT NULL COMMENT 'FK a la tarea afectada (NULL si el cambio fue en Sprint o Proyecto)',
    ch_id_customer INT NOT NULL COMMENT 'FK al usuario que ejecuto la accion',
    ch_affected_entity ENUM('TAREA', 'SPRINT', 'COLUMNA', 'PROYECTO') NOT NULL COMMENT 'Entidad sobre la cual se realizo el cambio',
    ch_id_action_type INT NOT NULL COMMENT 'Clasificación del evento registrado',
    ch_modified_field VARCHAR(100) NULL COMMENT 'Nombre tecnico del campo alterado (ej. id_columna, estado)',
    ch_previous_value TEXT NULL COMMENT 'Valor que tenia el campo antes de la modificacion',
    ch_new_value TEXT NULL COMMENT 'Nuevo valor asignado tras la modificacion',
    ch_audit_comment TEXT NULL COMMENT 'Justificacion opcional del cambio (ej. motivo de bloqueo)',
    ch_change_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Marca de tiempo exacta del cambio',
    CONSTRAINT fk_task_history FOREIGN KEY (ch_id_task) REFERENCES tbl_task(tas_id) ON DELETE SET NULL,
    CONSTRAINT fk_project_history FOREIGN KEY (ch_id_project) REFERENCES tbl_project(pro_id) ON DELETE CASCADE,
    CONSTRAINT fk_customer_history FOREIGN KEY (ch_id_customer) REFERENCES tbl_customer(cus_id),
    CONSTRAINT fk_actien_type_cha_history FOREIGN KEY (ch_id_action_type) REFERENCES ctg_action_type(at_id) ON DELETE CASCADE
) ENGINE=InnoDB COMMENT='Auditoria completa y trazabilidad de cambios del proyecto';

INSERT INTO ctg_type_rol (tr_name, tr_description, tr_enable) VALUES
('PRODUCT_OWNER', 'Responsable de maximizar el valor del producto y gestionar el Product Backlog.', TRUE),
('SCRUM_MASTER', 'Facilitador del equipo encargado de asegurar la correcta adopción de Scrum y eliminar impedimentos.', TRUE),
('DEVELOPER', 'Miembro del equipo multidisciplinario encargado de construir y entregar el incremento del producto.', TRUE),
('OBSERVADOR', 'Usuario con permisos de solo lectura para visualizar el progreso del tablero y métricas del proyecto.', TRUE);

INSERT IGNORE INTO ctg_sprint_statuses (ss_name, ss_description) VALUES
('PLANNED', 'Sprint creado y en fase de planificación antes de iniciar.'),
('ACTIVE', 'Sprint actualmente en ejecución por el equipo.'),
('COMPLETED', 'Sprint finalizado tras cumplir su ciclo de tiempo.'),
('CANCELLED', 'Sprint interrumpido por el Product Owner debido a que su objetivo quedó obsoleto.');

INSERT IGNORE INTO ctg_action_type (at_name, at_description, at_enable) VALUES
('CREACION', 'Registro inicial cuando se crea una tarea, historia o elemento de trabajo.', TRUE),
('MOVIMIENTO_KANBAN', 'Cambio de estado o desplazamiento de una tarjeta entre columnas del tablero Kanban.', TRUE),
('CAMBIO_SPRINT', 'Asignación, reasignación o retiro de una tarea hacia o desde un Sprint.', TRUE),
('EDICION', 'Modificación de atributos de la tarea como título, descripción, prioridad, puntos o asignado.', TRUE),
('ELIMINACION', 'Borrado lógico o físico de un elemento de trabajo o sus componentes asociados.', TRUE);