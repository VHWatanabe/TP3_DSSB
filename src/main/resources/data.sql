INSERT INTO departamento (nome) VALUES ('Engenharia');
INSERT INTO departamento (nome) VALUES ('RH');
INSERT INTO departamento (nome) VALUES ('Vendas');

INSERT INTO produto (nome, preco, estoque) VALUES ('Notebook Pro', 3500.00, 10);
INSERT INTO produto (nome, preco, estoque) VALUES ('Teclado Mecânico', 250.00, 50);
INSERT INTO produto (nome, preco, estoque) VALUES ('Mouse Gamer', 150.00, 40);

INSERT INTO fornecedor (razao_social, cnpj, email)
VALUES ('TecnoImport Ltda', '12345678000190', 'contato@tecnoimport.com');

INSERT INTO fornecedor (razao_social, cnpj, email)
VALUES ('Distribuidora Alpha', '98765432000155', 'alpha@distribuidora.com');

INSERT INTO cliente (nome, email, telefone)
VALUES ('João Pereira', 'joao.pereira@gmail.com', '41999999999');

INSERT INTO cliente (nome, email, telefone)
VALUES ('Fernanda Costa', 'fernanda.costa@gmail.com', '41988888888');

INSERT INTO cliente (nome, email, telefone)
VALUES ('Lucas Andrade', 'lucas.andrade@gmail.com', '41977777777');

INSERT INTO funcionario (nome, email, salario, departamento_id)
SELECT 'Ana Silva', 'ana.silva@empresa.com', 5000.00, d.id
FROM departamento d WHERE d.nome = 'Engenharia';

INSERT INTO funcionario (nome, email, salario, departamento_id)
SELECT 'Carlos Souza', 'carlos.souza@empresa.com', 4200.00, d.id
FROM departamento d WHERE d.nome = 'RH';

INSERT INTO funcionario (nome, email, salario, departamento_id)
SELECT 'Mariana Lima', 'mariana.lima@empresa.com', 6000.00, d.id
FROM departamento d WHERE d.nome = 'Engenharia';
