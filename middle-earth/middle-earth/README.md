# 🌋 Enciclopédia da Terra-média

Bem-vindo à **Enciclopédia da Terra-média**, um grimório digital que roda no terminal e guarda o conhecimento
sobre o mundo criado por J. R. R. Tolkien. Nela é possível registrar e consultar **personagens** (elfos, humanos,
anões e hobbits), **localidades e reinos**, **criaturas** e **artefatos lendários**, tudo salvo de forma permanente
em um banco de dados MySQL.

O banco já vem com alguns verbetes para você explorar logo de início: Frodo, Legolas, Aragorn e Gimli, lugares
como o Condado, Valfenda, Mordor e Erebor, criaturas como Smaug e o Balrog, e artefatos como o Um Anel, Andúril,
Sting e a Palantír.

## ✨ O que você pode fazer

| Opção | Função |
|------|--------|
| 1 | Cadastrar personagem (Elfo, Humano, Anão ou Hobbit) |
| 2 | Listar todos os personagens, com os dados específicos de cada raça |
| 3 | Pesquisar personagens pelo nome (ou parte dele) |
| 4 | Cadastrar localidade |
| 5 | Listar localidades |
| 6 | Cadastrar criatura |
| 7 | Listar criaturas |
| 8 | Cadastrar artefato (com ou sem portador) |
| 9 | Listar artefatos |
| 10 | Sair |

## 🛠️ Tecnologias

- **Java 25**
- **Maven** (gerenciamento do projeto)
- **MySQL 8+**
- **JDBC** com o driver **MySQL Connector/J**
- IntelliJ IDEA ou VS Code

## 🧬 Como funciona a herança

Todo personagem tem coisas em comum: `id`, `nome`, `idade`, `descricao`, `titulo`, `raca` e `localidadeOrigem`.
Por isso essas características ficam na classe **abstrata** `Personagem`. Ela não pode ser instanciada diretamente,
apenas as suas quatro subclasses, cada uma com atributos próprios:

| Subclasse | Atributos específicos |
|-----------|-----------------------|
| `Elfo` | `habilidadeArco`, `reinoOrigem`, `imortal` |
| `Humano` | `linhagem`, `reino`, `habilidadeCombate` |
| `Anao` | `tipoArma`, `reinoOrigem`, `nivelResistencia` |
| `Hobbit` | `condadoOrigem`, `habilidadeFurtividade`, `resistenciaAnel` |

```java
public class Elfo extends Personagem {
    public Elfo(int id, String nome, ..., int habilidadeArco, String reinoOrigem, boolean imortal) {
        super(id, nome, idade, descricao, titulo, raca, localidadeOrigem); // construtor da classe mãe
        this.habilidadeArco = habilidadeArco;
        ...
    }
}
```

`Personagem` declara dois métodos abstratos, `getTipo()` e `exibirDetalhes()`, que cada subclasse **sobrescreve**
(`@Override`). Assim, ao listar uma `List<Personagem>`, cada elemento mostra seus próprios dados específicos
(polimorfismo). O diagrama completo está em [`diagrama-classes.md`](diagrama-classes.md).

## 🗄️ Como funciona o banco de dados

O script [`src/main/resources/banco.sql`](src/main/resources/banco.sql) cria o banco `middle_earth` com 12 tabelas:

- **Apoio:** `raca`, `tipo_localidade`, `tipo_criatura`, `tipo_artefato`
- **Entidades:** `localidade`, `criatura`, `artefato`
- **Personagens:** `personagem` (dados comuns) + `elfo`, `humano`, `anao`, `hobbit` (dados específicos)

As tabelas das subclasses usam como chave primária o `id_personagem`, que também é chave estrangeira para
`personagem.id`. Ou seja, um personagem existe **uma vez** na tabela `personagem` e **uma vez** na tabela da sua
subclasse. Ao cadastrar, o sistema grava as duas tabelas dentro de uma **transação** (`commit` se tudo der certo,
`rollback` se algo falhar). Para ler, os DAOs usam `LEFT JOIN` nas quatro tabelas e criam o objeto da subclasse certa.

## ⚙️ Configuração e execução

### Pré-requisitos

- JDK 25 instalado
- Maven 3.9+ (ou use o Maven embutido do IntelliJ)
- MySQL 8+ em execução

### 1. Criar o banco de dados

Pelo terminal:

```bash
mysql -u root -p --default-character-set=utf8mb4 < src/main/resources/banco.sql
```

Ou abra o `banco.sql` no MySQL Workbench e execute o script inteiro (raio ⚡). O script pode ser executado mais de
uma vez sem duplicar os dados iniciais. Para recomeçar do zero, descomente a linha `DROP DATABASE` no início do arquivo.

### 2. Configurar a conexão

Abra `src/main/java/school/sptech/middleearth/Conexao.java` e ajuste, se necessário:

```java
"jdbc:mysql://localhost:3306/middle_earth?..."   // URL
"root"                                           // usuário
"root"                                           // senha
```

Se preferir não deixar a senha no código, defina as variáveis de ambiente `DB_URL`, `DB_USUARIO` e `DB_SENHA`
(elas têm prioridade sobre os valores do arquivo).

### 3. Executar

**IntelliJ IDEA:** abra a pasta do projeto (ele reconhece o `pom.xml`), configure o SDK para Java 25 e execute a
classe `Main`.

**Terminal (Maven):**

```bash
mvn compile exec:java
```

**VS Code:** instale o *Extension Pack for Java*, abra a pasta e clique em *Run* acima do método `main`.

> 💡 **Acentos no terminal do Windows:** se letras como "ã" e "ó" aparecerem erradas, execute `chcp 65001`
> antes de rodar o programa (ou use o Windows Terminal).

## 🧭 Como usar o menu

1. Digite o número da opção e pressione Enter.
2. No cadastro de personagem, escolha primeiro o tipo (Elfo, Humano, Anão ou Hobbit). O sistema pede os dados
   comuns e depois os específicos daquele tipo. A raça correspondente é sugerida automaticamente.
3. Notas de habilidade, resistência e perigo vão de **1 a 10**. Entradas inválidas são recusadas e a pergunta se repete.
4. Para raça, localidade, tipos e portador de artefato, o programa mostra uma lista numerada: basta digitar o número.
5. Na pesquisa, digite parte do nome (ex.: `fro` encontra *Frodo Bolseiro*).
6. Digite `10` para sair.

## 📁 Estrutura do projeto

```
middle-earth/
├── pom.xml
├── README.md
├── diagrama-classes.md
├── .gitignore
└── src/main/
    ├── java/school/sptech/middleearth/
    │   ├── Main.java          (menu e interação no terminal)
    │   ├── Conexao.java       (conexão JDBC)
    │   ├── model/             (Personagem, Elfo, Humano, Anao, Hobbit, Raca, Localidade, ...)
    │   └── dao/               (PersonagemDAO, LocalidadeDAO, CriaturaDAO, ArtefatoDAO)
    └── resources/
        └── banco.sql
```

## 🚀 Publicando no GitHub e organizando os commits

O projeto ainda **não foi publicado** e **nenhum commit foi feito**; esses passos são seus. Para publicar:

1. Crie um repositório **público** vazio em <https://github.com/new> (sem README, pois já existe um aqui).
2. Na pasta do projeto, execute:

```bash
git init
git add .
git commit -m "chore: estrutura inicial do projeto Maven com Java 25"
git branch -M main
git remote add origin https://github.com/SEU-USUARIO/middle-earth.git
git push -u origin main
```

Como a atividade pede **commits frequentes e descritivos**, evite um único commit gigante. Uma sugestão de sequência
(um commit por etapa, fazendo `git add` apenas dos arquivos daquela etapa):

1. `chore: estrutura inicial do projeto Maven` (pom.xml, .gitignore)
2. `feat: cria script banco.sql com tabelas e dados iniciais`
3. `feat: cria classes simples do modelo (Raca, Localidade, Criatura, Artefato e tipos)`
4. `feat: cria classe abstrata Personagem e subclasses Elfo, Humano, Anao e Hobbit`
5. `feat: adiciona classe Conexao com JDBC`
6. `feat: implementa PersonagemDAO com cadastro transacional, listagem e pesquisa`
7. `feat: implementa DAOs de localidade, criatura e artefato`
8. `feat: cria menu CLI na classe Main`
9. `docs: adiciona README e diagrama de classes`

Use mensagens no imperativo/descritivo, com prefixos como `feat:`, `fix:`, `docs:` e `chore:`.

---
*Projeto acadêmico de Programação Orientada a Objetos. Obra e personagens de J. R. R. Tolkien.*
