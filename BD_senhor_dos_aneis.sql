CREATE DATABASE middle_earth;
USE middle_earth;

-- ---------------------------------------------------------------------
-- Tabelas de apoio
-- ---------------------------------------------------------------------
CREATE TABLE raca (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL UNIQUE,
    descricao VARCHAR(500) NOT NULL
);

CREATE TABLE tipo_localidade (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE tipo_criatura (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS tipo_artefato (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL UNIQUE
);

-- ---------------------------------------------------------------------
-- Localidade
-- ---------------------------------------------------------------------
CREATE TABLE localidade (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(500) NOT NULL,
    id_tipo_localidade INT NOT NULL,
    CONSTRAINT fk_localidade_tipo FOREIGN KEY (id_tipo_localidade) REFERENCES tipo_localidade (id)
);

-- ---------------------------------------------------------------------
-- Personagem (atributos comuns) e subclasses (atributos específicos)
-- ---------------------------------------------------------------------
CREATE TABLE personagem (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    idade INT NOT NULL,
    descricao VARCHAR(500) NOT NULL,
    titulo VARCHAR(100) NOT NULL,
    id_raca INT NOT NULL,
    id_localidade_origem INT NOT NULL,
    CONSTRAINT fk_personagem_raca FOREIGN KEY (id_raca) REFERENCES raca (id),
    CONSTRAINT fk_personagem_localidade FOREIGN KEY (id_localidade_origem) REFERENCES localidade (id)
);

CREATE TABLE elfo (
    id_personagem INT PRIMARY KEY,
    habilidade_arco INT NOT NULL,
    reino_origem VARCHAR(100) NOT NULL,
    imortal BOOLEAN NOT NULL,
    CONSTRAINT fk_elfo_personagem FOREIGN KEY (id_personagem) REFERENCES personagem (id) ON DELETE CASCADE,
    CONSTRAINT ck_elfo_arco CHECK (habilidade_arco BETWEEN 1 AND 10)
);

CREATE TABLE humano (
    id_personagem INT PRIMARY KEY,
    linhagem VARCHAR(100) NOT NULL,
    reino VARCHAR(100) NOT NULL,
    habilidade_combate INT NOT NULL,
    CONSTRAINT fk_humano_personagem FOREIGN KEY (id_personagem) REFERENCES personagem (id) ON DELETE CASCADE,
    CONSTRAINT ck_humano_combate CHECK (habilidade_combate BETWEEN 1 AND 10)
);

CREATE TABLE anao (
    id_personagem INT PRIMARY KEY,
    tipo_arma VARCHAR(100) NOT NULL,
    reino_origem VARCHAR(100) NOT NULL,
    nivel_resistencia INT NOT NULL,
    CONSTRAINT fk_anao_personagem FOREIGN KEY (id_personagem) REFERENCES personagem (id) ON DELETE CASCADE,
    CONSTRAINT ck_anao_resistencia CHECK (nivel_resistencia BETWEEN 1 AND 10)
);

CREATE TABLE hobbit (
    id_personagem INT PRIMARY KEY,
    condado_origem VARCHAR(100) NOT NULL,
    habilidade_furtividade INT NOT NULL,
    resistencia_anel INT NOT NULL,
    CONSTRAINT fk_hobbit_personagem FOREIGN KEY (id_personagem) REFERENCES personagem (id) ON DELETE CASCADE,
    CONSTRAINT ck_hobbit_furtividade CHECK (habilidade_furtividade BETWEEN 1 AND 10),
    CONSTRAINT ck_hobbit_anel CHECK (resistencia_anel BETWEEN 1 AND 10)
);

-- ---------------------------------------------------------------------
-- Criatura
-- ---------------------------------------------------------------------
CREATE TABLE criatura (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(500) NOT NULL,
    nivel_perigo INT NOT NULL,
    id_tipo_criatura INT NOT NULL,
    id_localidade INT NOT NULL,
    CONSTRAINT fk_criatura_tipo FOREIGN KEY (id_tipo_criatura) REFERENCES tipo_criatura (id),
    CONSTRAINT fk_criatura_localidade FOREIGN KEY (id_localidade) REFERENCES localidade (id),
    CONSTRAINT ck_criatura_perigo CHECK (nivel_perigo BETWEEN 1 AND 10)
);

-- ---------------------------------------------------------------------
-- Artefato (o personagem associado é opcional)
-- ---------------------------------------------------------------------
CREATE TABLE artefato (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(500) NOT NULL,
    poder VARCHAR(500) NOT NULL,
    id_tipo_artefato INT NOT NULL,
    id_personagem INT NULL,
    CONSTRAINT fk_artefato_tipo FOREIGN KEY (id_tipo_artefato) REFERENCES tipo_artefato (id),
    CONSTRAINT fk_artefato_personagem FOREIGN KEY (id_personagem) REFERENCES personagem (id) ON DELETE SET NULL
);

-- =====================================================================
-- Dados iniciais
-- =====================================================================
INSERT INTO raca (id, nome, descricao) VALUES
    (1, 'Elfo',      'Povo imortal, sábio e belo, mestre do arco e da natureza.'),
    (2, 'Humano',    'Povo mortal de grande diversidade, que construiu reinos como Gondor e Rohan.'),
    (3, 'Anão',      'Povo robusto e orgulhoso, hábil na mineração e na forja.'),
    (4, 'Hobbit',    'Povo pequeno e pacato, apegado à vida simples do Condado.'),
    (5, 'Maia',      'Espírito antigo e poderoso a serviço dos Valar, como Gandalf.'),
    (6, 'Ent',       'Pastores das árvores, antigos e lentos para se apressar.'),
    (7, 'Meio-elfo', 'Descendente de elfos e humanos, que pode escolher o seu destino.');

INSERT INTO tipo_localidade (id, nome) VALUES
    (1, 'Região'), (2, 'Reino'), (3, 'Cidade'), (4, 'Fortaleza'), (5, 'Floresta'), (6, 'Montanha');

INSERT INTO tipo_criatura (id, nome) VALUES
    (1, 'Orc'), (2, 'Troll'), (3, 'Balrog'), (4, 'Nazgûl'), (5, 'Dragão'), (6, 'Aranha Gigante'), (7, 'Warg');

INSERT INTO tipo_artefato (id, nome) VALUES
    (1, 'Anel'), (2, 'Espada'), (3, 'Arco'), (4, 'Cajado'), (5, 'Pedra Vidente'), (6, 'Armadura'), (7, 'Outro');

INSERT INTO localidade (id, nome, descricao, id_tipo_localidade) VALUES
    (1, 'Condado',     'Terra verde e tranquila dos hobbits, no noroeste da Terra-média.', 1),
    (2, 'Valfenda',    'Refúgio élfico escondido num vale, lar de Elrond.', 3),
    (3, 'Mordor',      'Terra sombria de Sauron, onde fica a Montanha da Perdição.', 1),
    (4, 'Gondor',      'Grande reino dos homens do sul, com capital em Minas Tirith.', 2),
    (5, 'Rohan',       'Reino dos Senhores dos Cavalos, em vastas planícies.', 2),
    (6, 'Erebor',      'A Montanha Solitária, antigo reino anão repleto de tesouros.', 6),
    (7, 'Lothlórien',  'Floresta dourada governada por Galadriel e Celeborn.', 5),
    (8, 'Minas Tirith','A Cidade Branca, capital de Gondor.', 3),
    (9, 'Moria',       'Antigo reino anão sob as Montanhas Nevoentas, hoje tomado pelas trevas.', 4),
    (10,'Reino Silvano','Reino élfico na Floresta das Trevas (Trevamata), governado por Thranduil.', 2);

-- Personagens de exemplo (tabela comum + tabela da subclasse)
INSERT INTO personagem (id, nome, idade, descricao, titulo, id_raca, id_localidade_origem) VALUES
    (1, 'Frodo Bolseiro', 50,   'Hobbit corajoso que carregou o Um Anel até Mordor.', 'Portador do Anel', 4, 1),
    (2, 'Legolas',        2931, 'Príncipe élfico, arqueiro de pontaria lendária.', 'Príncipe da Floresta das Trevas', 1, 10),
    (3, 'Aragorn',        87,   'Herdeiro de Isildur que se tornou Rei de Gondor.', 'Rei Elessar', 2, 4),
    (4, 'Gimli',          139,  'Anão valente, filho de Glóin, da Comitiva do Anel.', 'Senhor das Cavernas Cintilantes', 3, 6);

INSERT INTO hobbit (id_personagem, condado_origem, habilidade_furtividade, resistencia_anel) VALUES
    (1, 'Condado (Bolsão)', 8, 7);

INSERT INTO elfo (id_personagem, habilidade_arco, reino_origem, imortal) VALUES
    (2, 10, 'Reino Silvano', TRUE);

INSERT INTO humano (id_personagem, linhagem, reino, habilidade_combate) VALUES
    (3, 'Casa de Isildur (Dúnedain)', 'Gondor', 10);

INSERT INTO anao (id_personagem, tipo_arma, reino_origem, nivel_resistencia) VALUES
    (4, 'Machado', 'Erebor', 9);

INSERT INTO criatura (id, nome, descricao, nivel_perigo, id_tipo_criatura, id_localidade) VALUES
    (1, 'Smaug',        'Dragão ganancioso que tomou a Montanha Solitária e seu tesouro.', 10, 5, 6),
    (2, 'Balrog de Moria','Demônio de fogo e sombra, a Ruína de Durin.', 10, 3, 9),
    (3, 'Shelob',       'Aranha monstruosa que vive na passagem de Cirith Ungol.', 8, 6, 3);

INSERT INTO artefato (id, nome, descricao, poder, id_tipo_artefato, id_personagem) VALUES
    (1, 'Um Anel',  'Anel forjado por Sauron na Montanha da Perdição.', 'Domina os demais Anéis de Poder e corrompe quem o porta.', 1, 1),
    (2, 'Andúril',  'Espada reforjada dos cacos de Narsil.', 'Lâmina lendária que simboliza o direito de Aragorn ao trono.', 2, 3),
    (3, 'Sting',    'Pequena espada élfica encontrada num covil de trolls.', 'Brilha com luz azul quando há orcs por perto.', 2, 1),
    (4, 'Palantír', 'Pedra vidente criada pelos elfos.', 'Permite ver lugares distantes e se comunicar à distância.', 5, NULL);
    
    
select * from personagem;