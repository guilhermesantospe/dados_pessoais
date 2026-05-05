package br.senac.tads.dsw.dadospessoais.entidade;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity // Marca esta classe como uma entidade JPA
 // (será uma tabela no banco)
@Table(name = "tb_pessoas") // Define o nome da tabela
public class PessoaEntity {
 // =====================================================================
 // LEMBRE-SE: gere os getters, setters e o construtor sem argumentos
 // (obrigatório no JPA) para todos os campos desta classe.
 // =====================================================================
 @Id // Chave primária
 // Anotação abaixo faz banco gerar o ID automaticamente (autoincrement)
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;
 @Column(nullable = false, unique = true, length = 64) // Coluna NOT NULL, UNIQUE,
 // VARCHAR(64)
 private String username;
 @Column(nullable = false, length = 100)
 private String nome;
 @Column(nullable = false, length = 100)
 private String email;
 @Column(name = "data_nascimento") // Nome da coluna no banco
 private LocalDate dataNascimento;
 @Column(length = 255)
 private String senha;
 
 @ManyToMany(
 cascade = CascadeType.ALL,
 fetch = FetchType.EAGER
 )
 @JoinTable(
 name = "tb_pessoas_conhecimentos", // (1)
 joinColumns = @JoinColumn(name = "pessoa_id"), // (2)
 inverseJoinColumns = @JoinColumn(name = "conhecimento_id") // (3)
 )
 private Set<ConhecimentoEntity> conhecimentos = new HashSet<>();
 // (1) nome da tabela de junção
 // (2) FK que aponta para tb_pessoas
 // (3) FK que aponta para tb_conhecimentos
}
