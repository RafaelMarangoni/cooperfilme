INSERT IGNORE INTO users_roles (id, name, email, role, password) VALUES
(1, 'Analista 1', 'analista@cooperfilme.com', 'ANALISTA', '123'),
(2, 'Revisor 1', 'revisor@cooperfilme.com', 'REVISOR', '123'),
(3, 'Aprovador 1', 'aprovador1@cooperfilme.com', 'APROVADOR', '123'),
(4, 'Aprovador 2', 'aprovador2@cooperfilme.com', 'APROVADOR', '123'),
(5, 'Aprovador 3', 'aprovador3@cooperfilme.com', 'APROVADOR', '123');

INSERT IGNORE INTO client_user (id, client_name, client_email, client_phone)
VALUES
    (1, 'João da Silva', 'joao@teste.com', '11999990001'),
    (2, 'Maria Oliveira', 'maria@teste.com', '11999990002'),
    (3, 'Carlos Souza', 'carlos@teste.com', '11999990003');
