# Minhas Tarefas — Especificações técnicas e funcionalidades

## 1. Objetivo

O Minhas Tarefas é um aplicativo Android para organizar atividades do dia a dia. O usuário pode cadastrar tarefas, consultar a lista, acompanhar quantas foram concluídas, alterar a conclusão e excluir registros.

**Situação desta documentação:** descreve a versão 1.0 disponível no repositório, com armazenamento local em SQLite. O professor solicitou o uso de Supabase, mas essa integração ainda está pendente. A definição sobre login e cadastro de usuários também está pendente.

Repositório: https://github.com/LAR4NJA/Minhas_Tarefas

## 2. Especificações técnicas

| Item | Configuração atual |
| --- | --- |
| Plataforma | Android |
| Linguagem | Kotlin |
| Ambiente de desenvolvimento | Android Studio |
| Interface | Layouts XML e componentes Android Views |
| Pacote / applicationId | `br.com.minhastarefas` |
| Versão do aplicativo | `versionName = 1.0`, `versionCode = 1` |
| SDK mínimo | API 26 |
| SDK de compilação e destino | API 37 |
| Compatibilidade de código Java configurada | Java 11 |
| Android Gradle Plugin | 9.5.3 |
| RecyclerView | 1.4.0 |
| Material Components | 1.14.0 |
| AppCompat | 1.8.0 |
| ConstraintLayout | 2.2.2 |
| Persistência implementada | SQLite, com SQLiteOpenHelper |
| Banco local | `minhas_tarefas.db`, versão 1 |

As versões acima são as declaradas no projeto. A compatibilidade Java 11 é uma configuração do código e não define, por si só, a versão de JDK necessária para executar o Gradle.

## 3. Funcionalidades principais

| Código | Funcionalidade | Comportamento |
| --- | --- | --- |
| RF01 | Cadastrar tarefa | Recebe título, descrição opcional e estado inicial de conclusão. |
| RF02 | Validar título | Impede o cadastro quando o título está vazio ou contém apenas espaços. |
| RF03 | Listar tarefas | Mostra os registros em ordem alfabética pelo título, usando `COLLATE NOCASE`. |
| RF04 | Atualizar conclusão | Permite marcar e desmarcar a tarefa na lista. |
| RF05 | Mostrar resumo | Exibe o total de tarefas e a quantidade de concluídas. |
| RF06 | Excluir tarefa | Solicita confirmação antes de apagar o registro. |
| RF07 | Cancelar cadastro | Retorna à lista sem salvar o preenchimento. |
| RF08 | Exibir lista vazia | Mostra uma mensagem quando não existem tarefas cadastradas. |
| RF09 | Persistir dados | Mantém as tarefas no banco local após fechar e reabrir o aplicativo. |

O CRUD implementado inclui criação, consulta, atualização da conclusão e exclusão. A edição do título e da descrição de uma tarefa já cadastrada não está implementada.

## 4. Telas e componentes

### 4.1. Tela principal — Lista de tarefas

- **Classe:** `MainActivity.kt`.
- **Layout:** `activity_main.xml`.
- **Objetivo:** consultar e gerenciar as tarefas.

| Componente | ID | Função |
| --- | --- | --- |
| TextView | `txtTituloApp` | Exibe o título do aplicativo. |
| TextView | `txtResumo` | Mostra o total de tarefas e de conclusões. |
| RecyclerView | `rvTarefas` | Apresenta a lista vertical de tarefas. |
| TextView | `txtVazio` | Informa que não há tarefas. |
| Button | `btnAdicionar` | Abre a tela de cadastro. |

Cada item utiliza o layout `item_tarefa.xml`, preenchido pelo `TarefaAdapter`. O item contém título (`txtTituloTarefa`), descrição (`txtDescricaoTarefa`), CheckBox de conclusão (`chkConcluida`) e botão Excluir (`btnExcluirTarefa`).

A lista possui divisórias discretas entre as tarefas. O título usa verde escuro, o botão principal usa verde e o botão Excluir utiliza tons de vermelho.

### 4.2. Tela de cadastro — Nova tarefa

- **Classe:** `FormTarefaActivity.kt`.
- **Layout:** `activity_form_tarefa.xml`.
- **Objetivo:** preencher e salvar uma nova tarefa.

| Componente | ID | Função |
| --- | --- | --- |
| TextView | `txtTituloTela` | Exibe o título da tela. |
| TextInputLayout | `tilTitulo` | Apresenta o rótulo e o erro de validação do título. |
| TextInputEditText | `edtTitulo` | Recebe o título obrigatório. |
| TextInputEditText | `edtDescricao` | Recebe a descrição opcional, com múltiplas linhas. |
| MaterialSwitch | `swtConcluida` | Define se a tarefa será criada como concluída. |
| Button | `btnSalvar` | Valida e salva a tarefa. |
| Button | `btnCancelar` | Retorna à tela principal sem salvar. |

A tela utiliza ScrollView para permitir rolagem e ajusta o espaço inferior à abertura do teclado. Os campos têm bordas arredondadas; Salvar aparece em verde e Cancelar em verde claro. O arquivo `res/values/tema_verde.xml` define o tema do formulário e o estilo dos campos.

### 4.3. Confirmação de exclusão

É um diálogo AlertDialog aberto na tela principal, e não uma terceira Activity.

- Título: **Excluir tarefa**.
- Mensagem: **Deseja excluir esta tarefa?**
- **Excluir:** remove o registro e atualiza a lista e o resumo.
- **Cancelar:** fecha o diálogo e mantém a tarefa.

## 5. Organização do código

O projeto separa a interface, o modelo de dados e as operações de persistência.

| Arquivo | Responsabilidade |
| --- | --- |
| `MainActivity.kt` | Configura a lista, abre o cadastro, atualiza o resumo e trata conclusão e exclusão. |
| `FormTarefaActivity.kt` | Lê os campos, valida o título e realiza o cadastro. |
| `TarefaAdapter.kt` | Associa os dados aos itens da RecyclerView e comunica os cliques à Activity. |
| `model/Tarefa.kt` | Representa uma tarefa com id, título, descrição e conclusão. |
| `data/TarefaDao.kt` | Declara as operações de inserir, listar, atualizar conclusão, excluir e fechar. |
| `data/TarefaDaoSQLite.kt` | Implementa essas operações no SQLite. |
| `data/BancoHelper.kt` | Cria o banco e a tabela por meio de SQLiteOpenHelper. |
| `res/layout/` | Contém os layouts XML das telas e do item da lista. |
| `res/values/strings.xml` | Reúne textos utilizados pela interface. |
| `AndroidManifest.xml` | Declara as Activities e a tela de entrada do aplicativo. |

### Fluxo de cadastro

1. O usuário toca em Adicionar tarefa.
2. A MainActivity abre FormTarefaActivity usando uma Intent explícita.
3. O usuário preenche os campos e toca em Salvar.
4. O formulário remove espaços nas extremidades do título e da descrição.
5. Se o título estiver vazio, a tela mostra um erro e não salva.
6. Com dados válidos, cria um objeto Tarefa e chama `dao.inserir()`.
7. Se o retorno for `-1L`, apresenta uma mensagem de falha.
8. Em caso de sucesso, apresenta uma mensagem e fecha o formulário.
9. Ao retornar, `onResume()` da MainActivity recarrega a lista.

### Fluxo de conclusão e exclusão

O adapter comunica a ação à MainActivity por funções de retorno (callbacks). A Activity chama o DAO e depois `carregarTarefas()` para atualizar a lista, o contador e a mensagem de lista vazia. A exclusão somente é executada após a confirmação.

## 6. Modelo e banco de dados

### Modelo Kotlin

| Propriedade | Tipo | Valor inicial |
| --- | --- | --- |
| `id` | Long | `0L` antes da inserção |
| `titulo` | String | Informado no cadastro |
| `descricao` | String | Informada no cadastro; pode ser vazia |
| `concluida` | Boolean | `false` por padrão |

### Tabela SQLite: tarefas

| Coluna | Tipo | Regra |
| --- | --- | --- |
| `id` | INTEGER | Chave primária com AUTOINCREMENT |
| `titulo` | TEXT | NOT NULL |
| `descricao` | TEXT | NOT NULL; aceita texto vazio |
| `concluida` | INTEGER | NOT NULL, padrão 0; usa 0 para pendente e 1 para concluída |

A descrição é opcional na interface, mas é gravada como uma string vazia quando não preenchida. O estado Boolean do Kotlin é convertido em inteiro no SQLite.

| Operação | Método do DAO | Operação de banco |
| --- | --- | --- |
| Cadastro | `inserir(tarefa)` | INSERT |
| Consulta | `listar()` | SELECT |
| Conclusão | `atualizarConclusao(id, concluida)` | UPDATE |
| Exclusão | `excluir(id)` | DELETE |

Atualização e exclusão identificam o registro por `id = ?`, com o ID passado como argumento. A leitura usa Cursor dentro de `use`, que fecha esse recurso após o uso. Cada Activity fecha seu DAO em `onDestroy()`.

## 7. Características e limites da versão atual

- As operações de tarefas funcionam com armazenamento local e não dependem de conexão com a internet.
- Os dados persistem no mesmo dispositivo entre aberturas do aplicativo. Limpar os dados do app remove esse armazenamento.
- Não há autenticação, compartilhamento de tarefas ou sincronização entre dispositivos implementados.
- Não há campos de prazo, prioridade, categoria ou notificações.
- A atualização disponível altera apenas a conclusão.
- A versão do banco é 1; o método `onUpgrade()` ainda não implementa migrações.

## 8. Requisito adicional: Supabase

**Status: pendente de implementação.**

O professor solicitou o uso de Supabase. A versão revisada ainda instancia `TarefaDaoSQLite` nas duas Activities e utiliza o banco local.

Para concluir essa adaptação, será necessário:

1. Configurar o projeto e a tabela de tarefas no Supabase.
2. Definir se haverá login e cadastro de usuários e quais serão as regras de acesso.
3. Implementar o acesso remoto para cadastro, consulta, conclusão e exclusão.
4. Adaptar as telas às operações assíncronas, com indicação de carregamento e tratamento de erros.
5. Definir o destino dos dados já existentes no SQLite e se haverá armazenamento local complementar.
6. Validar as operações no banco remoto.
7. Atualizar este documento e o roteiro do vídeo conforme a implementação final.

A integração com Supabase não deve ser apresentada como concluída antes dessa validação.

## 9. Roteiro de verificação funcional

Os casos abaixo são uma lista de conferência para a demonstração. Não representam uma nova execução automatizada de testes.

| Caso | Ação | Resultado esperado |
| --- | --- | --- |
| T01 | Salvar sem título ou somente com espaços | Mostrar erro e impedir cadastro. |
| T02 | Salvar com título e descrição | Exibir a tarefa na lista e atualizar o total. |
| T03 | Salvar sem descrição | Cadastrar normalmente. |
| T04 | Criar tarefa com conclusão ativada | Exibir tarefa marcada e contabilizá-la como concluída. |
| T05 | Marcar e desmarcar conclusão na lista | Atualizar a marcação e o resumo. |
| T06 | Cancelar uma exclusão | Manter a tarefa. |
| T07 | Confirmar uma exclusão | Remover a tarefa e atualizar o resumo. |
| T08 | Excluir a última tarefa | Exibir a mensagem de lista vazia. |
| T09 | Cancelar o formulário preenchido | Retornar sem criar tarefa. |
| T10 | Fechar e reabrir o app | Preservar as tarefas e suas conclusões no SQLite. |

## 10. Demonstração em vídeo

O roteiro de apresentação está em [ROTEIRO_VIDEO.md](ROTEIRO_VIDEO.md).
