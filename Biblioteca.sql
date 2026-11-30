CREATE TABLE Pessoas(
	CPF numeric(11,0) UNIQUE,
	Nome varchar(50) NOT NULL,
	Telefone numeric(11,0) NOT NULL,
	PRIMARY KEY (CPF)
);

CREATE TABLE Editoras(
	CNPJ numeric(14,0) UNIQUE,
	NomeEditora varchar(50) NOT NULL,
	PRIMARY KEY(CNPJ)
);

CREATE TABLE Generos(
	CodGenero int,
	NomeGenero varchar(25) NOT NULL,
	PRIMARY KEY(CodGenero)
);

CREATE TABLE Autores(
	CodAutor int,
	NomeAutor varchar(50) NOT NULL,
	PRIMARY KEY(CodAutor)
);

CREATE TABLE Livros(
	CodLivro int,
	NomeLivro varchar(50) NOT NULL,
	AnoPublicacao int NOT NULL,
	CNPJEditora int UNIQUE NOT NULL,
	CodGenero int NOT NULL,
	PRIMARY KEY(CodLivro),
	FOREIGN KEY(CNPJEditora) REFERENCES Editoras,
	FOREIGN KEY(CodGenero) REFERENCES Generos
);

CREATE TABLE Escrevem(
	CodLivro int,
	CodAutor int,
	PRIMARY KEY (CodLivro, CodAutor),
	FOREIGN KEY(CodLivro) REFERENCES Livros,
	FOREIGN KEY(CodAutor) REFERENCES Autores
);

CREATE TABLE Exemplares(
	CodExemplar int,
	DataAquisicao date NOT NULL,
	Estado varchar(25) NOT NULL,
	CodLivro int NOT NULL,
	PRIMARY KEY (CodExemplar),
	FOREIGN KEY (CodLivro) REFERENCES Livros
);

CREATE TABLE Emprestam(
	CPF numeric(11,0) UNIQUE,
	CodExemplar int NOT NULL,
	DataRetirada date NOT NULL,
	DataLimite date NOT NULL,
	DataEntrega date NOT NULL,
	PRIMARY KEY (CPF, CodExemplar, DataRetirada),
	FOREIGN KEY (CodExemplar) REFERENCES Exemplares,
	FOREIGN KEY (CPF) REFERENCES Pessoas
);

INSERT INTO PESSOAS VALUES(
	(00000000001,'Joshua',999991111),
	(00000000002,'Elisangela',999991112),
	(00000000003,'Marishal', 999991113);
);