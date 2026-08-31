# 📱 Calculadora Didática Android (Kotlin)

> **FATEC Ferraz de Vasconcelos**  
> **Disciplina:** ILP-014 — Programação para Dispositivos Móveis  
> *Projeto didático de introdução ao desenvolvimento nativo Android com Kotlin e XML Layouts.*

---

## 🎯 Sobre o Projeto

Este aplicativo foi desenvolvido para **fins didáticos**, servindo como primeiro contato dos estudantes com os fundamentos do ecossistema Android nativo.

A aplicação consiste em uma **Calculadora de Operações Aritméticas Básicas** (+, -, ×, ÷) com foco em boas práticas iniciais:
- Separação entre interface visual (**XML**) e lógica de programação (**Kotlin**);
- Manipulação de eventos de interface (`setOnClickListener`);
- Validação segura de entradas com `.toFloatOrNull()`;
- Reutilização de código através de **Funções de Ordem Superior** (*Higher-Order Functions*) e **Expressões Lambda** (Princípio *DRY*);
- Centralização de strings no arquivo de recursos [`strings.xml`](app/src/main/res/values/strings.xml).

---

## 🧠 Objetivos de Aprendizagem

Ao estudar este projeto, o estudante será capaz de:

1. **Entender a Estrutura de um Projeto Android**: Organização de pacotes Kotlin, arquivos de layout (`res/layout`), recursos (`res/values`), manifesto (`AndroidManifest.xml`) e scripts Gradle.
2. **Trabalhar com Ciclo de Vida**: Compreender o método `onCreate()` e a vinculação de layout com `setContentView()`.
3. **Mapear Elementos da Interface**: Usar `findViewById` para manipular componentes XML via código.
4. **Tratar Eventos de Toque**: Implementar `setOnClickListener` em botões.
5. **Tratar Tipos de Dados com Segurança**: Converter strings em números usando `.toFloatOrNull()`, prevenindo travamentos (*crashes* por `NumberFormatException`).
6. **Aplicar Funções de Ordem Superior**: Reutilizar a lógica de cálculo passando operações matemáticas como parâmetros lambdas.
7. **Exibir Notificações Rápidas**: Disparar mensagens contextuais na tela com `Toast`.

---

## 📸 Fluxo da Aplicação

```mermaid
flowchart TD
    A[Usuário digita Entrada 1 e Entrada 2] --> B[Usuário clica em uma Operação: +, -, x, /]
    B --> C{Entradas são válidas?}
    C -- Não --> D[Exibe Toast: 'Por favor, digite os dois números!']
    C -- Sim --> E{É divisão por zero?}
    E -- Sim --> F[Exibe Erro: 'Divisão por zero não é permitida!']
    E -- Não --> G[Executa Operação via Função Lambda]
    G --> H[Atualiza o TextView do Resultado na Tela]
```

---

## 📂 Arquivos Importantes e Estrutura

| Arquivo / Diretório | Função Didática |
| :--- | :--- |
| [`MainActivity.kt`](app/src/main/java/com/example/aula001/MainActivity.kt) | **Controlador Principal**: Contém a lógica da calculadora, captura de cliques, validações e exibição do resultado. |
| [`activity_main.xml`](app/src/main/res/layout/activity_main.xml) | **Interface Gráfica (UI)**: Define a estrutura visual usando `ConstraintLayout` e `LinearLayout` com `EditText`, `Button` e `TextView`. |
| [`AndroidManifest.xml`](app/src/main/AndroidManifest.xml) | **Manifesto do Aplicativo**: Declara a Activity principal, ponto de entrada (`LAUNCHER`), tema e metadados. |
| [`strings.xml`](app/src/main/res/values/strings.xml) | **Recursos de Texto**: Centraliza textos e mensagens da aplicação para internacionalização (i18n). |
| [`build.gradle.kts`](app/build.gradle.kts) | **Configuração de Build**: Define `minSdk = 23` (Android 6.0 Marshmallow, >98,8% de cobertura) e dependências. |
| [`libs.versions.toml`](gradle/libs.versions.toml) | **Catálogo de Versões**: Centraliza versões e dependências do Gradle. |

---

## 🔍 Destaques do Código (Explicação Passo a Passo)

### 1. Mapeamento de Componentes (XML $\rightarrow$ Kotlin)
```kotlin
val entrada1 = findViewById<EditText>(R.id.entrada1)
val entrada2 = findViewById<EditText>(R.id.entrada2)
val btnSomar = findViewById<Button>(R.id.somar)
val txtResultado = findViewById<TextView>(R.id.resultado)
```

### 2. Validação e Conversão Segura
```kotlin
val n1 = texto1.toFloatOrNull()
val n2 = texto2.toFloatOrNull()

if (n1 == null || n2 == null) {
    Toast.makeText(this, getString(R.string.calc_erro_preenchimento), Toast.LENGTH_SHORT).show()
    return
}
```

### 3. Função de Ordem Superior com Lambdas (Princípio DRY - *Don't Repeat Yourself*)
```kotlin
fun calcular(operacao: (Float, Float) -> Float, simbolo: String) {
    // ... validações ...
    val resultado = operacao(n1, n2)
    val resultadoFormatado = if (resultado % 1 == 0f) resultado.toInt().toString() else resultado.toString()
    txtResultado.text = "Resultado: $n1 $simbolo $n2 = $resultadoFormatado"
}

// Invocação limpa nos botões:
btnSomar.setOnClickListener { calcular({ a, b -> a + b }, "+") }
btnDividir.setOnClickListener { calcular({ a, b -> a / b }, "/") }
```

---

## 🚀 Como Executar o Projeto

### Pré-requisitos
- [Android Studio Ladybug / Koala ou superior](https://developer.android.com/studio)
- JDK 11 ou superior configurado
- Emulador Android (AVD) ou dispositivo físico com **Depuração USB** ativada (Android 6.0 / API 23 ou superior)

### Passos
1. Abra a pasta do projeto no Android Studio.
2. Aguarde a sincronização do **Gradle** (*Sync Project with Gradle Files*).
3. Selecione o dispositivo de execução na barra superior.
4. Clique no botão **Run** (`Shift + F10` ou ícone ▶️).

---

## 📝 Desafios Sugeridos para Prática dos Alunos

- [ ] **Desafio 1 (Básico) - Botão Limpar**:
  - Adicione um botão "Limpar" (`C`) que apague o conteúdo de `entrada1`, `entrada2` e resete o texto de `txtResultado`.
- [ ] **Desafio 2 (Intermediário) - Novas Operações**:
  - Adicione operações como **Potência** ($a^b$), **Resto da Divisão / Módulo** ($a \pmod b$) e **Raiz Quadrada** ($\sqrt{a}$).
- [ ] **Desafio 3 (Avançado) - View Binding**:
  - Substitua o uso de `findViewById` pela biblioteca oficial **View Binding** do Android Jetpack.
- [ ] **Desafio 4 (Avançado) - Histórico de Cálculos**:
  - Crie uma lista ou área de texto que registre os últimos cálculos realizados na sessão.

---

## 🛠️ Tecnologias Utilizadas

- **Linguagem**: [Kotlin](https://kotlinlang.org/)
- **SDK Mínimo**: API 23 (Android 6.0 Marshmallow — > 98,8% dos dispositivos ativos)
- **SDK Alvo / Compilação**: API 37
- **Interface**: Android XML Layouts com `ConstraintLayout` & Material Components
- **Build System**: Gradle com Kotlin DSL (`build.gradle.kts`) e *Version Catalogs* (`libs.versions.toml`)

---

## 👨‍🏫 Autor & Disciplina

- **Instituição**: FATEC Ferraz de Vasconcelos
- **Disciplina**: Programação para Dispositivos Móveis (ILP-014)
- **Finalidade**: Material de apoio às aulas práticas de desenvolvimento Android.