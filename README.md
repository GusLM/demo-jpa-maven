<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
</head>
<body>

<h1>demo-jpa-maven</h1>

<p>Projeto de demonstração de <strong>Java Persistence API (JPA)</strong> com <strong>Hibernate</strong> e <strong>PostgreSQL</strong>.</p>

<h2>Sobre</h2>

<p>Este repositório contém uma aplicação Java simples que demonstra o uso de JPA para mapear entidades Java para um banco de dados relacional. O projeto utiliza Maven como gerenciador de dependências e segue uma estrutura padrão de aplicação Java.</p>

<h2>Tecnologias</h2>

<p>Java 21 • Maven • JPA/Hibernate 7.2.4 • PostgreSQL</p>

<h2>Dependências</h2>

<table border="1">
  <tr>
    <th>Artefato</th>
    <th>Versão</th>
  </tr>
  <tr>
    <td>org.hibernate.orm:hibernate-core</td>
    <td>7.2.4.Final</td>
  </tr>
  <tr>
    <td>org.postgresql:postgresql</td>
    <td>42.7.8</td>
  </tr>
</table>

<h2>Estrutura do Projeto</h2>

<pre>
demo-jpa-maven/
├── src/
│   └── main/
│       ├── java/
│       │   ├── application/
│       │   │   └── Program.java
│       │   └── domain/
│       │       └── entities/
│       │           └── Person.java
│       └── resources/
│           └── META-INF/
│               └── persistence.xml
├── pom.xml
└── README.md
</pre>

<h2>Componentes</h2>

<h3>Person.java</h3>

<p>Entidade JPA que representa uma pessoa no banco de dados.</p>

<ul>
  <li>Anotação <code>@Entity</code> para marcar como entidade persistente</li>
  <li>Chave primária <code>id</code> com auto-incremento</li>
  <li>Atributos: <code>name</code> e <code>email</code></li>
  <li>Construtores, getters e setters</li>
</ul>

<pre><code>package domain.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.io.Serializable;

@Entity
public class Person implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String email;

    // Construtores, getters e setters...
}</code></pre>

<h3>Program.java</h3>

<p>Classe principal que demonstra operações com JPA.</p>

<ul>
  <li>Cria um <code>EntityManagerFactory</code> baseado na configuração do <code>persistence.xml</code></li>
  <li>Utiliza <code>EntityManager</code> para gerenciar entidades</li>
  <li>Recupera uma entidade pelo ID</li>
  <li>Executa operação de delete dentro de uma transação</li>
  <li>Gerencia recursos corretamente</li>
</ul>

<h3>persistence.xml</h3>

<p>Arquivo de configuração XML que define a unidade de persistência.</p>

<ul>
  <li>Unidade de persistência: <code>exemplo-jpa</code></li>
  <li>Tipo de transação: <code>RESOURCE_LOCAL</code></li>
  <li>Banco de dados: PostgreSQL</li>
  <li>Estratégia DDL: <code>update</code> (auto-criar/atualizar tabelas)</li>
  <li>Dialect: PostgreSQL</li>
  <li>Log SQL habilitado e formatado</li>
</ul>

<pre><code>&lt;?xml version="1.0" encoding="UTF-8"?&gt;
&lt;persistence xmlns="https://jakarta.ee/xml/ns/persistence"
    version="3.0"&gt;

    &lt;persistence-unit name="exemplo-jpa" 
                       transaction-type="RESOURCE_LOCAL"&gt;
        &lt;class&gt;domain.entities.Person&lt;/class&gt;
        
        &lt;properties&gt;
            &lt;property name="jakarta.persistence.jdbc.url"
                value="jdbc:postgresql://localhost:5432/databasename" /&gt;
            &lt;property name="jakarta.persistence.jdbc.driver"
                value="org.postgresql.Driver" /&gt;
            &lt;property name="jakarta.persistence.jdbc.user"
                value="postgres" /&gt;
            &lt;property name="jakarta.persistence.jdbc.password"
                value="userpassword" /&gt;
            
            &lt;property name="hibernate.hbm2ddl.auto" value="update" /&gt;
            &lt;property name="hibernate.dialect"
                value="org.hibernate.dialect.PostgreSQLDialect" /&gt;
            &lt;property name="hibernate.show_sql" value="true" /&gt;
            &lt;property name="hibernate.format_sql" value="true" /&gt;
        &lt;/properties&gt;
    &lt;/persistence-unit&gt;
&lt;/persistence&gt;</code></pre>

<h2>Como Usar</h2>

<h3>Pré-requisitos</h3>

<ul>
  <li>Java 21+</li>
  <li>Maven 3.6+</li>
  <li>PostgreSQL 10+</li>
</ul>

<h3>Passos</h3>

<ol>
  <li>Clone o repositório:
    <pre><code>git clone https://github.com/GusLM/demo-jpa-maven.git
cd demo-jpa-maven</code></pre>
  </li>
  <li>Configure o banco de dados em <code>persistence.xml</code></li>
  <li>Compile o projeto:
    <pre><code>mvn clean compile</code></pre>
  </li>
  <li>Execute a aplicação:
    <pre><code>mvn exec:java -Dexec.mainClass="application.Program"</code></pre>
  </li>
</ol>

<h2>Conceitos Demonstrados</h2>

<ul>
  <li><strong>ORM (Object-Relational Mapping):</strong> Mapeamento entre objetos Java e tabelas SQL</li>
  <li><strong>EntityManager:</strong> Gerenciamento do ciclo de vida das entidades</li>
  <li><strong>Transações:</strong> Garantia de integridade dos dados</li>
  <li><strong>Persistência Context:</strong> Contexto gerenciado pelo EntityManager</li>
</ul>

<h2>Referências</h2>

<ul>
  <li><a href="https://jakarta.ee/specifications/persistence/">Jakarta Persistence (JPA)</a></li>
  <li><a href="https://hibernate.org/">Hibernate Documentation</a></li>
  <li><a href="https://www.postgresql.org/">PostgreSQL</a></li>
  <li><a href="https://maven.apache.org/">Apache Maven</a></li>
</ul>

</body>
</html>
