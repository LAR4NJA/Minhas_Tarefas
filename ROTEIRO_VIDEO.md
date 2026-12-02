# Minhas Tarefas — Roteiro de apresentação em vídeo

**Duração sugerida:** 4 a 6 minutos, conforme o tempo gasto nas ações.

**Versão deste roteiro:** aplicativo atual com SQLite. A integração com Supabase solicitada pelo professor ainda está pendente. Antes de gravar a entrega final, concluir essa adaptação e atualizar a explicação do armazenamento e dos arquivos. O restante da demonstração pode ser ensaiado agora.

## Preparação

- Deixe o aplicativo aberto no celular ou no emulador.
- Deixe o Android Studio com os arquivos MainActivity, FormTarefaActivity, TarefaAdapter, Tarefa, TarefaDaoSQLite e BancoHelper acessíveis.
- Use tarefas de exemplo, como “Estudar Kotlin” e “Entregar trabalho”.
- Confira se o áudio está claro e se os textos da tela estão legíveis.
- Ensaie uma vez. Use as falas como apoio e explique com suas próprias palavras.
- Durante a demonstração de persistência, feche e reabra o app; não limpe os dados nem desinstale.

## 1. Apresentação — cerca de 20 segundos

**Mostrar:** tela principal do aplicativo.

**Fala sugerida:**

> Olá, meu nome é Pedro Lucas e vou apresentar o Minhas Tarefas, um aplicativo Android desenvolvido em Kotlin. O objetivo é ajudar na organização das atividades do dia a dia, permitindo cadastrar tarefas, acompanhar as concluídas e excluir as que não forem mais necessárias.

## 2. Tela principal — cerca de 30 segundos

**Mostrar:** título, contador, lista e botão Adicionar tarefa. Se a lista estiver vazia, mostre a mensagem.

**Fala sugerida:**

> Esta é a tela principal. Na parte superior aparece o resumo com o total de tarefas e a quantidade de concluídas. Abaixo fica a lista, com título, descrição, opção de conclusão e botão de exclusão. Usei a cor verde e linhas separando os itens para facilitar a leitura.

## 3. Cadastro e validação — cerca de 1 minuto

**Fazer:**

1. Tocar em Adicionar tarefa.
2. Tocar em Salvar com o título vazio.
3. Mostrar a mensagem de erro.
4. Preencher o título com “Estudar Kotlin”.
5. Preencher a descrição com “Revisar Activities, layouts e banco de dados”.
6. Mostrar a chave de conclusão e deixá-la desativada.
7. Tocar em Salvar e mostrar a tarefa na lista.

**Fala sugerida:**

> Na tela de cadastro, o título é obrigatório e a descrição é opcional. Se eu tentar salvar sem título, o aplicativo mostra uma mensagem e impede o cadastro. Também posso escolher se a tarefa já começa concluída. Vou cadastrar uma tarefa pendente. Ao salvar, o aplicativo volta para a lista e atualiza o contador.

## 4. Alteração de conclusão — cerca de 30 segundos

**Fazer:** marcar a tarefa, mostrar a mudança no contador, desmarcar e marcar novamente.

**Fala sugerida:**

> Ao marcar esta caixinha, a tarefa fica concluída e o resumo é atualizado. Se eu desmarcar, ela volta a ficar pendente. Esta é a operação de atualização do projeto: alterar o estado de conclusão da tarefa.

## 5. Persistência — cerca de 30 segundos

**Fazer:** fechar e reabrir o aplicativo, mantendo a tarefa criada e concluída.

**Fala para a versão atual com SQLite:**

> Vou fechar e abrir novamente o aplicativo. A tarefa continua cadastrada e marcada porque seus dados foram gravados no SQLite, que é o banco local do aplicativo.

**Para a gravação final com Supabase:** substituir esse trecho somente depois da integração. Mostrar uma operação no aplicativo e seu resultado na tabela do projeto Supabase, conforme as regras de acesso implementadas. Fechar e reabrir o app, sozinho, não demonstra que os dados estão na nuvem. Não mostrar senhas, tokens de sessão ou chaves administrativas na gravação.

## 6. Exclusão com confirmação — cerca de 40 segundos

**Fazer:**

1. Criar uma segunda tarefa chamada “Entregar trabalho”.
2. Tocar em Excluir nessa segunda tarefa e depois em Cancelar.
3. Repetir a ação e confirmar Excluir.
4. Mostrar a atualização da lista e do total.

**Fala sugerida:**

> Para excluir, o aplicativo pede uma confirmação. Se eu cancelar, a tarefa continua na lista. Se eu confirmar, o registro é removido e o contador é atualizado.

## 7. Explicação do código — cerca de 1 minuto e 30 segundos

**Mostrar os arquivos em sequência, sem ler todas as linhas.**

### MainActivity.kt

> A MainActivity controla a tela principal. Ela configura a RecyclerView, abre o formulário e trata as ações de conclusão e exclusão. Quando volto do cadastro, o método onResume recarrega as tarefas.

### FormTarefaActivity.kt

> Esta classe controla o formulário. Ela lê os campos, valida se o título foi preenchido e solicita o cadastro ao DAO. Se o cadastro funcionar, fecha a tela e retorna para a lista.

### TarefaAdapter.kt e item_tarefa.xml

> O XML define o visual de cada tarefa. O adapter coloca os dados nesses componentes e avisa a Activity quando o usuário marca a conclusão ou toca em Excluir.

### Tarefa.kt

> Esta classe representa os dados de uma tarefa: identificador, título, descrição e estado de conclusão.

### TarefaDao.kt, TarefaDaoSQLite.kt e BancoHelper.kt

**Fala para a implementação atual:**

> A interface TarefaDao declara as operações de acesso aos dados. A classe TarefaDaoSQLite implementa o cadastro, a consulta, a atualização da conclusão e a exclusão. O BancoHelper cria o banco local e a tabela tarefas.

**Após integrar Supabase:** mostrar a implementação real de acesso remoto e explicar os métodos usados. Atualizar os nomes dos arquivos neste roteiro; não apresentar as classes SQLite como responsáveis pelo armazenamento remoto.

## 8. Encerramento — cerca de 20 segundos

**Mostrar:** aplicativo funcionando e, em seguida, repositório no GitHub.

**Fala sugerida:**

> O aplicativo reúne as operações de cadastro, consulta, atualização da conclusão e exclusão de tarefas. O código está organizado entre as telas, o modelo e o acesso aos dados. O projeto e a documentação estão disponíveis no GitHub. Obrigado!

Repositório: https://github.com/LAR4NJA/Minhas_Tarefas

## Perguntas que podem aparecer

| Pergunta | Resposta curta |
| --- | --- |
| Qual linguagem foi usada? | Kotlin. |
| Como foram feitas as telas? | Com layouts XML e componentes Android. |
| O que é RecyclerView? | É o componente que apresenta a lista reutilizando as visualizações dos itens. |
| Para que serve o adapter? | Para preencher os itens da lista e comunicar as ações do usuário. |
| O que é DAO? | É a parte que concentra as operações de acesso aos dados. |
| Como uma tarefa é identificada? | Pelo seu ID, que é a chave primária da tabela. |
| Qual é a validação principal? | O título não pode ficar vazio, inclusive quando contém somente espaços. |
| O aplicativo permite editar o título? | A versão atual permite atualizar a conclusão; edição de título e descrição não foi implementada. |
| Onde as tarefas são salvas? | Na versão atual, no SQLite. Atualizar a resposta depois de concluir e validar o Supabase. |
