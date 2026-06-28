# MyCash

> 🇺🇸 [English version](README.md)

Aplicativo Android de controle financeiro pessoal, desenvolvido para registrar e acompanhar receitas e despesas de forma simples e intuitiva.

---

## Screenshots

> <p align="center">
  <img src="screenshots/1.jpeg" width="30%" alt="Tela Principal" />
  <img src="screenshots/2.jpeg" width="30%" alt="Segunda Tela" />
  <img src="screenshots/3.jpeg" width="30%" alt="Terceira Tela" />
</p>


---

## Funcionalidades

- **Dashboard financeiro** — visualização do saldo atual, total de receitas e total de despesas na tela principal
- **Cadastro de transações** — registro de receitas e despesas com descrição, valor, categoria e data automática
- **Categorias** — classificação das transações por tipo (alimentação, transporte, salário, etc.)
- **Listagem de transações** — histórico ordenado por data, com indicação visual de receita (verde) ou despesa (vermelho)
- **Detalhes da transação** — tela dedicada com todas as informações de cada lançamento
- **Exclusão de transações** — remoção de registros diretamente pela tela de detalhes
- **Persistência local** — todos os dados são salvos no dispositivo, sem necessidade de internet

---

## Tecnologias Utilizadas

| Tecnologia | Versão | Descrição |
|---|---|---|
| **Java** | 11 | Linguagem principal do desenvolvimento |
| **Android SDK** | API 35 (Android 15) | SDK alvo de compilação |
| **Min SDK** | API 24 (Android 7.0) | Versão mínima suportada |
| **SQLite** | Nativo Android | Banco de dados local para persistência das transações |
| **AndroidX AppCompat** | 1.7.0 | Compatibilidade de componentes entre versões do Android |
| **Material Design** | 1.12.0 | Componentes visuais e design system do Google |
| **ConstraintLayout** | 2.2.1 | Sistema de layout para posicionamento flexível de views |
| **RecyclerView** | AndroidX | Listagem eficiente de transações |
| **Gradle (Kotlin DSL)** | 8.8.0 (AGP) | Sistema de build e gerenciamento de dependências |

---

## Arquitetura e Estrutura do Projeto

```
MyCash/
└── app/src/main/
    ├── java/com/example/mycash/
    │   ├── MainActivity.java              # Tela principal com dashboard e lista
    │   ├── AddTransactionActivity.java    # Tela de cadastro de nova transação
    │   ├── TransactionDetailActivity.java # Tela de detalhes e exclusão
    │   ├── Transaction.java               # Model da entidade transação
    │   ├── TransactionAdapter.java        # Adapter do RecyclerView
    │   └── DatabaseHelper.java            # Camada de acesso ao banco SQLite
    └── res/
        ├── layout/                        # XMLs de interface
        ├── drawable/                      # Ícones e recursos visuais
        ├── mipmap-*/                      # Ícones do app em múltiplas densidades
        └── values/                        # Cores, strings e temas
```

O projeto segue uma estrutura simples baseada em **Activities** com camada de dados via **SQLiteOpenHelper**, adequada para aplicativos Android de pequeno porte.

---

## Banco de Dados

O app utiliza **SQLite** nativo do Android com uma tabela principal:

**Tabela `transactions`**

| Coluna | Tipo | Descrição |
|---|---|---|
| `id` | INTEGER PK | Identificador único (autoincrement) |
| `description` | TEXT | Descrição da transação |
| `amount` | REAL | Valor em reais |
| `type` | TEXT | Tipo: `income` (receita) ou `expense` (despesa) |
| `date` | TEXT | Data no formato `dd/MM/yyyy` |

---

## Como Executar

### Pré-requisitos

- Android Studio (Hedgehog ou superior)
- JDK 11+
- Dispositivo ou emulador com Android 7.0+ (API 24)

### Passos

1. Clone ou baixe o repositório
2. Abra o projeto no **Android Studio**
3. Aguarde a sincronização do Gradle
4. Conecte um dispositivo ou inicie um emulador
5. Clique em **Run ▶** ou use `Shift + F10`

---

## Dependências

```toml
# gradle/libs.versions.toml

[versions]
agp             = "8.8.0"
appcompat       = "1.7.0"
material        = "1.12.0"
activity        = "1.10.1"
constraintlayout = "2.2.1"
junit           = "4.13.2"
espressoCore    = "3.6.1"
```

## Autor

Desenvolvido como projeto de portfólio Android.

---

## Licença

Este projeto está sob a licença MIT.
