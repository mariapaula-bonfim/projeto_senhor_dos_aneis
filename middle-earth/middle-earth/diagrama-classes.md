# Diagrama de classes — Enciclopédia da Terra-média

Este diagrama representa exatamente as classes implementadas em `src/main/java/school/sptech/middleearth/model/`
(mais as classes de acesso ao banco). Ele usa a sintaxe **Mermaid**, que o GitHub renderiza automaticamente.
No IntelliJ/VS Code, use a pré-visualização de Markdown com suporte a Mermaid (ou cole o código em <https://mermaid.live>).

## 1. Modelo (herança e relacionamentos)

```mermaid
classDiagram
    direction TB

    class Personagem {
        <<abstract>>
        -int id
        -String nome
        -int idade
        -String descricao
        -String titulo
        -Raca raca
        -Localidade localidadeOrigem
        +getTipo() String*
        +exibirDetalhes() String*
        +toString() String
    }

    class Elfo {
        -int habilidadeArco
        -String reinoOrigem
        -boolean imortal
        +getTipo() String
        +exibirDetalhes() String
    }

    class Humano {
        -String linhagem
        -String reino
        -int habilidadeCombate
        +getTipo() String
        +exibirDetalhes() String
    }

    class Anao {
        -String tipoArma
        -String reinoOrigem
        -int nivelResistencia
        +getTipo() String
        +exibirDetalhes() String
    }

    class Hobbit {
        -String condadoOrigem
        -int habilidadeFurtividade
        -int resistenciaAnel
        +getTipo() String
        +exibirDetalhes() String
    }

    class Raca {
        -int id
        -String nome
        -String descricao
    }

    class TipoLocalidade {
        -int id
        -String nome
    }

    class Localidade {
        -int id
        -String nome
        -String descricao
        -TipoLocalidade tipoLocalidade
    }

    class TipoCriatura {
        -int id
        -String nome
    }

    class Criatura {
        -int id
        -String nome
        -String descricao
        -int nivelPerigo
        -TipoCriatura tipoCriatura
        -Localidade localidade
    }

    class TipoArtefato {
        -int id
        -String nome
    }

    class Artefato {
        -int id
        -String nome
        -String descricao
        -String poder
        -TipoArtefato tipoArtefato
        -Personagem personagem
    }

    Personagem <|-- Elfo
    Personagem <|-- Humano
    Personagem <|-- Anao
    Personagem <|-- Hobbit

    Personagem "*" --> "1" Raca : raca
    Personagem "*" --> "1" Localidade : localidadeOrigem
    Localidade "*" --> "1" TipoLocalidade : tipoLocalidade
    Criatura "*" --> "1" TipoCriatura : tipoCriatura
    Criatura "*" --> "1" Localidade : localidade
    Artefato "*" --> "1" TipoArtefato : tipoArtefato
    Artefato "*" --> "0..1" Personagem : personagem
```

Todas as classes possuem construtor completo, getters e setters (omitidos acima para não poluir o desenho).

## 2. Classes de execução e acesso a dados

```mermaid
classDiagram
    direction LR

    class Main {
        +main(String[] args)$
    }
    class Conexao {
        +getConexao() Connection$
    }
    class PersonagemDAO {
        +inserir(Personagem)
        +listarTodos() List~Personagem~
        +pesquisarPorNome(String) List~Personagem~
        +buscarPorId(int) Personagem
        +listarRacas() List~Raca~
    }
    class LocalidadeDAO {
        +inserir(Localidade)
        +listarTodos() List~Localidade~
        +listarTipos() List~TipoLocalidade~
    }
    class CriaturaDAO {
        +inserir(Criatura)
        +listarTodos() List~Criatura~
        +listarTipos() List~TipoCriatura~
    }
    class ArtefatoDAO {
        +inserir(Artefato)
        +listarTodos() List~Artefato~
        +listarTipos() List~TipoArtefato~
    }

    Main ..> PersonagemDAO
    Main ..> LocalidadeDAO
    Main ..> CriaturaDAO
    Main ..> ArtefatoDAO
    Main ..> Conexao
    PersonagemDAO ..> Conexao
    LocalidadeDAO ..> Conexao
    CriaturaDAO ..> Conexao
    ArtefatoDAO ..> Conexao
    ArtefatoDAO ..> PersonagemDAO
```

## 3. Modelo do banco de dados (referência)

```mermaid
erDiagram
    RACA ||--o{ PERSONAGEM : "id_raca"
    TIPO_LOCALIDADE ||--o{ LOCALIDADE : "id_tipo_localidade"
    LOCALIDADE ||--o{ PERSONAGEM : "id_localidade_origem"
    LOCALIDADE ||--o{ CRIATURA : "id_localidade"
    TIPO_CRIATURA ||--o{ CRIATURA : "id_tipo_criatura"
    TIPO_ARTEFATO ||--o{ ARTEFATO : "id_tipo_artefato"
    PERSONAGEM ||--o{ ARTEFATO : "id_personagem (opcional)"
    PERSONAGEM ||--o| ELFO : "id_personagem"
    PERSONAGEM ||--o| HUMANO : "id_personagem"
    PERSONAGEM ||--o| ANAO : "id_personagem"
    PERSONAGEM ||--o| HOBBIT : "id_personagem"
```
