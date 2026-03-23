<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Demo JPA Maven - Projeto de Exemplo</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, 'Helvetica Neue', sans-serif;
            line-height: 1.6;
            color: #e6edf3;
            background-color: #0d1117;
            padding: 2rem;
        }

        .container {
            max-width: 1100px;
            margin: 0 auto;
            background: #161b22;
            border-radius: 16px;
            padding: 2rem;
            box-shadow: 0 8px 20px rgba(0,0,0,0.3);
        }

        h1, h2, h3 {
            color: #f0f6fc;
            border-bottom: 1px solid #30363d;
            padding-bottom: 0.3em;
            margin-top: 1.5em;
            margin-bottom: 0.5em;
        }

        h1 {
            border-bottom: 2px solid #2f81f7;
            margin-top: 0;
        }

        a {
            color: #2f81f7;
            text-decoration: none;
        }

        a:hover {
            text-decoration: underline;
        }

        .badge {
            display: inline-block;
            background: #238636;
            color: white;
            padding: 0.2em 0.6em;
            border-radius: 20px;
            font-size: 0.8rem;
            font-weight: 500;
            margin-right: 0.5rem;
        }

        .badge-java { background: #b07219; }
        .badge-maven { background: #c71a36; }
        .badge-hibernate { background: #59666c; }
        .badge-postgres { background: #336791; }

        pre {
            background: #0d1117;
            padding: 1rem;
            border-radius: 8px;
            overflow-x: auto;
            border: 1px solid #30363d;
            font-family: 'SF Mono', 'Menlo', monospace;
            font-size: 0.9rem;
            margin: 1rem 0;
        }

        code {
            font-family: 'SF Mono', monospace;
            background: #1f2428;
            padding: 0.2em 0.4em;
            border-radius: 6px;
            font-size: 0.9rem;
        }

        .repo-info {
            background: #21262d;
            padding: 1rem;
            border-radius: 12px;
            margin: 1.5rem 0;
            border-left: 4px solid #2f81f7;
        }

        .feature-list {
            list-style: none;
            padding-left: 0;
        }
        .feature-list li {
            margin: 0.5rem 0;
            padding-left: 1.5rem;
            position: relative;
        }
        .feature-list li::before {
            content: "✓";
            color: #3fb950;
            position: absolute;
            left: 0;
        }

        hr {
            border: none;
            border-top: 1px solid #30363d;
            margin: 2rem 0;
        }

        footer {
            text-align: center;
            margin-top: 2rem;
            font-size: 0.85rem;
            color: #8b949e;
        }

        @media (max-width: 768px) {
            body { padding: 1rem; }
            .container { padding: 1.5rem; }
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>📦 Demo JPA Maven</h1>
        <p>
            <span class="badge badge-java">Java 17+</span>
            <span class="badge badge-maven">Maven</span>
            <span class="badge badge-hibernate">Hibernate 7</span>
            <span class="badge badge-postgres">PostgreSQL</span>
        </p>
        <p>
            Projeto demonstrativo do uso de <strong>JPA (Jakarta Persistence)</strong> com <strong>Hibernate</strong>, 
            gerenciado por <strong>Maven</strong> e banco de dados <strong>PostgreSQL</strong>.  
            O código explora operações básicas de CRUD (criação, consulta, atualização e remoção) 
            utilizando uma abordagem prática com classes de execução separadas.
        </p>

        <div class="repo-info">
            🔗 <strong>Repositório:</strong> 
            <a href="https://github.com/GusLM/demo-jpa-maven" target="_blank">github.com/GusLM/demo-jpa-maven</a><br>
            📁 <strong>Commits recentes:</strong> refatorações nas classes <code>Program</code> (delete) e <code>Main</code> (queries).
        </div>

        <h2>🎯 Objetivo</h2>
        <p>
            Servir como um ponto de partida limpo e funcional para projetos que utilizam JPA + Hibernate com Maven. 
            O projeto mostra como configurar o <code>persistence.xml</code>, mapear entidades, gerenciar transações 
            e executar operações comuns no banco de dados.
        </p>

        <h2>🛠️ Tecnologias utilizadas</h2>
        <ul>
            <li><strong>Java 17+</strong> – Linguagem principal.</li>
            <li><strong>Maven</strong> – Gerenciamento de dependências e build.</li>
            <li><strong>Hibernate 7</strong> – Implementação do JPA.</li>
            <li><strong>PostgreSQL</strong> – Banco de dados relacional.</li>
            <li><strong>JPA (Jakarta Persistence 3.1)</strong> – API de persistência.</li>
        </ul>

        <h2>📁 Estrutura do projeto</h2>
        <pre>
demo-jpa-maven/
├── pom.xml                     # Dependências e configuração do Maven
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── example/
│       │           ├── entity/         # Entidades JPA
│       │           ├── dao/             # Acesso a dados (opcional)
│       │           ├── Main.java        # Exemplo de consultas (query)
│       │           └── Program.java     # Exemplo de deleção
│       └── resources/
│           └── META-INF/
│               └── persistence.xml      # Configuração da unidade de persistência
└── .settings/                   # Configurações do Eclipse (IDE)
        </pre>

        <h2>⚙️ Pré‑requisitos</h2>
        <ul>
            <li>JDK 17 ou superior</li>
            <li>Maven 3.6+</li>
            <li>PostgreSQL (local ou remoto) com um banco de dados criado (ex.: <code>demo_jpa</code>)</li>
            <li>Credenciais de acesso ao banco configuradas no <code>persistence.xml</code> ou via variáveis de ambiente</li>
        </ul>

        <h2>🚀 Como executar</h2>
        <h3>1. Clonar o repositório</h3>
        <pre><code>git clone https://github.com/GusLM/demo-jpa-maven.git
cd demo-jpa-maven</code></pre>

        <h3>2. Configurar o banco de dados</h3>
        <p>Edite o arquivo <code>src/main/resources/META-INF/persistence.xml</code> com os dados do seu PostgreSQL:</p>
        <pre><code>&lt;property name="jakarta.persistence.jdbc.url" value="jdbc:postgresql://localhost:5432/demo_jpa"/&gt;
&lt;property name="jakarta.persistence.jdbc.user" value="seu_usuario"/&gt;
&lt;property name="jakarta.persistence.jdbc.password" value="sua_senha"/&gt;</code></pre>
        <p>O projeto já está configurado para criar as tabelas automaticamente (<code>hibernate.hbm2ddl.auto=update</code>).</p>

        <h3>3. Compilar e executar</h3>
        <p>Para rodar a classe <code>Main</code> (operações de consulta):</p>
        <pre><code>mvn compile exec:java -Dexec.mainClass="com.example.Main"</code></pre>
        <p>Para executar a classe <code>Program</code> (exemplo de deleção):</p>
        <pre><code>mvn compile exec:java -Dexec.mainClass="com.example.Program"</code></pre>
        <p>Ou, se preferir, utilize sua IDE favorita (Eclipse, IntelliJ) para executar diretamente as classes.</p>

        <h2>🧪 Funcionalidades demonstradas</h2>
        <ul class="feature-list">
            <li><strong>Persistência de entidades</strong> – Inserção de registros via JPA.</li>
            <li><strong>Consultas JPQL</strong> – Exemplos na classe <code>Main</code>.</li>
            <li><strong>Remoção de registros</strong> – Lógica de deleção na classe <code>Program</code>.</li>
            <li><strong>Gerenciamento transacional</strong> – Uso explícito de <code>EntityTransaction</code>.</li>
            <li><strong>Configuração Maven + Hibernate 7</strong> – Dependências atualizadas no <code>pom.xml</code>.</li>
        </ul>

        <h2>📝 Observações</h2>
        <p>
            O projeto foi desenvolvido e testado com <strong>Hibernate 7</strong> e <strong>Jakarta Persistence 3.1</strong>. 
            As classes <code>Main</code> e <code>Program</code> foram refatoradas para demonstrar operações específicas:
            <code>Main</code> concentra exemplos de consulta, enquanto <code>Program</code> foca na remoção de dados.
        </p>
        <p>
            Caso queira explorar mais funcionalidades (como atualização ou consultas com critérios), 
            sinta-se à vontade para estender o código.
        </p>

        <h2>📄 Licença</h2>
        <p>
            Este projeto está sob a licença MIT – consulte o arquivo <code>LICENSE</code> (se disponível) ou entre em contato com o autor.
        </p>

        <hr>
        <footer>
            Desenvolvido como exemplo educacional – <a href="https://github.com/GusLM">GusLM</a><br>
            Última atualização com base nos commits de Fevereiro de 2026.
        </footer>
    </div>
</body>
</html>
