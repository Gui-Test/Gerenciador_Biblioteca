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
	CNPJEditora numeric(14,0) NOT NULL,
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
	CPF numeric(11,0),
	CodExemplar int NOT NULL,
	DataRetirada date NOT NULL,
	DataLimite date NOT NULL,
	DataEntrega date,
	PRIMARY KEY (CPF, CodExemplar, DataRetirada),
	FOREIGN KEY (CodExemplar) REFERENCES Exemplares,
	FOREIGN KEY (CPF) REFERENCES Pessoas
);

INSERT INTO pessoas VALUES
	(10000000001,'Joshua', 47999991111),
	(10000000002,'Elisangela',47999991112),
	(10000000003,'Marishal', 47999991113),
	(11122233345, 'Joao', 47999998888),
	(61628789811, 'Rodrigo', 47987654321);


INSERT INTO Editoras VALUES
	(70000000000001, 'Panini'),
	(12345678911234,'Editora Velho Mundo'),
	(15335672971632,'Editora Brasil');

INSERT INTO Generos VALUES
	(1,'Aventura'),
	(2,'Ficcao'),
	(3, 'Romance');

INSERT INTO Autores VALUES
	(1,'Don Ramon'),
	(2, 'George Orwell'),
	(3, 'Miguel De Cervantes');

INSERT INTO Livros VALUES
	(1,'As Aventuras de Isopo',2004,70000000000001,1),
	(2, '1984', 1949, 12345678911234, 2),
	(3, 'Dom Quixote', 1605, 12345678911234, 3);

INSERT INTO Escrevem VALUES
	(1,1),
	(2,2),
	(3,3);

INSERT INTO Exemplares VALUES
	(1,'2010-04-21','Bom',1),
	(2, '2019-12-10', 'Bem Conservado', 2),
	(3, '2011-02-16', 'Levemente Danificado', 2);

INSERT INTO Emprestam VALUES 
	(11122233345, 2, '2026-11-30', '2026-12-15', null),
	(61628789811 , 3, '2026-10-15', '2026-12-05', '2026-11-30');

/*

	(1,'John Teste',47)

	(2,'TestEdit')

	(4,'Fantasia' )

	(4,'Arthur Morgan')
	(5,'Rubra Rendecao')

	(4,'O Livro dos Sonhos',2008,2,4)



SELECT * FROM EMPRESTAM;

SELECT ex.codExemplar,estado,dataAquisicao,l.codLivro,l.nomeLivro FROM Exemplares ex
        JOIN Livros l ON l.codLivro=ex.codLivro
EXCEPT
SELECT ex.codExemplar,estado,dataAquisicao,l.codLivro,l.nomeLivro FROM Exemplares ex
        RIGHT JOIN Emprestam em ON em.codExemplar=ex.codExemplar AND em.DataEntrega IS NULL 
        JOIN Livros l ON l.codLivro=ex.codLivro;



*/